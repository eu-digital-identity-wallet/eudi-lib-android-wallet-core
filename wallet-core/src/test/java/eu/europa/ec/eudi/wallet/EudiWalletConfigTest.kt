/*
 * Copyright (c) 2023-2025 European Commission
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package eu.europa.ec.eudi.wallet

import eu.europa.ec.eudi.iso18013.transfer.readerauth.ReaderTrustStore
import eu.europa.ec.eudi.iso18013.transfer.readerauth.RevocationPolicy
import eu.europa.ec.eudi.wallet.document.KeyProtectionPolicy
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager
import eu.europa.ec.eudi.wallet.logging.Logger
import eu.europa.ec.eudi.wallet.transfer.openId4vp.ClientIdScheme
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.transfer.openId4vp.EncryptionAlgorithm
import eu.europa.ec.eudi.wallet.transfer.openId4vp.EncryptionMethod
import eu.europa.ec.eudi.wallet.transfer.openId4vp.Format
import eu.europa.ec.eudi.wallet.transfer.openId4vp.PreregisteredVerifier
import io.mockk.mockk
import java.security.cert.X509Certificate
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class EudiWalletConfigTest {

    @Test
    fun testInvoke() {
        val readerCertificate1 = mockk<X509Certificate>()
        val readerCertificate2 = mockk<X509Certificate>()
        val config = EudiWalletConfig {
            configureReaderTrustStore(readerCertificate1, readerCertificate2)
            configureLogging(Logger.LEVEL_ERROR)
            configureDocumentManager("storage/path")
            configureOpenId4Vci {
                withClientAuthenticationType(
                    OpenId4VciManager.ClientAuthenticationType.AttestationBased("test-client-id")
                )
                withAuthFlowRedirectionURI("eudi-openid4ci://authorize")
            }
            configureOpenId4Vp {

                withClientIdSchemes(
                    listOf(
                        ClientIdScheme.Preregistered(
                            listOf(
                                PreregisteredVerifier(
                                    "VerifierClientId",
                                    "VerifierLegalName",
                                    "https://example.com"
                                )
                            )
                        ),
                        ClientIdScheme.X509SanDns
                    )
                )
                withSchemes(
                    listOf(
                        "eudi-openid4vp",
                        "mdoc-openid4vp"
                    )
                )
                withEncryptionAlgorithms(listOf(EncryptionAlgorithm.ECDH_ES))
                withEncryptionMethods(listOf(EncryptionMethod.A128CBC_HS256))
                withFormats(Format.MsoMdoc.ES256, Format.SdJwtVc.ES256)
            }
            configureDCAPI {
                withEnabled(true)
                withPrivilegedAllowlist("{}")
                withSupportedProtocols(DCAPIProtocol.ISO_MDOC, DCAPIProtocol.OPENID4VP_V1_SIGNED)
            }
        }
        assertEquals(2, config.readerTrustedCertificates?.size)
        assertEquals(readerCertificate1, config.readerTrustedCertificates?.get(0))
        assertEquals(readerCertificate2, config.readerTrustedCertificates?.get(1))
        assertEquals(
            "https://example.com",
            (config.openId4VpConfig?.clientIdSchemes?.get(0) as ClientIdScheme.Preregistered).preregisteredVerifiers[0].verifierApi
        )
        assertEquals(
            "VerifierClientId",
            (config.openId4VpConfig?.clientIdSchemes?.get(0) as ClientIdScheme.Preregistered).preregisteredVerifiers[0].clientId
        )
        assertEquals(
            "VerifierLegalName",
            (config.openId4VpConfig?.clientIdSchemes?.get(0) as ClientIdScheme.Preregistered).preregisteredVerifiers[0].legalName
        )
        assertEquals(ClientIdScheme.X509SanDns, config.openId4VpConfig?.clientIdSchemes?.get(1))
        assertEquals("eudi-openid4vp", config.openId4VpConfig?.schemes?.get(0))
        assertEquals("mdoc-openid4vp", config.openId4VpConfig?.schemes?.get(1))
        assertEquals(
            EncryptionAlgorithm.ECDH_ES,
            config.openId4VpConfig?.encryptionAlgorithms?.get(0)
        )
        assertEquals(
            EncryptionMethod.A128CBC_HS256,
            config.openId4VpConfig?.encryptionMethods?.get(0)
        )
        assertIs<OpenId4VciManager.ClientAuthenticationType.AttestationBased>(config.openId4VciConfig?.clientAuthenticationType)
        assertEquals("eudi-openid4ci://authorize", config.openId4VciConfig?.authFlowRedirectionURI)

        assertEquals(true, config.dcapiConfig?.enabled)
        assertEquals("{}", config.dcapiConfig?.privilegedAllowlist)
        assertEquals(
            setOf(DCAPIProtocol.ISO_MDOC, DCAPIProtocol.OPENID4VP_V1_SIGNED),
            config.dcapiConfig?.supportedProtocols
        )
    }

    @Test
    fun testDefaultValues() {
        val config = EudiWalletConfig()
        // assert default values here
        assertTrue(config.enableBlePeripheralMode)
        assertFalse(config.enableBleCentralMode)
        assertTrue(config.clearBleCache)
        assertNull(config.readerTrustedCertificates)
        assertNull(config.openId4VpConfig)
        assertNull(config.openId4VciConfig)
        assertNull(config.dcapiConfig)
    }

    @Test
    fun testConfigureLogging() {
        val config = EudiWalletConfig {
            configureLogging(Logger.OFF, 10)
        }

        assertEquals(Logger.OFF, config.logLevel)
        assertEquals(10, config.logSizeLimit)
    }

    @Test
    fun testConfigureReaderTrustStoreWithCustomImplementation() {
        val customTrustStore = mockk<ReaderTrustStore>()
        val config = EudiWalletConfig {
            configureReaderTrustStore(customTrustStore)
        }

        assertEquals(customTrustStore, config.readerTrustStore)
        assertNull(config.readerTrustedCertificates)
    }

    @Test
    fun testConfigureWrpRegistrationTrust() {
        val certificate = mockk<X509Certificate>()
        val statusListCertificate = mockk<X509Certificate>()

        val defaults = EudiWalletConfig {
            configureWrpRegistrationTrust(listOf(certificate))
        }
        assertEquals(listOf(certificate), defaults.wrpRegistrationTrustedCertificates)
        assertEquals(listOf(certificate), defaults.wrpRegistrationStatusListTrustedCertificates)
        assertEquals(RevocationPolicy.HardFail, defaults.wrpRegistrationRevocationPolicy)

        val config = EudiWalletConfig {
            configureWrpRegistrationTrust(listOf(certificate), listOf(statusListCertificate), RevocationPolicy.SoftFail)
        }
        assertEquals(listOf(statusListCertificate), config.wrpRegistrationStatusListTrustedCertificates)
        assertEquals(RevocationPolicy.SoftFail, config.wrpRegistrationRevocationPolicy)
    }

    @Test
    fun testConfigureWrpRegistrationTrustRejectsEmptyCertificates() {
        val certificate = mockk<X509Certificate>()

        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureWrpRegistrationTrust(emptyList(), listOf(certificate))
        }
        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureWrpRegistrationTrust(listOf(certificate), emptyList())
        }
    }

    @Test
    fun testConfigureIssuerRegistrationTrust() {
        val certificate = mockk<X509Certificate>()
        val statusListCertificate = mockk<X509Certificate>()

        val defaults = EudiWalletConfig {
            configureIssuerRegistrationTrust(listOf(certificate))
        }
        assertEquals(listOf(certificate), defaults.issuerRegistrationTrustedCertificates)
        assertEquals(listOf(certificate), defaults.issuerRegistrationStatusListTrustedCertificates)
        assertEquals(RevocationPolicy.HardFail, defaults.issuerRegistrationRevocationPolicy)

        val config = EudiWalletConfig {
            configureIssuerRegistrationTrust(listOf(certificate), listOf(statusListCertificate), RevocationPolicy.SoftFail)
        }
        assertEquals(listOf(statusListCertificate), config.issuerRegistrationStatusListTrustedCertificates)
        assertEquals(RevocationPolicy.SoftFail, config.issuerRegistrationRevocationPolicy)
    }

    @Test
    fun testConfigureIssuerRegistrationTrustRejectsEmptyCertificates() {
        val certificate = mockk<X509Certificate>()

        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureIssuerRegistrationTrust(emptyList(), listOf(certificate))
        }
        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureIssuerRegistrationTrust(listOf(certificate), emptyList())
        }
    }

    @Test
    fun testConfigureRegistrationTrustRejectsARevocationCheckTimeoutThatIsNotPositive() {
        val certificates = listOf(mockk<X509Certificate>())
        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureWrpRegistrationTrust(certificates, revocationCheckTimeout = Duration.ZERO)
        }
        assertFailsWith<IllegalArgumentException> {
            EudiWalletConfig().configureIssuerRegistrationTrust(certificates, revocationCheckTimeout = (-1).seconds)
        }
    }

    @Suppress("DEPRECATION")
    @Test
    fun testDeprecatedConfigureDocumentKeyCreationMapsToKeyProtectionPolicy() {
        val enabled = EudiWalletConfig()
            .configureDocumentKeyCreation(userAuthenticationRequired = true, useStrongBoxForKeys = true)
        assertEquals(KeyProtectionPolicy.Required, enabled.userAuthenticationPolicy)
        assertEquals(KeyProtectionPolicy.IfSupported, enabled.strongBoxPolicy)

        // a call with only the timeout keeps the defaults
        val timeoutOnly = EudiWalletConfig()
            .configureDocumentKeyCreation(userAuthenticationTimeout = 30.seconds)
        assertEquals(KeyProtectionPolicy.Required, timeoutOnly.userAuthenticationPolicy)
        assertEquals(KeyProtectionPolicy.IfSupported, timeoutOnly.strongBoxPolicy)

        val disabled = EudiWalletConfig()
            .configureDocumentKeyCreation(userAuthenticationRequired = false, useStrongBoxForKeys = false)
        assertEquals(KeyProtectionPolicy.Disabled, disabled.userAuthenticationPolicy)
        assertEquals(KeyProtectionPolicy.Disabled, disabled.strongBoxPolicy)
    }
}