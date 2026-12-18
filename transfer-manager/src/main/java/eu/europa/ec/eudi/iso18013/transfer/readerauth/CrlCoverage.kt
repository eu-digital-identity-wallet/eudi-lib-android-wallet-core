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
import org.bouncycastle.asn1.ASN1OctetString
import org.bouncycastle.asn1.ASN1Primitive
import org.bouncycastle.asn1.x500.X500Name
import org.bouncycastle.asn1.x509.AuthorityKeyIdentifier
import org.bouncycastle.asn1.x509.CRLDistPoint
import org.bouncycastle.asn1.x509.DistributionPointName
import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.GeneralName
import org.bouncycastle.asn1.x509.GeneralNames
import org.bouncycastle.asn1.x509.IssuingDistributionPoint
import java.net.URI
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.security.cert.X509Extension
import java.time.Duration
import java.time.Instant
import javax.security.auth.x500.X500Principal

/**
 * Whether the platform's revocation checker uses this CRL for [certificate] in a validation at [now].
 * The CRL must:
 * - have a `nextUpdate` and be current, with the 15 minutes of clock skew that the platform allows;
 * - have the issuer of [certificate] as its issuer, and be signed with the key of [issuer];
 * - not name another key than [certificate] does in its authority key identifier;
 * - be signed by the trust anchor or by a certificate whose key usage includes `cRLSign`;
 * - have no critical extension other than the issuing distribution point;
 * - have an issuing distribution point, if any, that does not leave [certificate] out.
 *
 * Only the distribution points of [certificate] without reasons and without a CRL issuer are used;
 * without a CRL distribution points extension, its issuer name is its distribution point. The
 * platform's constraints on signature algorithms are not checked.
 *
 * @param issuer the certificate that issued [certificate]
 * @param issuerIsTrustAnchor whether [issuer] is the trust anchor of the validation
 */
internal fun X509CRL.isUsedByPlatformFor(
    certificate: X509Certificate,
    issuer: X509Certificate,
    issuerIsTrustAnchor: Boolean,
    now: Instant,
): Boolean = isCurrentAt(now) && appliesTo(certificate, issuer, issuerIsTrustAnchor)

/**
 * The conditions of [isUsedByPlatformFor] except the first: whether the platform uses this CRL for
 * [certificate] while it is current.
 */
internal fun X509CRL.appliesTo(
    certificate: X509Certificate,
    issuer: X509Certificate,
    issuerIsTrustAnchor: Boolean,
): Boolean =
    isSignedByIssuerOf(certificate, issuer, issuerIsTrustAnchor) &&
        criticalExtensionOIDs.orEmpty().all { it == Extension.issuingDistributionPoint.id } &&
        scopeIncludes(certificate)

/** The clock skew that the platform allows at both ends of a CRL's validity period. */
private val PLATFORM_CLOCK_SKEW: Duration = Duration.ofMinutes(15)

/** The `cRLSign` bit of [X509Certificate.getKeyUsage]. */
private const val CRL_SIGN = 6

internal fun X509CRL.isCurrentAt(now: Instant): Boolean {
    val nextUpdate = nextUpdate?.toInstant() ?: return false
    return !thisUpdate.toInstant().isAfter(now + PLATFORM_CLOCK_SKEW) &&
        !nextUpdate.isBefore(now - PLATFORM_CLOCK_SKEW)
}

private fun X509CRL.isSignedByIssuerOf(
    certificate: X509Certificate,
    issuer: X509Certificate,
    issuerIsTrustAnchor: Boolean,
): Boolean {
    if (issuerX500Principal != certificate.issuerX500Principal) return false
    val crlKey = authorityKeyIdentifier()?.keyIdentifier
    val certificateKey = certificate.authorityKeyIdentifier()?.keyIdentifier
    if (crlKey != null && certificateKey != null && !crlKey.contentEquals(certificateKey)) return false
    val maySignCrls = issuerIsTrustAnchor || issuer.keyUsage?.let { it.size > CRL_SIGN && it[CRL_SIGN] } == true
    return maySignCrls && runCatching { verify(issuer.publicKey) }.isSuccess
}

private fun X509CRL.scopeIncludes(certificate: X509Certificate): Boolean {
    if (!certificate.hasDistributionPointForAllReasons()) return false
    val extension = getExtensionValue(Extension.issuingDistributionPoint.id) ?: return true
    val distributionPointNames = certificate.distributionPointNames()
    val scope = runCatching {
        IssuingDistributionPoint.getInstance(ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(extension).octets))
    }.getOrNull() ?: return false
    val isCa = certificate.basicConstraints >= 0
    val point = scope.distributionPoint
    return scope.onlySomeReasons == null &&
        !scope.onlyContainsAttributeCerts() &&
        !(scope.onlyContainsUserCerts() && isCa) &&
        !(scope.onlyContainsCACerts() && !isCa) &&
        (point == null || point.type == DistributionPointName.FULL_NAME &&
            GeneralNames.getInstance(point.name).names.any { name -> distributionPointNames.any { it.isSameAs(name) } })
}

/**
 * Whether this name and [other] are the same as for the platform: URIs as [URI]s, directory names as
 * [X500Principal]s, which compare their canonical forms, and other names by their encoding.
 */
private fun GeneralName.isSameAs(other: GeneralName): Boolean = when {
    tagNo != other.tagNo -> false
    tagNo == GeneralName.uniformResourceIdentifier -> runCatching {
        URI(ASN1IA5String.getInstance(name).string) == URI(ASN1IA5String.getInstance(other.name).string)
    }.getOrDefault(false)
    tagNo == GeneralName.directoryName -> runCatching {
        X500Principal(X500Name.getInstance(name).encoded) == X500Principal(X500Name.getInstance(other.name).encoded)
    }.getOrDefault(false)
    else -> this == other
}

/**
 * Whether this certificate has a distribution point without reasons and without a CRL issuer, whatever
 * the form of its name, or no CRL distribution points extension.
 */
private fun X509Certificate.hasDistributionPointForAllReasons(): Boolean {
    val extension = getExtensionValue(Extension.cRLDistributionPoints.id) ?: return true
    return runCatching {
        CRLDistPoint.getInstance(ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(extension).octets))
            .distributionPoints
            .any { it.reasons == null && it.crlIssuer == null }
    }.getOrDefault(false)
}

/**
 * The full names of the distribution points of this certificate without reasons and without a CRL
 * issuer, or its issuer name when it has no CRL distribution points extension.
 */
internal fun X509Certificate.distributionPointNames(): List<GeneralName> {
    val extension = getExtensionValue(Extension.cRLDistributionPoints.id)
        ?: return listOf(GeneralName(X500Name.getInstance(issuerX500Principal.encoded)))
    return runCatching {
        CRLDistPoint.getInstance(ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(extension).octets))
            .distributionPoints
            .filter { it.reasons == null && it.crlIssuer == null }
            .mapNotNull { it.distributionPoint?.takeIf { name -> name.type == DistributionPointName.FULL_NAME } }
            .flatMap { GeneralNames.getInstance(it.name).names.asList() }
    }.getOrDefault(emptyList())
}

/** The authority key identifier extension, or `null` when it is absent or malformed. */
private fun X509Extension.authorityKeyIdentifier(): AuthorityKeyIdentifier? {
    val value = getExtensionValue(Extension.authorityKeyIdentifier.id) ?: return null
    return runCatching {
        AuthorityKeyIdentifier.getInstance(ASN1Primitive.fromByteArray(ASN1OctetString.getInstance(value).octets))
    }.getOrNull()
}
