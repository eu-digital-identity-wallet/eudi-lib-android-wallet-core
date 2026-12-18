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

import java.security.GeneralSecurityException
import java.security.NoSuchAlgorithmException
import java.security.NoSuchProviderException
import java.security.Security
import java.security.cert.CertPath
import java.security.cert.CertPathValidator
import java.security.cert.CertPathValidatorException
import java.security.cert.CertPathValidatorException.BasicReason
import java.security.cert.CRLReason
import java.security.cert.CertStore
import java.security.cert.CertificateFactory
import java.security.cert.CertificateRevokedException
import java.security.cert.CollectionCertStoreParameters
import java.security.cert.PKIXCertPathValidatorResult
import java.security.cert.PKIXParameters
import java.security.cert.PKIXRevocationChecker
import java.security.cert.TrustAnchor
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.time.Instant
import java.util.Date

/**
 * Validates [certificationPath] against [trustedCertificates] with the platform's PKIX validator and
 * the CRLs of this source, and returns the trusted certificate that issued the last certificate of
 * the path.
 *
 * The path is first validated without revocation checking; only a trusted path is given to the
 * source. The platform's revocation checker then validates the path with the supplied CRLs. It
 * downloads a CRL only when it does not accept a supplied one, for example because of its signature
 * algorithm. A certificate without a supplied CRL is handled by [revocationPolicy]:
 * - [RevocationPolicy.HardFail]: the validation fails.
 * - [RevocationPolicy.SoftFail]: the validation succeeds, and this is logged, only if the signer is
 *   the only certificate without a CRL and no supplied CRL of its issuer lists it.
 * - [RevocationPolicy.NoCheck]: revocation is not checked and the source is not called.
 *
 * @param certificationPath the certificates to check, starting with the signer, without a trusted
 * certificate at the end
 * @param trustedCertificates the trusted certificates
 * @param revocationPolicy how a certificate without a CRL is handled
 * @param errorLogger logs an exception from the source, and a signer accepted without a CRL
 * @return the trusted certificate that issued the last certificate of [certificationPath]
 * @throws IllegalArgumentException when [certificationPath] is empty
 * @throws CertPathValidatorException when the path is not valid, a certificate is revoked, or a CRL
 * is missing as described above
 * @throws NoSuchProviderException when the platform's provider is not installed
 * @throws InterruptedException when the source throws it
 */
@Throws(GeneralSecurityException::class, InterruptedException::class)
fun CrlSource.validateCertificationPath(
    certificationPath: List<X509Certificate>,
    trustedCertificates: List<X509Certificate>,
    revocationPolicy: RevocationPolicy,
    errorLogger: (tag: String, message: String, cause: Throwable) -> Unit,
): X509Certificate {
    require(certificationPath.isNotEmpty()) { "The certification path must not be empty" }
    val now = Instant.now()
    val certPath = CertificateFactory.getInstance("X.509").generateCertPath(certificationPath)
    val trustedStore = CertStore.getInstance("Collection", CollectionCertStoreParameters(trustedCertificates))
    val withoutRevocation = PKIXParameters(trustedCertificates.map { TrustAnchor(it, null) }.toSet()).apply {
        addCertStore(trustedStore)
        date = Date.from(now)
        isRevocationEnabled = false
    }
    val trustAnchor = (platformCertPathValidator().validate(certPath, withoutRevocation) as PKIXCertPathValidatorResult)
        .trustAnchor.trustedCert
    if (revocationPolicy is RevocationPolicy.NoCheck) return trustAnchor

    val crls = try {
        crlsFor(certificationPath, trustAnchor, trustedCertificates)
    } catch (e: InterruptedException) {
        Thread.currentThread().interrupt()
        throw e
    } catch (e: Exception) {
        errorLogger(TAG, "CRL_SOURCE_ERROR", e)
        emptyList()
    }
    val withoutCrl = certificationPath.indices.filter { index ->
        val issuer = certificationPath.getOrNull(index + 1) ?: trustAnchor
        crls.none { it.isUsedByPlatformFor(certificationPath[index], issuer, issuer == trustAnchor, now) }
    }
    val softFail = revocationPolicy is RevocationPolicy.SoftFail
    val signerIssuer = certificationPath.getOrNull(1) ?: trustAnchor
    when {
        withoutCrl.isEmpty() -> try {
            validateWithCrls(certPath, trustAnchor, trustedCertificates, crls, now)
        } catch (e: CertPathValidatorException) {
            // Under SoftFail, a failed download of the platform is accepted only for the signer (index 0).
            if (!softFail || e.index != 0 || e.reason != BasicReason.UNDETERMINED_REVOCATION_STATUS) throw e
            rejectIfListed(certPath, signerIssuer, crls, now)
            errorLogger(TAG, SIGNER_WITHOUT_CRL, e)
        }
        softFail && withoutCrl == listOf(0) -> {
            // The CA certificates are checked without the signer, whose CRL is missing.
            if (certificationPath.size > 1) {
                val issuers = CertificateFactory.getInstance("X.509").generateCertPath(certificationPath.drop(1))
                validateWithCrls(issuers, trustAnchor, trustedCertificates, crls, now)
            }
            rejectIfListed(certPath, signerIssuer, crls, now)
            errorLogger(TAG, SIGNER_WITHOUT_CRL, missingCrl(certPath, 0))
        }
        else -> throw missingCrl(certPath, withoutCrl.first())
    }
    return trustAnchor
}

/** Validates [certPath] against [trustAnchor] with the platform's revocation checker and [crls]. */
private fun validateWithCrls(
    certPath: CertPath,
    trustAnchor: X509Certificate,
    trustedCertificates: List<X509Certificate>,
    crls: List<X509CRL>,
    now: Instant,
) {
    val validator = platformCertPathValidator()
    val checker = validator.revocationChecker as PKIXRevocationChecker
    checker.options = setOf(PKIXRevocationChecker.Option.PREFER_CRLS, PKIXRevocationChecker.Option.NO_FALLBACK)
    val params = PKIXParameters(setOf(TrustAnchor(trustAnchor, null))).apply {
        addCertStore(CertStore.getInstance("Collection", CollectionCertStoreParameters(trustedCertificates + crls)))
        date = Date.from(now)
        isRevocationEnabled = true
        addCertPathChecker(checker)
    }
    validator.validate(certPath, params)
}

/** Rejects the signer of [certPath] when a CRL of [crls] from [issuer] lists it as revoked before [now]. */
private fun rejectIfListed(certPath: CertPath, issuer: X509Certificate, crls: List<X509CRL>, now: Instant) {
    val signer = certPath.certificates.first() as X509Certificate
    for (crl in crls) {
        if (crl.issuerX500Principal != signer.issuerX500Principal) continue
        if (runCatching { crl.verify(issuer.publicKey) }.isFailure) continue
        val entry = crl.getRevokedCertificate(signer) ?: continue
        if (entry.revocationReason == CRLReason.REMOVE_FROM_CRL) continue
        if (!entry.revocationDate.before(Date.from(now))) continue
        val revoked = CertificateRevokedException(
            entry.revocationDate,
            entry.revocationReason ?: CRLReason.UNSPECIFIED,
            crl.issuerX500Principal,
            emptyMap(),
        )
        throw CertPathValidatorException(revoked.message, revoked, certPath, 0, BasicReason.REVOKED)
    }
}

private fun missingCrl(certPath: CertPath, index: Int) = CertPathValidatorException(
    "No CRL available for a certificate of the path",
    null,
    certPath,
    index,
    BasicReason.UNDETERMINED_REVOCATION_STATUS,
)

/**
 * The PKIX validator of the platform's provider.
 *
 * @throws NoSuchProviderException when the platform's provider is not installed
 * @throws NoSuchAlgorithmException when that provider has no PKIX validator
 */
@Throws(NoSuchProviderException::class, NoSuchAlgorithmException::class)
internal fun platformCertPathValidator(): CertPathValidator {
    val provider = PLATFORM_PROVIDERS.firstNotNullOfOrNull { Security.getProvider(it) }
        ?: throw NoSuchProviderException("None of the providers $PLATFORM_PROVIDERS is installed")
    return CertPathValidator.getInstance("PKIX", provider)
}

private val PLATFORM_PROVIDERS = listOf("CertPathProvider", "SUN")

private const val TAG = "CrlSourceValidation"

private const val SIGNER_WITHOUT_CRL = "SIGNER_ACCEPTED_WITHOUT_CRL"
