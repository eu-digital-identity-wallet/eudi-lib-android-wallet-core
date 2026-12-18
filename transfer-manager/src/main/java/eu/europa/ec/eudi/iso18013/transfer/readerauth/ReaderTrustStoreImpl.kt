/*
 *  Copyright (c) 2025-2026 European Commission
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

import android.util.Log
import eu.europa.ec.eudi.iso18013.transfer.readerauth.profile.ProfileValidation
import org.bouncycastle.asn1.x500.X500Name
import java.security.InvalidAlgorithmParameterException
import java.security.NoSuchAlgorithmException
import java.security.cert.CertPathValidator
import java.security.cert.CertPathValidatorException
import java.security.cert.CertStore
import java.security.cert.CertificateException
import java.security.cert.CertificateFactory
import java.security.cert.CollectionCertStoreParameters
import java.security.cert.PKIXCertPathValidatorResult
import java.security.cert.PKIXParameters
import java.security.cert.PKIXRevocationChecker
import java.security.cert.TrustAnchor
import java.security.cert.X509Certificate
import java.util.Date
import java.util.concurrent.ExecutionException
import java.util.concurrent.FutureTask
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ThreadPoolExecutor
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import kotlin.time.Duration

/**
 * @param crlSource supplies the CRLs for the revocation checking, or `null` to let the platform
 * download every CRL from its distribution point; see [CrlSource]
 * @param revocationCheckTimeout the upper bound for the validation of a trust path against the
 * trusted certificates, with its revocation checking, or `null` (the default) for no bound; must be
 * positive. The profile validation that follows is not bounded. With a bound, the validation runs
 * on a worker thread, which also calls [crlSource] and may call [errorLogger]; [errorLogger] is
 * also called on the calling thread. At most four such validations run at once, across all trust
 * stores; the others wait within their bound. When the bound is exceeded, the validation fails,
 * except under [RevocationPolicy.SoftFail] without a [crlSource], where a path that is valid
 * without revocation checking is accepted. A CRL download of the platform does not stop when the
 * bound is exceeded, and keeps its worker busy until it ends; while four workers are busy, the
 * validations of every trust store wait until their bound is exceeded.
 */
class ReaderTrustStoreImpl(
    private val trustedCertificates: List<X509Certificate>,
    private val profileValidation: ProfileValidation,
    private var errorLogger: ((tag: String, message: String, cause: Throwable) -> Unit) = DEFAULT_ERROR_LOGGER,
    private val revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail,
    private val crlSource: CrlSource?,
    private val revocationCheckTimeout: Duration? = null,
) : ReaderTrustStore {

    init {
        require(revocationCheckTimeout == null || revocationCheckTimeout.isPositive()) {
            "revocationCheckTimeout must be positive"
        }
    }

    /** Creates a trust store without a [CrlSource] and without a revocation check timeout. */
    constructor(
        trustedCertificates: List<X509Certificate>,
        profileValidation: ProfileValidation,
        errorLogger: (tag: String, message: String, cause: Throwable) -> Unit = DEFAULT_ERROR_LOGGER,
        revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail,
    ) : this(trustedCertificates, profileValidation, errorLogger, revocationPolicy, crlSource = null)

    private val trustedCertMap: Map<X500Name, X509Certificate> by lazy {
        trustedCertificates.associateBy { X500Name(it.subjectX500Principal.name) }
    }

    override fun createCertificationTrustPath(chain: List<X509Certificate>): List<X509Certificate>? {
        for (certificate in chain) {
            val x500Name = X500Name(certificate.issuerX500Principal.name)
            trustedCertMap[x500Name]?.let {
                return listOf(certificate, it)
            }
        }
        return null
    }

    /**
     * Validates the certification trust path of a document signer.
     *
     * This function verifies the certificate chain against a set of trusted certificates,
     * performs revocation checking based on the configured [RevocationPolicy],
     * and performs additional profile validation on the signer's certificate.
     * With a [CrlSource], the path is validated with [validateCertificationPath].
     *
     * @param chainToDocumentSigner The certificate chain leading to the document signer's certificate.
     * @return `true` if the certification trust path is valid, `false` otherwise.
     */
    override fun validateCertificationTrustPath(chainToDocumentSigner: List<X509Certificate>): Boolean {
        if (chainToDocumentSigner.isEmpty()) return false

        val firstTrustedIndex = (1 until chainToDocumentSigner.size)
            .firstOrNull { chainToDocumentSigner[it] in trustedCertificates }
        val certificationPath =
            firstTrustedIndex?.let { chainToDocumentSigner.take(it) } ?: chainToDocumentSigner

        return try {
            val trustedRootCA = validatePathWithinTimeout(certificationPath)
            profileValidation.validate(certificationPath, trustedRootCA)
        } catch (e: Exception) {
            when (e) {
                is InvalidAlgorithmParameterException ->
                    errorLogger(TAG, "INVALID_ALGORITHM_PARAMETER", e)
                is NoSuchAlgorithmException -> errorLogger(TAG, "NO_SUCH_ALGORITHM", e)
                is CertificateException -> errorLogger(TAG, "CERTIFICATE_ERROR", e)
                is CertPathValidatorException -> errorLogger(TAG, "CERTIFICATE_PATH_ERROR", e)
                is TimeoutException -> errorLogger(TAG, "CERTIFICATE_PATH_TIMEOUT", e)
                else -> errorLogger(TAG, "UNKNOWN_ERROR", e)
            }
            false
        }
    }

    /**
     * Runs [validatePath] on the calling thread without a [revocationCheckTimeout], else on a worker
     * thread for at most [revocationCheckTimeout].
     *
     * @throws TimeoutException when [revocationCheckTimeout] is exceeded, unless the path is accepted
     * under [RevocationPolicy.SoftFail] without a [CrlSource]
     */
    private fun validatePathWithinTimeout(certificationPath: List<X509Certificate>): X509Certificate {
        val timeout = revocationCheckTimeout ?: return validatePath(certificationPath)
        val task = FutureTask { validatePath(certificationPath) }
        validationExecutor.execute(task)
        return try {
            task.get(timeout.inWholeNanoseconds, TimeUnit.NANOSECONDS)
        } catch (e: TimeoutException) {
            task.cancel(true)
            validationExecutor.remove(task)
            if (crlSource != null || revocationPolicy !is RevocationPolicy.SoftFail) throw e
            // Under SoftFail without a source, a timeout is tolerated as an unavailable CRL.
            validateWithoutCrlSource(certificationPath, RevocationPolicy.NoCheck)
                .also { errorLogger(TAG, "REVOCATION_CHECK_TIMEOUT_TOLERATED", e) }
        } catch (e: InterruptedException) {
            task.cancel(true)
            validationExecutor.remove(task)
            Thread.currentThread().interrupt()
            throw e
        } catch (e: ExecutionException) {
            throw e.cause ?: e
        }
    }

    /** Validates [certificationPath] and returns the trusted certificate it chains to. */
    private fun validatePath(certificationPath: List<X509Certificate>): X509Certificate =
        if (crlSource != null && revocationPolicy !is RevocationPolicy.NoCheck) {
            crlSource.validateCertificationPath(certificationPath, trustedCertificates, revocationPolicy, errorLogger)
        } else {
            validateWithoutCrlSource(certificationPath, revocationPolicy)
        }

    /**
     * Validates [certificationPath] as without a [CrlSource], with [policy], and returns the trusted
     * certificate it chains to.
     */
    private fun validateWithoutCrlSource(
        certificationPath: List<X509Certificate>,
        policy: RevocationPolicy,
    ): X509Certificate {
        val certStore = CertStore.getInstance(
            "Collection",
            CollectionCertStoreParameters(trustedCertificates),
        )
        val trustAnchors = trustedCertificates.map {
            TrustAnchor(it, null)
        }.toSet()

        val validator = CertPathValidator.getInstance("PKIX")
        val params = PKIXParameters(trustAnchors).apply {
            addCertStore(certStore)
            date = Date()

            when (policy) {
                is RevocationPolicy.NoCheck -> {
                    isRevocationEnabled = false
                }
                is RevocationPolicy.HardFail -> {
                    isRevocationEnabled = true
                    val checker = validator.revocationChecker as PKIXRevocationChecker
                    checker.options = setOf(
                        PKIXRevocationChecker.Option.PREFER_CRLS,
                        PKIXRevocationChecker.Option.NO_FALLBACK,
                    )
                    addCertPathChecker(checker)
                }
                is RevocationPolicy.SoftFail -> {
                    isRevocationEnabled = true
                    val checker = validator.revocationChecker as PKIXRevocationChecker
                    checker.options = setOf(
                        PKIXRevocationChecker.Option.PREFER_CRLS,
                        PKIXRevocationChecker.Option.NO_FALLBACK,
                        PKIXRevocationChecker.Option.SOFT_FAIL,
                    )
                    addCertPathChecker(checker)
                }
            }
        }

        val certPath = CertificateFactory.getInstance("X.509")
            .generateCertPath(certificationPath)
        val certPathValidationResult = validator
            .validate(certPath, params) as PKIXCertPathValidatorResult
        return certPathValidationResult.trustAnchor.trustedCert
    }

    companion object {
        private const val TAG = "ReaderTrustStoreImpl"

        private val DEFAULT_ERROR_LOGGER: (tag: String, message: String, cause: Throwable) -> Unit = { tag, message, cause ->
            Log.d(tag, message, cause)
        }

        private const val MAX_VALIDATION_WORKERS = 4

        // A validation that finds every worker busy waits in the queue, within its bound; it is removed
        // from the queue when the bound is exceeded.
        @get:JvmSynthetic
        internal val validationExecutor = ThreadPoolExecutor(
            MAX_VALIDATION_WORKERS,
            MAX_VALIDATION_WORKERS,
            60L,
            TimeUnit.SECONDS,
            LinkedBlockingQueue<Runnable>(),
        ) { runnable ->
            Thread(runnable, "ReaderTrustStore-validation").apply { isDaemon = true }
        }.apply { allowCoreThreadTimeOut(true) }
    }
}
