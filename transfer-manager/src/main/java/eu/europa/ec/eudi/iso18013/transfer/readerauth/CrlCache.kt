/*
 *  Copyright (c) 2026 European Commission
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

package eu.europa.ec.eudi.iso18013.transfer.readerauth

import org.bouncycastle.asn1.ASN1IA5String
import org.bouncycastle.asn1.x509.GeneralName
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InterruptedIOException
import java.net.HttpURLConnection
import java.net.SocketTimeoutException
import java.net.URI
import java.security.cert.CertificateFactory
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.ScheduledThreadPoolExecutor
import java.util.concurrent.TimeUnit
import kotlin.time.Duration
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toKotlinDuration

/**
 * A [CrlSource] that downloads the CRLs from the certificates' HTTP(S) CRL distribution points and
 * keeps them, so that a validation does not download them every time.
 *
 * For each certificate, it serves the newest CRL that it keeps, and never a CRL older than one of
 * the same issuer that it keeps for the certificate's distribution points, also when that one is
 * past its `nextUpdate`. It downloads the CRL again once [refreshInterval] has passed since the
 * download or the CRL's `nextUpdate` is reached; if the download fails, it serves the kept CRL as
 * long as the platform would use it. Only CRLs that the platform's revocation checker would use for
 * the certificate are served or kept. A certificate without an HTTP(S) distribution point, or whose
 * CRL cannot be downloaded, gets no CRL.
 *
 * @param store where the CRLs are kept across restarts, or `null` to keep them in memory only. A
 * failure of the store is passed to [errorLogger]: the CRL is then kept in memory only.
 * @param refreshInterval how long a CRL is used before it is downloaded again; must be positive. With
 * [Duration.INFINITE], a CRL is downloaded again only at its `nextUpdate`. A longer interval delays
 * seeing a revocation.
 * @param downloadTimeout the upper bound for one download of the default [fetch], without the name
 * resolution of the host, from 1 millisecond to `Int.MAX_VALUE` milliseconds
 * @param errorLogger called for a failed download and for a failure of [store], with the exception;
 * `null` reports nothing
 * @param clock the current time
 * @param fetch downloads the CRL of a distribution point; by default with [java.net.HttpURLConnection]
 * within [downloadTimeout]
 */
class CrlCache(
    private val store: CrlStore? = null,
    private val refreshInterval: Duration = DEFAULT_REFRESH_INTERVAL,
    downloadTimeout: Duration = DEFAULT_DOWNLOAD_TIMEOUT,
    private val errorLogger: ((tag: String, message: String, cause: Throwable) -> Unit)? = null,
    private val clock: () -> Instant = Instant::now,
    private val fetch: (URI) -> X509CRL = { download(it, downloadTimeout) },
) : CrlSource {
    init {
        require(refreshInterval.isPositive()) { "refreshInterval must be positive" }
        // HttpURLConnection takes its timeouts as an Int of milliseconds.
        require(downloadTimeout.inWholeMilliseconds in 1..Int.MAX_VALUE.toLong()) {
            "downloadTimeout must be between 1 millisecond and Int.MAX_VALUE milliseconds"
        }
    }

    private val entries = ConcurrentHashMap<URI, CrlStore.StoredCrl>()
    private val locks = ConcurrentHashMap<URI, Any>()

    /**
     * The CRL for each certificate of [certificationPath] that has one.
     *
     * @throws InterruptedException when the thread is interrupted
     */
    @Throws(InterruptedException::class)
    override fun crlsFor(
        certificationPath: List<X509Certificate>,
        trustAnchor: X509Certificate,
        trustedCertificates: List<X509Certificate>,
    ): List<X509CRL> {
        val now = clock()
        return certificationPath.mapIndexedNotNull { index, certificate ->
            val issuer = certificationPath.getOrNull(index + 1) ?: trustAnchor
            crlFor(certificate, issuer, issuer == trustAnchor, now)
        }.distinct()
    }

    private fun crlFor(
        certificate: X509Certificate,
        issuer: X509Certificate,
        issuerIsTrustAnchor: Boolean,
        now: Instant,
    ): X509CRL? {
        val uris = certificate.distributionPointNames().httpUris()
        fun X509CRL.usable() = isUsedByPlatformFor(certificate, issuer, issuerIsTrustAnchor, now)
        fun X509CRL.applies() = appliesTo(certificate, issuer, issuerIsTrustAnchor)
        // The newest CRL of the issuer kept for any distribution point of the certificate; no older one is served.
        fun newestKept() = uris.mapNotNull { uri -> stored(uri)?.takeIf { it.crl.applies() } }.maxByOrNull { it.crl.thisUpdate }
        val newest = newestKept()
        val kept = newest?.takeIf { it.crl.isCurrentAt(now) }
        if (kept != null && kept.isFreshAt(now)) return kept.crl
        val fetched = uris.firstNotNullOfOrNull { uri ->
            tryFetch(uri)?.takeIf { it.usable() && (newest == null || !it.thisUpdate.before(newest.crl.thisUpdate)) }
                ?.let { keep(uri, CrlStore.StoredCrl(it, now)) { crl -> crl.applies() }.crl.takeIf { crl -> crl.usable() } }
        }
        val served = listOfNotNull(fetched, kept?.crl).maxByOrNull { it.thisUpdate }
        // Another validation may have kept a newer CRL during the downloads.
        val latest = newestKept()
        if (latest != null && (served == null || latest.crl.thisUpdate.after(served.thisUpdate))) {
            return latest.crl.takeIf { it.isCurrentAt(now) }
        }
        return served
    }

    private fun CrlStore.StoredCrl.isFreshAt(now: Instant): Boolean = !fetchedAt.isAfter(now) &&
        java.time.Duration.between(fetchedAt, now).toKotlinDuration() < refreshInterval && !crl.isExpiredAt(now)

    private fun tryFetch(uri: URI): X509CRL? {
        if (Thread.currentThread().isInterrupted) throw InterruptedException()
        return try {
            fetch(uri)
        } catch (e: Exception) {
            if (Thread.currentThread().isInterrupted || e is InterruptedException) {
                throw InterruptedException().apply { initCause(e) }
            }
            errorLogger?.invoke(TAG, DOWNLOAD_FAILED, e)
            null
        }
    }

    private fun stored(uri: URI): CrlStore.StoredCrl? = entries[uri] ?: store?.let { crlStore ->
        storeCall { crlStore.load(uri) }?.let { entries.putIfAbsent(uri, it) ?: it }
    }

    /** The result of [call] to the store, or `null` when it fails; an interruption is thrown. */
    private fun <T> storeCall(call: () -> T): T? = runCatching(call).getOrElse { e ->
        if (e is InterruptedException) throw e
        errorLogger?.invoke(TAG, STORE_FAILED, e)
        null
    }

    private fun keep(uri: URI, downloaded: CrlStore.StoredCrl, applies: (X509CRL) -> Boolean): CrlStore.StoredCrl =
        synchronized(locks.computeIfAbsent(uri) { Any() }) {
            val previous = stored(uri)
            if (previous != null && applies(previous.crl) && previous.crl.thisUpdate.after(downloaded.crl.thisUpdate)) {
                return previous
            }
            entries[uri] = downloaded
            store?.let { crlStore -> storeCall { crlStore.save(uri, downloaded) } }
            downloaded
        }

    private fun X509CRL.isExpiredAt(now: Instant): Boolean = nextUpdate?.toInstant()?.let { !now.isBefore(it) } ?: true

    companion object {
        val DEFAULT_REFRESH_INTERVAL: Duration = 1.hours

        /** The upper bound for one CRL download. */
        val DEFAULT_DOWNLOAD_TIMEOUT: Duration = 5.seconds

        private fun List<GeneralName>.httpUris(): List<URI> =
            filter { it.tagNo == GeneralName.uniformResourceIdentifier }.mapNotNull { name ->
                runCatching { URI(ASN1IA5String.getInstance(name.name).string) }.getOrNull()
                    ?.takeIf { it.scheme.equals("http", ignoreCase = true) || it.scheme.equals("https", ignoreCase = true) }
            }

        private val deadlines = ScheduledThreadPoolExecutor(1) { runnable ->
            Thread(runnable, "CrlCache-deadline").apply { isDaemon = true }
        }.apply { removeOnCancelPolicy = true }

        /** Downloads with [HttpURLConnection] within [timeout]; stops when the thread is interrupted. */
        @JvmSynthetic
        internal fun download(uri: URI, timeout: Duration = DEFAULT_DOWNLOAD_TIMEOUT): X509CRL {
            val end = System.nanoTime() + timeout.inWholeNanoseconds
            val connection = uri.toURL().openConnection() as HttpURLConnection
            val deadline = deadlines.schedule({ connection.disconnect() }, timeout.inWholeMilliseconds, TimeUnit.MILLISECONDS)
            return try {
                connection.connectTimeout = timeout.inWholeMilliseconds.toInt()
                connection.readTimeout = timeout.inWholeMilliseconds.toInt()
                if (connection.responseCode != HttpURLConnection.HTTP_OK) {
                    throw IOException("HTTP ${connection.responseCode} from $uri")
                }
                val content = ByteArrayOutputStream()
                connection.inputStream.use { input ->
                    val buffer = ByteArray(BUFFER_BYTES)
                    while (true) {
                        if (Thread.currentThread().isInterrupted) throw InterruptedIOException("download of $uri interrupted")
                        if (System.nanoTime() - end > 0) throw SocketTimeoutException("download of $uri exceeded $timeout")
                        val read = input.read(buffer)
                        if (read < 0) break
                        content.write(buffer, 0, read)
                    }
                }
                CertificateFactory.getInstance("X.509").generateCRL(content.toByteArray().inputStream()) as X509CRL
            } catch (e: IOException) {
                if (deadline.isDone) throw IOException("download of $uri exceeded $timeout", e)
                throw e
            } finally {
                deadline.cancel(false)
                connection.disconnect()
            }
        }

        private const val BUFFER_BYTES = 8192

        private const val TAG = "CrlCache"
        private const val DOWNLOAD_FAILED = "CRL_DOWNLOAD_FAILED"
        private const val STORE_FAILED = "CRL_STORE_FAILED"
    }
}
