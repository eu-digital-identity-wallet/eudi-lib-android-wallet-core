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

package eu.europa.ec.eudi.wallet.trust

import eu.europa.ec.eudi.etsi1196x2.consultation.CertificationChainValidation
import eu.europa.ec.eudi.etsi1196x2.consultation.NonEmptyList
import eu.europa.ec.eudi.etsi1196x2.consultation.ValidateCertificateChainUsingPKIX
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlSource
import eu.europa.ec.eudi.iso18013.transfer.readerauth.RevocationPolicy
import eu.europa.ec.eudi.iso18013.transfer.readerauth.validateCertificationPath
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.logging.Logger
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.InvalidAlgorithmParameterException
import java.security.NoSuchProviderException
import java.security.Security
import java.security.cert.CertPathValidator
import java.security.cert.CertPathValidatorException
import java.security.cert.CertStore
import java.security.cert.CertificateFactory
import java.security.cert.CollectionCertStoreParameters
import java.security.cert.PKIXCertPathValidatorResult
import java.security.cert.PKIXParameters
import java.security.cert.PKIXRevocationChecker
import java.security.cert.TrustAnchor
import java.security.cert.X509Certificate
import java.util.Date
import java.util.EnumSet

private typealias PkixValidator = ValidateCertificateChainUsingPKIX<List<X509Certificate>, TrustAnchor>

/**
 * Returns the PKIX validator of the ETSI trust pipeline for this policy with [crlSource], given [pkix],
 * the validator without a source:
 * - [PkixRevocationPolicy.Disabled]: [pkix], and the source is not called.
 * - [PkixRevocationPolicy.CRLOnly] and [PkixRevocationPolicy.SoftFail]: [validateCertificationPath]
 *   with [RevocationPolicy.HardFail] and [RevocationPolicy.SoftFail].
 * - [PkixRevocationPolicy.CRLPriority] and [PkixRevocationPolicy.OCSPPriority]: the revocation
 *   checker of [platformCertPathValidator], with the options of the policy and the supplied CRLs. It
 *   downloads a CRL or asks OCSP for what it does not find in them; with `OCSPPriority`, it asks OCSP
 *   first.
 *
 * A trusted certificate that is its own issuer at the end of a chain is removed before the
 * validation, as a trust anchor is not part of the certification path (RFC 5280, section 6.1).
 */
internal fun PkixRevocationPolicy.withCrlSource(
    crlSource: CrlSource,
    pkix: PkixValidator,
    logger: Logger?,
): PkixValidator = when (this) {
    PkixRevocationPolicy.Disabled -> pkix
    PkixRevocationPolicy.CRLOnly -> PkixWithCrlSource(crlSource, RevocationPolicy.HardFail, logger)
    PkixRevocationPolicy.SoftFail -> PkixWithCrlSource(crlSource, RevocationPolicy.SoftFail, logger)
    PkixRevocationPolicy.CRLPriority ->
        PkixWithSuppliedCrls(crlSource, EnumSet.of(PKIXRevocationChecker.Option.PREFER_CRLS), logger)
    PkixRevocationPolicy.OCSPPriority ->
        PkixWithSuppliedCrls(crlSource, EnumSet.noneOf(PKIXRevocationChecker.Option::class.java), logger)
}

/** Validates a chain with [validateCertificationPath] and [revocationPolicy]. */
internal class PkixWithCrlSource(
    private val crlSource: CrlSource,
    private val revocationPolicy: RevocationPolicy,
    private val logger: Logger?,
) : PkixValidator {

    override suspend fun invoke(
        chain: List<X509Certificate>,
        trustAnchors: NonEmptyList<TrustAnchor>,
    ): CertificationChainValidation<TrustAnchor> = withContext(Dispatchers.IO) {
        val trustedCertificates = trustAnchors.list.mapNotNull { it.trustedCert }
        notTrustedOnFailure {
            val anchor = crlSource.validateCertificationPath(
                chain.withoutTrailingTrustAnchor(trustedCertificates),
                trustedCertificates,
                revocationPolicy,
                errorLogger = { tag, message, cause -> logger?.d(tag, "$message: $cause") },
            )
            CertificationChainValidation.Trusted(trustAnchors.list.first { it.trustedCert == anchor })
        }
    }
}

/**
 * Validates a chain with the revocation checker of [platformCertPathValidator], with
 * [revocationOptions] and the CRLs of [crlSource]. The source is called after the chain is validated
 * without revocation checking.
 */
internal class PkixWithSuppliedCrls(
    private val crlSource: CrlSource,
    private val revocationOptions: Set<PKIXRevocationChecker.Option>,
    private val logger: Logger?,
) : PkixValidator {

    override suspend fun invoke(
        chain: List<X509Certificate>,
        trustAnchors: NonEmptyList<TrustAnchor>,
    ): CertificationChainValidation<TrustAnchor> = withContext(Dispatchers.IO) {
        require(chain.isNotEmpty()) { "Chain must not be empty" }
        val trustedCertificates = trustAnchors.list.mapNotNull { it.trustedCert }
        val path = chain.withoutTrailingTrustAnchor(trustedCertificates)
        notTrustedOnFailure {
            val now = Date()
            val validator = platformCertPathValidator()
            val certPath = CertificateFactory.getInstance("X.509").generateCertPath(path)
            val withoutRevocation = PKIXParameters(trustedCertificates.map { TrustAnchor(it, null) }.toSet()).apply {
                date = now
                isRevocationEnabled = false
            }
            val anchor = (validator.validate(certPath, withoutRevocation) as PKIXCertPathValidatorResult)
                .trustAnchor.trustedCert
            val crls = try {
                crlSource.crlsFor(path, anchor, trustedCertificates)
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
                throw e
            } catch (e: Exception) {
                logger?.d(TAG, "CRL_SOURCE_ERROR: $e")
                emptyList()
            }
            val checker = validator.revocationChecker as PKIXRevocationChecker
            checker.options = revocationOptions
            val withRevocation = PKIXParameters(setOf(TrustAnchor(anchor, null))).apply {
                addCertStore(CertStore.getInstance("Collection", CollectionCertStoreParameters(crls)))
                date = now
                isRevocationEnabled = true
                addCertPathChecker(checker)
            }
            validator.validate(certPath, withRevocation)
            CertificationChainValidation.Trusted(trustAnchors.list.first { it.trustedCert == anchor })
        }
    }

    private companion object {
        const val TAG = "PkixWithSuppliedCrls"
    }
}

/**
 * Removes the last certificate when it is trusted and its own issuer, unless the chain is only that
 * certificate.
 */
private fun List<X509Certificate>.withoutTrailingTrustAnchor(trustedCertificates: List<X509Certificate>): List<X509Certificate> {
    if (size < 2) return this
    val last = last()
    val isTrustAnchor = last in trustedCertificates && last.subjectX500Principal == last.issuerX500Principal
    return if (isTrustAnchor) dropLast(1) else this
}

/** The PKIX validator of the platform's provider, as in [validateCertificationPath]. */
private fun platformCertPathValidator(): CertPathValidator {
    val provider = PLATFORM_PROVIDERS.firstNotNullOfOrNull { Security.getProvider(it) }
        ?: throw NoSuchProviderException("None of the providers $PLATFORM_PROVIDERS is installed")
    return CertPathValidator.getInstance("PKIX", provider)
}

private val PLATFORM_PROVIDERS = listOf("CertPathProvider", "SUN")

/**
 * Runs [validation], returning a [CertificationChainValidation.NotTrusted] for the failures that the
 * PKIX validator of the ETSI library also reports so, and for an interruption of the CRL source.
 */
private inline fun notTrustedOnFailure(
    validation: () -> CertificationChainValidation<TrustAnchor>,
): CertificationChainValidation<TrustAnchor> = try {
    validation()
} catch (e: CertPathValidatorException) {
    CertificationChainValidation.NotTrusted(e)
} catch (e: InvalidAlgorithmParameterException) {
    CertificationChainValidation.NotTrusted(e)
} catch (e: InterruptedException) {
    Thread.interrupted()
    CertificationChainValidation.NotTrusted(e)
}
