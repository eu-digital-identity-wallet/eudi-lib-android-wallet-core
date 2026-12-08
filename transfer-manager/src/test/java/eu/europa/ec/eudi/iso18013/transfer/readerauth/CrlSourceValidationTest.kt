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

import org.bouncycastle.asn1.ASN1Integer
import org.bouncycastle.asn1.DERPrintableString
import org.bouncycastle.asn1.x500.RDN
import org.bouncycastle.asn1.x500.X500Name
import org.bouncycastle.asn1.x500.style.BCStyle
import org.bouncycastle.asn1.x509.CRLReason
import org.bouncycastle.asn1.x509.DistributionPointName
import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.GeneralName
import org.bouncycastle.asn1.x509.GeneralNames
import org.bouncycastle.asn1.x509.IssuingDistributionPoint
import org.bouncycastle.asn1.x509.KeyUsage
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.junit.After
import org.junit.Test
import java.security.Security
import java.security.cert.CertPathValidator
import java.security.cert.CertPathValidatorException
import java.security.cert.CertPathValidatorException.BasicReason
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.time.Duration
import java.time.Instant
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class CrlSourceValidationTest {

    private val server = CrlTestServer()
    private val logs = mutableListOf<String>()
    private val errorLogger: (String, String, Throwable) -> Unit = { _, message, _ -> logs += message }

    @After
    fun close() = server.close()

    private fun CrlTestPki.validate(
        policy: RevocationPolicy,
        vararg crls: X509CRL,
        path: List<X509Certificate> = this.path,
    ): X509Certificate =
        CrlSource { _, _, _ -> crls.toList() }.validateCertificationPath(path, listOf(root), policy, errorLogger)

    private fun assertMissingCrl(index: Int, validation: () -> Unit) {
        val e = assertFailsWith<CertPathValidatorException> { validation() }
        assertEquals(BasicReason.UNDETERMINED_REVOCATION_STATUS, e.reason)
        assertEquals(index, e.index)
    }

    // The rule

    @Test
    fun `a path with a supplied CRL for every certificate is valid without requests`() {
        val pki = CrlTestPki(server)
        assertEquals(pki.root, pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl()))
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a supplied CRL that lists the signer rejects it without requests`() {
        val pki = CrlTestPki(server)
        for (policy in listOf(RevocationPolicy.HardFail, RevocationPolicy.SoftFail)) {
            val e = assertFailsWith<CertPathValidatorException> {
                pki.validate(policy, pki.rootCrl(), pki.intermediateCrl(pki.signer))
            }
            assertEquals(BasicReason.REVOKED, e.reason)
        }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `HardFail rejects a signer without a CRL without requests`() {
        val pki = CrlTestPki(server)
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl()) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `HardFail rejects an intermediate CA without a CRL without requests`() {
        val pki = CrlTestPki(server)
        assertMissingCrl(1) { pki.validate(RevocationPolicy.HardFail, pki.intermediateCrl()) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail accepts and logs a signer without a CRL without requests`() {
        val pki = CrlTestPki(server)
        assertEquals(pki.root, pki.validate(RevocationPolicy.SoftFail, pki.rootCrl()))
        assertEquals(listOf("SIGNER_ACCEPTED_WITHOUT_CRL"), logs)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail with a signer without a CRL rejects a revoked intermediate CA`() {
        val pki = CrlTestPki(server)
        val e = assertFailsWith<CertPathValidatorException> {
            pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(pki.intermediate))
        }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail rejects an intermediate CA without a CRL without requests`() {
        val pki = CrlTestPki(server)
        assertMissingCrl(1) { pki.validate(RevocationPolicy.SoftFail, pki.intermediateCrl()) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail rejects a path when the platform does not use the CRL of a CA and cannot download it`() {
        // The platform does not accept MD5 signatures, which the library does not check.
        val pki = CrlTestPki(server, keyAlgorithm = "RSA")
        val e = assertFailsWith<CertPathValidatorException> {
            pki.validate(RevocationPolicy.SoftFail, pki.rootCrlSignedWith("MD5withRSA"), pki.intermediateCrl())
        }
        assertEquals(BasicReason.UNDETERMINED_REVOCATION_STATUS, e.reason)
        assertEquals(1, e.index)
        assertEquals(listOf("/root.crl"), server.requests)
    }

    @Test
    fun `HardFail rejects a signer whose CRL the platform does not use and cannot download`() {
        val pki = CrlTestPki(server, keyAlgorithm = "RSA")
        val crl = pki.intermediateCrl(signatureAlgorithm = "MD5withRSA")
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(listOf("/intermediate.crl"), server.requests)
    }

    @Test
    fun `SoftFail accepts and logs a signer whose CRL the platform does not use and cannot download`() {
        val pki = CrlTestPki(server, keyAlgorithm = "RSA")
        val crl = pki.intermediateCrl(signatureAlgorithm = "MD5withRSA")
        assertEquals(pki.root, pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), crl))
        assertEquals(listOf("SIGNER_ACCEPTED_WITHOUT_CRL"), logs)
        assertEquals(listOf("/intermediate.crl"), server.requests)
    }

    @Test
    fun `SoftFail rejects a signer listed in a CRL of its issuer that the platform does not use`() {
        val pki = CrlTestPki(server, signerDistributionPoint = SignerDistributionPoint.UriForSomeReasons)
        val e = assertFailsWith<CertPathValidatorException> {
            pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), pki.intermediateCrl(pki.signer))
        }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(0, e.index)
        assertEquals(emptyList(), logs)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail accepts a signer that a delta CRL of its issuer removes from the CRL`() {
        val pki = CrlTestPki(server)
        val delta = pki.intermediateCrl(
            pki.signer,
            reason = CRLReason.removeFromCRL,
            extensions = listOf(Extension(Extension.deltaCRLIndicator, true, ASN1Integer(1).encoded)),
        )
        assertEquals(pki.root, pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), delta))
        assertEquals(listOf("SIGNER_ACCEPTED_WITHOUT_CRL"), logs)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail rejects a signer listed in a CRL that the platform does not use and cannot download`() {
        val pki = CrlTestPki(server, keyAlgorithm = "RSA")
        val crl = pki.intermediateCrl(pki.signer, signatureAlgorithm = "MD5withRSA")
        val e = assertFailsWith<CertPathValidatorException> { pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), crl) }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(0, e.index)
        assertEquals(emptyList(), logs)
        assertEquals(listOf("/intermediate.crl"), server.requests)
    }

    // The source

    @Test
    fun `NoCheck does not call the source`() {
        val pki = CrlTestPki(server)
        var calls = 0
        val source = CrlSource { _, _, _ -> calls++; emptyList() }
        assertEquals(pki.root, source.validateCertificationPath(pki.path, listOf(pki.root), RevocationPolicy.NoCheck, errorLogger))
        assertEquals(0, calls)
    }

    @Test
    fun `an empty path is rejected and the source is not called`() {
        val pki = CrlTestPki(server)
        val source = CrlSource { _, _, _ -> error("not called") }
        assertFailsWith<IllegalArgumentException> {
            source.validateCertificationPath(emptyList(), listOf(pki.root), RevocationPolicy.HardFail, errorLogger)
        }
    }

    @Test
    fun `the source is not called for a path that is not trusted`() {
        val pki = CrlTestPki(server)
        val otherRoot = CrlTestPki(server).root
        var calls = 0
        val source = CrlSource { _, _, _ -> calls++; emptyList() }
        assertFailsWith<CertPathValidatorException> {
            source.validateCertificationPath(pki.path, listOf(otherRoot), RevocationPolicy.HardFail, errorLogger)
        }
        assertEquals(0, calls)
    }

    @Test
    fun `the source gets the path, the trust anchor and the trusted certificates`() {
        val pki = CrlTestPki(server)
        val otherRoot = CrlTestPki(server).root
        var arguments: Triple<List<X509Certificate>, X509Certificate, List<X509Certificate>>? = null
        val source = CrlSource { path, anchor, trusted ->
            arguments = Triple(path, anchor, trusted)
            listOf(pki.rootCrl(), pki.intermediateCrl())
        }
        source.validateCertificationPath(pki.path, listOf(otherRoot, pki.root), RevocationPolicy.HardFail, errorLogger)
        assertEquals(Triple(pki.path, pki.root, listOf(otherRoot, pki.root)), arguments)
    }

    @Test
    fun `an exception of the source is logged and handled as no CRLs`() {
        val pki = CrlTestPki(server)
        val source = CrlSource { _, _, _ -> throw IllegalStateException("source failed") }
        assertMissingCrl(0) {
            source.validateCertificationPath(pki.path, listOf(pki.root), RevocationPolicy.HardFail, errorLogger)
        }
        assertEquals(listOf("CRL_SOURCE_ERROR"), logs)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `an interruption of the source ends the validation`() {
        val pki = CrlTestPki(server)
        val source = CrlSource { _, _, _ -> throw InterruptedException() }
        try {
            assertFailsWith<InterruptedException> {
                source.validateCertificationPath(pki.path, listOf(pki.root), RevocationPolicy.SoftFail, errorLogger)
            }
            assertTrue(Thread.currentThread().isInterrupted)
        } finally {
            Thread.interrupted()
        }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `the validator of the platform's provider is used when another provider comes first`() {
        val installed = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME)
        val installedPosition = Security.getProviders().indexOf(installed) + 1
        Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
        Security.insertProviderAt(BouncyCastleProvider(), 1)
        try {
            assertEquals(BouncyCastleProvider.PROVIDER_NAME, CertPathValidator.getInstance("PKIX").provider.name)
            assertEquals("SUN", platformCertPathValidator().provider.name)
        } finally {
            Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
            installed?.let { Security.insertProviderAt(it, installedPosition) }
        }
    }

    // ReaderTrustStoreImpl

    private fun CrlTestPki.trustStore(policy: RevocationPolicy, crlSource: CrlSource?) = ReaderTrustStoreImpl(
        trustedCertificates = listOf(root),
        profileValidation = { _, _ -> true },
        errorLogger = errorLogger,
        revocationPolicy = policy,
        crlSource = crlSource,
    )

    @Test
    fun `ReaderTrustStoreImpl with a source uses the supplied CRLs`() {
        val pki = CrlTestPki(server)
        val source = CrlSource { _, _, _ -> listOf(pki.rootCrl(), pki.intermediateCrl()) }
        assertTrue(pki.trustStore(RevocationPolicy.HardFail, source).validateCertificationTrustPath(listOf(pki.signer, pki.intermediate, pki.root)))
        assertEquals(emptyList(), server.requests)
    }

    // Which supplied CRLs the platform uses: a CRL that it does not use is missing (rejected without a
    // request under HardFail); if the library expected it to use one, the platform would download.

    @Test
    fun `a CRL of a trust anchor whose key usage does not include cRLSign is used`() {
        val pki = CrlTestPki(server, rootKeyUsage = KeyUsage.keyCertSign)
        assertEquals(pki.root, pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl()))
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL of an intermediate CA without a key usage is not used`() {
        val pki = CrlTestPki(server, intermediateKeyUsage = null)
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl()) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL that does not verify with the key of the issuer is not used`() {
        val pki = CrlTestPki(server)
        val crl = pki.intermediateCrl(signingKeys = pki.keyPair())
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL of another issuer name is not used`() {
        val pki = CrlTestPki(server)
        val crl = pki.intermediateCrl(issuer = "CN=Other CA")
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL that names another key of the issuer is not used`() {
        val pki = CrlTestPki(server)
        val crl = pki.intermediateCrl(authorityKey = pki.keyPair().public)
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL past its nextUpdate is not used`() {
        val pki = CrlTestPki(server)
        val crl = pki.intermediateCrl(thisUpdate = Instant.now().minus(Duration.ofDays(2)), validity = Duration.ofDays(1))
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL issued up to 15 minutes ahead is used and one issued later is not`() {
        val pki = CrlTestPki(server)
        val tenMinutesAhead = pki.intermediateCrl(thisUpdate = Instant.now().plus(Duration.ofMinutes(10)))
        assertEquals(pki.root, pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), tenMinutesAhead))
        val twentyMinutesAhead = pki.intermediateCrl(thisUpdate = Instant.now().plus(Duration.ofMinutes(20)))
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), twentyMinutesAhead) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a delta CRL is not used`() {
        val pki = CrlTestPki(server)
        val crl = pki.intermediateCrl(extensions = listOf(Extension(Extension.deltaCRLIndicator, true, ASN1Integer(1).encoded)))
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL whose scope leaves the signer out is not used`() {
        val pki = CrlTestPki(server)
        val onlyCaCertificates = IssuingDistributionPoint(null, false, true, null, false, false)
        val crl = pki.intermediateCrl(extensions = listOf(Extension(Extension.issuingDistributionPoint, true, onlyCaCertificates.encoded)))
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL for a signer whose distribution point has reasons is not used`() {
        val pki = CrlTestPki(server, signerDistributionPoint = SignerDistributionPoint.UriForSomeReasons)
        assertMissingCrl(0) { pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl()) }
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL without an issuing distribution point is used for a signer whose distribution point is a relative name`() {
        val pki = CrlTestPki(server, signerDistributionPoint = SignerDistributionPoint.RelativeName)
        assertEquals(pki.root, pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl()))
        val e = assertFailsWith<CertPathValidatorException> {
            pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), pki.intermediateCrl(pki.signer))
        }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL whose distribution point is the issuer name is used for a signer without distribution points`() {
        val pki = CrlTestPki(server, signerDistributionPoint = SignerDistributionPoint.None)
        val issuerName = GeneralNames(GeneralName(X500Name(CrlTestPki.INTERMEDIATE)))
        val scope = IssuingDistributionPoint(DistributionPointName(issuerName), false, false, null, false, false)
        val crl = pki.intermediateCrl(extensions = listOf(Extension(Extension.issuingDistributionPoint, true, scope.encoded)))
        assertEquals(pki.root, pki.validate(RevocationPolicy.HardFail, pki.rootCrl(), crl))
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL whose distribution point differs only in the case of the scheme is used`() {
        val pki = CrlTestPki(server)
        val distributionPoint = server.url("intermediate.crl").replaceFirst("http", "HTTP")
        val scope = IssuingDistributionPoint(
            DistributionPointName(GeneralNames(GeneralName(GeneralName.uniformResourceIdentifier, distributionPoint))),
            false, false, null, false, false,
        )
        val crl = pki.intermediateCrl(pki.signer, extensions = listOf(Extension(Extension.issuingDistributionPoint, true, scope.encoded)))
        val e = assertFailsWith<CertPathValidatorException> { pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), crl) }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a CRL whose distribution point is the issuer name in another encoding is used`() {
        val pki = CrlTestPki(server, signerDistributionPoint = SignerDistributionPoint.None)
        val printableName = X500Name(arrayOf(RDN(BCStyle.CN, DERPrintableString(CrlTestPki.INTERMEDIATE.removePrefix("CN=")))))
        val scope = IssuingDistributionPoint(DistributionPointName(GeneralNames(GeneralName(printableName))), false, false, null, false, false)
        val crl = pki.intermediateCrl(pki.signer, extensions = listOf(Extension(Extension.issuingDistributionPoint, true, scope.encoded)))
        val e = assertFailsWith<CertPathValidatorException> { pki.validate(RevocationPolicy.SoftFail, pki.rootCrl(), crl) }
        assertEquals(BasicReason.REVOKED, e.reason)
        assertEquals(emptyList(), server.requests)
    }
}
