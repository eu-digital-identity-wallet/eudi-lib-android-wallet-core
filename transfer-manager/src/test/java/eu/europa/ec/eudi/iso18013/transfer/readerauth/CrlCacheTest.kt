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

import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.IssuingDistributionPoint
import org.junit.After
import org.junit.Test
import java.io.IOException
import java.net.URI
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.microseconds
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.minutes
import kotlin.time.toJavaDuration

class CrlCacheTest {

    private val server = CrlTestServer()
    private val pki = CrlTestPki(server)
    private var now = Instant.now()
    private val downloads = mutableListOf<URI>()
    private var available = true
    private val failing = mutableSetOf<URI>()
    private val served = mutableMapOf<URI, X509CRL>()
    private val first = URI("https://example.com/crl")
    private val mirror = URI("https://mirror.example.com/crl")
    private val crl = pki.intermediateCrl()
    private val older = pki.intermediateCrl(thisUpdate = now - 1.days.toJavaDuration(), validity = 3.days.toJavaDuration())
    private val signer = pki.signerWithDistributionPoints(first.toString())
    private val signerWithTwo = pki.signerWithDistributionPoints(first.toString(), mirror.toString())

    @After
    fun close() = server.close()

    private class MemoryStore : CrlStore {
        val crls = ConcurrentHashMap<URI, CrlStore.StoredCrl>()
        override fun load(uri: URI) = crls[uri]
        override fun save(uri: URI, stored: CrlStore.StoredCrl) {
            crls[uri] = stored
        }
    }

    private fun cache(refreshInterval: Duration = 1.hours, store: CrlStore? = null) = CrlCache(
        store = store,
        refreshInterval = refreshInterval,
        clock = { now },
        fetch = { uri ->
            downloads += uri
            if (!available || uri in failing) throw IOException("offline")
            served[uri] ?: crl
        },
    )

    /** The CRLs for [certificate], which the intermediate CA, the trust anchor here, issued. */
    private fun CrlCache.crlsFor(certificate: X509Certificate = signer): List<X509CRL> =
        crlsFor(listOf(certificate), pki.intermediate, listOf(pki.intermediate))

    private fun after(duration: Duration) {
        now += duration.toJavaDuration()
    }

    /**
     * Validates [certificate] twice at the same time. The first validation waits at its first download
     * until the second, [laterBy] after it, has kept [newer]; its downloads then deliver what [slowServes]
     * gives for each distribution point, and fail where it gives none.
     * Returns the CRLs of the first and of the second validation.
     */
    private fun overlappingValidations(
        newer: X509CRL,
        slowServes: Map<URI, X509CRL>,
        certificate: X509Certificate = signerWithTwo,
        laterBy: Duration = Duration.ZERO,
    ): Pair<List<X509CRL>?, List<X509CRL>> {
        val slowStarted = CountDownLatch(1)
        val newerKept = CountDownLatch(1)
        val cache = CrlCache(clock = { now }, fetch = { uri ->
            if (Thread.currentThread().name != "slow") {
                newer
            } else {
                slowStarted.countDown()
                assertTrue(newerKept.await(10, TimeUnit.SECONDS))
                slowServes[uri] ?: throw IOException("offline")
            }
        })
        var slowResult: List<X509CRL>? = null
        val slow = thread(name = "slow") { slowResult = cache.crlsFor(certificate) }
        assertTrue(slowStarted.await(10, TimeUnit.SECONDS))
        after(laterBy)
        val otherResult = try {
            cache.crlsFor(certificate)
        } finally {
            newerKept.countDown()
        }
        slow.join(10_000)
        return slowResult to otherResult
    }

    // The distribution points

    @Test
    fun `downloads the CRL of the distribution point`() {
        assertEquals(listOf(crl), cache().crlsFor())
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `downloads only the first distribution point that serves a CRL`() {
        assertEquals(listOf(crl), cache().crlsFor(signerWithTwo))
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `falls through to the next distribution point when one fails`() {
        failing += first
        assertEquals(listOf(crl), cache().crlsFor(signerWithTwo))
        assertEquals(listOf(first, mirror), downloads)
    }

    @Test
    fun `a kept CRL of any distribution point spares the downloads`() {
        failing += first
        val cache = cache()
        cache.crlsFor(signerWithTwo)
        downloads.clear()
        after(59.minutes)

        assertEquals(listOf(crl), cache.crlsFor(signerWithTwo))
        assertEquals(emptyList(), downloads)
    }

    @Test
    fun `tries every distribution point before serving a previous CRL`() {
        val cache = cache()
        cache.crlsFor(signerWithTwo)
        downloads.clear()
        available = false
        after(2.hours)

        assertEquals(listOf(crl), cache.crlsFor(signerWithTwo))
        assertEquals(listOf(first, mirror), downloads)
    }

    @Test
    fun `a certificate without an HTTP or HTTPS distribution point gets no CRL and no download`() {
        val cache = cache()
        val ldap = "ldap://ldap.example.com/cn=Test%20Intermediate%20CA?certificateRevocationList"

        assertEquals(emptyList(), cache.crlsFor(pki.signerWithDistributionPoints()))
        assertEquals(emptyList(), cache.crlsFor(pki.signerWithDistributionPoints(ldap)))
        assertEquals(emptyList(), downloads)
    }

    @Test
    fun `a malformed distribution point does not hide the others`() {
        assertEquals(listOf(crl), cache().crlsFor(pki.signerWithDistributionPoints("https://exa mple.com/crl", first.toString())))
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `the issuer of a certificate is the next one in the path, and the trust anchor for the last one`() {
        val rootCrl = pki.rootCrl()
        served[URI(server.url("root.crl"))] = rootCrl

        assertEquals(listOf(crl, rootCrl), cache().crlsFor(pki.path, pki.root, listOf(pki.root)))
    }

    // The refresh

    @Test
    fun `reuses the CRL within the refresh interval`() {
        val cache = cache()
        cache.crlsFor()
        after(59.minutes)

        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(1, downloads.size)
    }

    @Test
    fun `downloads the CRL again after the refresh interval`() {
        val cache = cache()
        cache.crlsFor()
        after(1.hours)

        cache.crlsFor()
        assertEquals(2, downloads.size)
    }

    @Test
    fun `the same CRL downloaded again is kept for another refresh interval`() {
        val cache = cache()
        cache.crlsFor()
        after(1.hours)
        cache.crlsFor()
        after(59.minutes)

        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(2, downloads.size)
    }

    @Test
    fun `downloads the CRL again once it reaches its nextUpdate`() {
        val cache = cache(refreshInterval = Duration.INFINITE)
        cache.crlsFor()
        after(1.days)

        cache.crlsFor()
        assertEquals(2, downloads.size)
    }

    @Test
    fun `a kept CRL whose download time is after now is downloaded again`() {
        val store = MemoryStore()
        store.crls[first] = CrlStore.StoredCrl(crl, now + 3.days.toJavaDuration())

        assertEquals(listOf(crl), cache(store = store).crlsFor())
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `serves the previous CRL while the download fails, as long as the platform would use it`() {
        val cache = cache()
        cache.crlsFor()
        available = false
        after(2.hours)
        assertEquals(listOf(crl), cache.crlsFor())

        after(2.days)
        assertEquals(emptyList(), cache.crlsFor())
    }

    // Which CRLs are served and kept

    @Test
    fun `a downloaded CRL that the platform would not use is neither served nor kept, and the next distribution point is tried`() {
        val store = MemoryStore()
        served[first] = pki.intermediateCrl(signingKeys = pki.keyPair())

        assertEquals(listOf(crl), cache(store = store).crlsFor(signerWithTwo))
        assertEquals(listOf(first, mirror), downloads)
        assertEquals(setOf(mirror), store.crls.keys)
    }

    @Test
    fun `a kept CRL that the platform would not use for the certificate is not served`() {
        val store = MemoryStore()
        val caCertificatesOnly = IssuingDistributionPoint(null, false, true, null, false, false)
        val scope = Extension(Extension.issuingDistributionPoint, true, caCertificatesOnly.encoded)
        store.crls[first] = CrlStore.StoredCrl(pki.intermediateCrl(thisUpdate = now - 1.hours.toJavaDuration(), extensions = listOf(scope)), now)

        assertEquals(listOf(crl), cache(store = store).crlsFor())
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `a newer CRL replaces the kept one`() {
        val store = MemoryStore()
        val cache = cache(store = store)
        served[first] = older
        cache.crlsFor()
        served.remove(first)
        after(2.hours)

        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(crl, store.crls[first]?.crl)
    }

    @Test
    fun `an older CRL does not replace a newer one`() {
        val store = MemoryStore()
        val cache = cache(store = store)
        cache.crlsFor()
        served[first] = older
        after(2.hours)

        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(2, downloads.size)
        assertEquals(crl, store.crls[first]?.crl)
    }

    @Test
    fun `an older CRL does not replace a newer one that is past its nextUpdate`() {
        val store = MemoryStore()
        val cache = cache(store = store)
        val newer = pki.intermediateCrl(validity = 1.hours.toJavaDuration())
        served[first] = newer
        cache.crlsFor()
        served[first] = older
        after(2.hours)

        assertEquals(emptyList(), cache.crlsFor())
        assertEquals(newer, store.crls[first]?.crl)
    }

    @Test
    fun `an older CRL of another distribution point is not served instead of a newer kept one`() {
        val cache = cache()
        cache.crlsFor(signerWithTwo)
        failing += first
        served[mirror] = older
        after(2.hours)

        assertEquals(listOf(crl), cache.crlsFor(signerWithTwo))
        after(10.minutes)
        assertEquals(listOf(crl), cache.crlsFor(signerWithTwo))
    }

    @Test
    fun `an older CRL of another distribution point is not served after a newer kept one is past its nextUpdate`() {
        val store = MemoryStore()
        store.crls[first] = CrlStore.StoredCrl(pki.intermediateCrl(validity = 1.hours.toJavaDuration()), now)
        store.crls[mirror] = CrlStore.StoredCrl(older, now)
        failing += first
        served[mirror] = older
        after(2.hours)

        assertEquals(emptyList(), cache(store = store).crlsFor(signerWithTwo))
    }

    @Test
    fun `a newer CRL signed with another key does not keep out the CRL of the certificate's issuer`() {
        val store = MemoryStore()
        store.crls[first] = CrlStore.StoredCrl(pki.intermediateCrl(signingKeys = pki.keyPair()), now)
        served[first] = older

        assertEquals(listOf(older), cache(store = store).crlsFor())
        assertEquals(older, store.crls[first]?.crl)
    }

    @Test
    fun `a newer CRL kept by another validation during the downloads is served instead of an older one`() {
        val (slow, other) = overlappingValidations(crl, mapOf(mirror to older))

        assertEquals(listOf(crl), other)
        assertEquals(listOf(crl), slow)
    }

    @Test
    fun `a newer CRL kept by another validation is not served when it is not current for this validation`() {
        val later = pki.intermediateCrl(thisUpdate = now + 1.hours.toJavaDuration())
        val (slow, other) = overlappingValidations(later, mapOf(mirror to older), laterBy = 1.hours)

        assertEquals(listOf(later), other)
        assertEquals(emptyList(), slow)
    }

    @Test
    fun `an older CRL does not replace a newer one kept by another validation that is not current for this validation`() {
        val later = pki.intermediateCrl(thisUpdate = now + 1.hours.toJavaDuration())
        val (slow, other) = overlappingValidations(later, mapOf(first to older), certificate = signer, laterBy = 1.hours)

        assertEquals(listOf(later), other)
        assertEquals(emptyList(), slow)
    }

    @Test
    fun `a CRL kept by another validation is served when the downloads fail`() {
        val (slow, other) = overlappingValidations(crl, emptyMap())

        assertEquals(listOf(crl), other)
        assertEquals(listOf(crl), slow)
    }

    @Test
    fun `a CRL loaded from the store does not hide a newer one kept by another validation during the load`() {
        val slowLoading = CountDownLatch(1)
        val newerKept = CountDownLatch(1)
        val kept = CrlStore.StoredCrl(older, now - 59.minutes.toJavaDuration())
        val store = object : CrlStore {
            override fun load(uri: URI): CrlStore.StoredCrl {
                if (Thread.currentThread().name == "slow") {
                    slowLoading.countDown()
                    assertTrue(newerKept.await(10, TimeUnit.SECONDS))
                }
                return kept
            }

            override fun save(uri: URI, stored: CrlStore.StoredCrl) = Unit
        }
        val cache = CrlCache(store = store, clock = { now }, fetch = {
            if (Thread.currentThread().name == "slow") throw IOException("offline") else crl
        })
        var slowResult: List<X509CRL>? = null
        val slow = thread(name = "slow") { slowResult = cache.crlsFor() }
        assertTrue(slowLoading.await(10, TimeUnit.SECONDS))
        after(2.minutes)
        val otherResult = try {
            cache.crlsFor()
        } finally {
            newerKept.countDown()
        }
        slow.join(10_000)

        assertEquals(listOf(crl), otherResult)
        assertEquals(listOf(crl), slowResult)
    }

    // The store

    @Test
    fun `a CRL kept in the store outlives the cache`() {
        val store = MemoryStore()
        cache(store = store).crlsFor()
        available = false
        after(59.minutes)

        assertEquals(listOf(crl), cache(store = store).crlsFor())
        assertEquals(1, downloads.size)
    }

    @Test
    fun `a CRL kept in the store is downloaded again after the refresh interval`() {
        val store = MemoryStore()
        cache(store = store).crlsFor()
        after(1.hours)

        cache(store = store).crlsFor()
        assertEquals(2, downloads.size)
    }

    @Test
    fun `a failing store leaves the cache in memory`() {
        val failingStore = object : CrlStore {
            override fun load(uri: URI): CrlStore.StoredCrl = throw IOException("unreadable")
            override fun save(uri: URI, stored: CrlStore.StoredCrl) = throw IOException("unwritable")
        }
        val cache = cache(store = failingStore)

        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(listOf(crl), cache.crlsFor())
        assertEquals(1, downloads.size)
    }

    @Test
    fun `a failure of the store is passed to the error logger`() {
        val failingStore = object : CrlStore {
            override fun load(uri: URI): CrlStore.StoredCrl = throw IOException("unreadable")
            override fun save(uri: URI, stored: CrlStore.StoredCrl) = throw IOException("unwritable")
        }
        val logged = mutableListOf<String>()
        val cache = CrlCache(
            store = failingStore,
            errorLogger = { _, message, cause -> logged += "$message ${cause.message}" },
            fetch = { crl },
        )

        cache.crlsFor()
        assertEquals(setOf("CRL_STORE_FAILED unreadable", "CRL_STORE_FAILED unwritable"), logged.toSet())
    }

    @Test
    fun `a failed download is passed to the error logger`() {
        val logged = mutableListOf<String>()
        val cache = CrlCache(
            errorLogger = { _, message, cause -> logged += "$message ${cause.message}" },
            fetch = { throw IOException("offline") },
        )

        assertEquals(emptyList(), cache.crlsFor())
        assertEquals(listOf("CRL_DOWNLOAD_FAILED offline"), logged)
    }

    // Interruption, arguments and use

    @Test
    fun `an interrupted download is not followed by the next distribution point`() {
        val cache = CrlCache(fetch = { uri ->
            downloads += uri
            Thread.currentThread().interrupt()
            throw IOException("interrupted")
        })
        try {
            assertFailsWith<InterruptedException> { cache.crlsFor(signerWithTwo) }
            assertEquals(listOf(first), downloads)
        } finally {
            Thread.interrupted()
        }
    }

    @Test
    fun `a download that throws InterruptedException ends the search, also when the thread is not interrupted`() {
        val cache = CrlCache(fetch = { uri ->
            downloads += uri
            throw InterruptedException()
        })

        assertFailsWith<InterruptedException> { cache.crlsFor(signerWithTwo) }
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `a download that fails because another thread was interrupted is a failed download`() {
        val cache = CrlCache(fetch = { uri ->
            downloads += uri
            if (uri == first) throw IOException("interrupted", InterruptedException())
            crl
        })

        assertEquals(listOf(crl), cache.crlsFor(signerWithTwo))
        assertEquals(listOf(first, mirror), downloads)
        assertFalse(Thread.currentThread().isInterrupted)
    }

    @Test
    fun `a load that throws InterruptedException ends the search`() {
        val store = object : CrlStore {
            override fun load(uri: URI): CrlStore.StoredCrl = throw InterruptedException()
            override fun save(uri: URI, stored: CrlStore.StoredCrl) = Unit
        }

        assertFailsWith<InterruptedException> { cache(store = store).crlsFor() }
        assertEquals(emptyList(), downloads)
    }

    @Test
    fun `a save that throws InterruptedException ends the search`() {
        val store = object : CrlStore {
            override fun load(uri: URI): CrlStore.StoredCrl? = null
            override fun save(uri: URI, stored: CrlStore.StoredCrl) = throw InterruptedException()
        }

        assertFailsWith<InterruptedException> { cache(store = store).crlsFor() }
        assertEquals(listOf(first), downloads)
    }

    @Test
    fun `the refresh interval must be positive`() {
        assertFailsWith<IllegalArgumentException> { cache(refreshInterval = Duration.ZERO) }
        assertFailsWith<IllegalArgumentException> { cache(refreshInterval = (-1).hours) }
    }

    @Test
    fun `the download timeout must be from 1 millisecond to about 24 days`() {
        // HttpURLConnection takes its timeouts as an Int of milliseconds.
        assertFailsWith<IllegalArgumentException> { CrlCache(downloadTimeout = 999.microseconds) }
        assertFailsWith<IllegalArgumentException> { CrlCache(downloadTimeout = (Int.MAX_VALUE + 1L).milliseconds) }
        CrlCache(downloadTimeout = 1.milliseconds)
        CrlCache(downloadTimeout = Int.MAX_VALUE.milliseconds)
    }

    @Test
    fun `a path validated with the cache needs no request by the platform`() {
        val rootCrlUri = URI(server.url("root.crl"))
        served[rootCrlUri] = pki.rootCrl()
        val trustStore = ReaderTrustStoreImpl(
            trustedCertificates = listOf(pki.root),
            profileValidation = { _, _ -> true },
            errorLogger = { _, _, _ -> },
            revocationPolicy = RevocationPolicy.HardFail,
            crlSource = cache(),
        )

        assertTrue(trustStore.validateCertificationTrustPath(pki.path))
        assertEquals(listOf(URI(server.url("intermediate.crl")), rootCrlUri), downloads)
        assertEquals(emptyList(), server.requests)
    }
}
