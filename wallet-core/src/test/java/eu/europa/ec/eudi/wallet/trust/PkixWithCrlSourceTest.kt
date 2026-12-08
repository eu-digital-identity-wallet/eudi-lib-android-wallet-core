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
import eu.europa.ec.eudi.etsi1196x2.consultation.ValidateCertificateChainUsingPKIXJvm
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlSource
import kotlinx.coroutines.test.runTest
import org.bouncycastle.asn1.x509.DistributionPointName
import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.GeneralName
import org.bouncycastle.asn1.x509.GeneralNames
import org.bouncycastle.asn1.x509.IssuingDistributionPoint
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.junit.After
import org.junit.Test
import java.security.Security
import java.security.cert.TrustAnchor
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertSame

class PkixWithCrlSourceTest {

    private val server = CrlTestServer()
    private val pki = CrlTestPki(server)
    private val withoutSource = ValidateCertificateChainUsingPKIXJvm(customization = { isRevocationEnabled = false })

    @After
    fun close() = server.close()

    private suspend fun PkixRevocationPolicy.validate(
        chain: List<X509Certificate>,
        vararg crls: X509CRL,
    ): CertificationChainValidation<TrustAnchor> =
        withCrlSource(CrlSource { _, _, _ -> crls.toList() }, withoutSource, logger = null)
            .invoke(chain, NonEmptyList(listOf(TrustAnchor(pki.root, null))))

    @Test
    fun `CRLOnly rejects a signer without a CRL without requests`() = runTest {
        assertIs<CertificationChainValidation.NotTrusted>(PkixRevocationPolicy.CRLOnly.validate(pki.path, pki.rootCrl()))
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `SoftFail accepts a signer without a CRL without requests`() = runTest {
        assertIs<CertificationChainValidation.Trusted<TrustAnchor>>(PkixRevocationPolicy.SoftFail.validate(pki.path, pki.rootCrl()))
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `a chain that ends with the trust anchor's certificate is validated without it`() = runTest {
        // The root CA's CRL covers only its distribution point, which the root CA's certificate does not
        // have, so there is no CRL for the root CA's certificate.
        val distributionPoint = DistributionPointName(GeneralNames(GeneralName(GeneralName.uniformResourceIdentifier, server.url("root.crl"))))
        val scope = IssuingDistributionPoint(distributionPoint, false, false, null, false, false)
        val rootCrl = pki.rootCrl(extensions = listOf(Extension(Extension.issuingDistributionPoint, true, scope.encoded)))
        val chain = pki.path + pki.root
        val result = PkixRevocationPolicy.CRLOnly.validate(chain, rootCrl, pki.intermediateCrl())
        assertEquals(pki.root, assertIs<CertificationChainValidation.Trusted<TrustAnchor>>(result).trustAnchor.trustedCert)
        assertEquals(emptyList(), server.requests)
    }

    @Test
    fun `CRLPriority uses the supplied CRLs and downloads a missing one`() = runTest {
        assertIs<CertificationChainValidation.Trusted<TrustAnchor>>(
            PkixRevocationPolicy.CRLPriority.validate(pki.path, pki.rootCrl(), pki.intermediateCrl()),
        )
        assertEquals(emptyList(), server.requests)
        assertIs<CertificationChainValidation.NotTrusted>(PkixRevocationPolicy.CRLPriority.validate(pki.path, pki.rootCrl()))
        assertEquals(listOf("/intermediate.crl"), server.requests)
    }

    @Test
    fun `CRLPriority uses the platform's validator when another provider comes first`() = runTest {
        val installed = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME)
        val installedPosition = Security.getProviders().indexOf(installed) + 1
        Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
        Security.insertProviderAt(BouncyCastleProvider(), 1)
        try {
            assertIs<CertificationChainValidation.NotTrusted>(PkixRevocationPolicy.CRLPriority.validate(pki.path, pki.rootCrl()))
            assertEquals(listOf("/intermediate.crl"), server.requests)
        } finally {
            Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
            installed?.let { Security.insertProviderAt(it, installedPosition) }
        }
    }

    @Test
    fun `an empty chain is rejected as without a source`() = runTest {
        val anchors = NonEmptyList(listOf(TrustAnchor(pki.root, null)))
        assertFailsWith<IllegalArgumentException> { withoutSource(emptyList(), anchors) }
        val withSource = PkixRevocationPolicy.entries - PkixRevocationPolicy.Disabled
        for (policy in withSource) {
            assertFailsWith<IllegalArgumentException> { policy.validate(emptyList()) }
        }
    }

    @Test
    fun `Disabled keeps the validator without a source`() {
        val source = CrlSource { _, _, _ -> error("not called") }
        assertSame(withoutSource, PkixRevocationPolicy.Disabled.withCrlSource(source, withoutSource, logger = null))
    }
}
