/*
 * Copyright (c) 2026 European Commission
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

package eu.europa.ec.eudi.wallet.dcapi.registration

import android.content.Context
import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRegisteredData
import eu.europa.ec.eudi.wallet.dcapi.internal.getAppName
import eu.europa.ec.eudi.wallet.dcapi.internal.getLocale
import eu.europa.ec.eudi.wallet.dcapi.internal.getMatcher
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.format.DocumentData
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.document.format.MsoMdocData
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcData
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import eu.europa.ec.eudi.wallet.document.metadata.IssuerMetadata
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.io.bytestring.ByteString
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.multipaz.asn1.ASN1Integer
import org.multipaz.cbor.toDataItem
import org.multipaz.cose.Cose
import org.multipaz.cose.toCoseLabel
import org.multipaz.credential.SecureAreaBoundCredential
import org.multipaz.crypto.Algorithm
import org.multipaz.crypto.AsymmetricKey
import org.multipaz.crypto.Crypto
import org.multipaz.crypto.EcCurve
import org.multipaz.crypto.X500Name
import org.multipaz.crypto.X509Cert
import org.multipaz.crypto.X509CertChain
import org.multipaz.mdoc.credential.KeyBoundMdocCredential
import org.multipaz.sdjwt.SdJwt
import org.multipaz.sdjwt.credential.KeyBoundSdJwtVcCredential
import org.multipaz.securearea.CreateKeySettings
import org.multipaz.securearea.software.SoftwareSecureArea
import org.multipaz.storage.ephemeral.EphemeralStorage
import java.util.Locale
import kotlin.test.assertEquals
import kotlin.time.Clock
import kotlin.time.Duration.Companion.days
import kotlin.time.Instant

/** Tests for the credential database that [DCAPICredentialRegistry] writes for the matcher. */
class DCAPICredentialRegistryTest {

    private val context = mockk<Context>(relaxed = true)
    private val secureArea = runBlocking { SoftwareSecureArea.create(EphemeralStorage()) }

    @Before
    fun setUp() {
        mockkStatic(Context::getAppName, Context::getLocale, Context::getMatcher)
        every { context.getAppName() } returns "Wallet"
        every { context.getLocale() } returns Locale.ENGLISH
        every { context.getMatcher(any()) } returns byteArrayOf(0x00)
    }

    @After
    fun tearDown() = unmockkAll()

    @Test
    fun `an SD-JWT VC document has the issuer and key binding algorithms of each credential`(): Unit =
        runBlocking {
            val document = sdJwtVcDocument(
                sdJwtVcCredential(issuerCurve = EcCurve.P384, keyAlgorithm = Algorithm.ESP256),
                sdJwtVcCredential(issuerCurve = EcCurve.P256, keyAlgorithm = Algorithm.ESP384),
            )

            val profiles = register(document)["sdjwt"]["credentialProfiles"]

            assertEquals(
                listOf(
                    listOf("ES384") to listOf("ES256"),
                    listOf("ES256") to listOf("ES384"),
                ),
                profiles.values.map { it["issuerAlgs"].strings() to it["kbAlgs"].strings() },
            )
        }

    /**
     * -7 is ES256 and -9 is ESP256, the fully-specified algorithm for a P-256 key, -35 and -51 are
     * the same for P-384. OpenID4VP Appendix B.2.2 matches both.
     */
    @Test
    fun `an mdoc document has the issuer and device algorithms of each credential`(): Unit = runBlocking {
        val document = mdocDocument(
            mdocCredential(issuerCurve = EcCurve.P384, keyAlgorithm = Algorithm.ESP256),
            mdocCredential(issuerCurve = EcCurve.P256, keyAlgorithm = Algorithm.ESP384),
        )

        val profiles = register(document)["mdoc"]["credentialProfiles"]

        assertEquals(
            listOf(
                setOf(-35, -51) to setOf(-7, -9),
                setOf(-7, -9) to setOf(-35, -51),
            ),
            profiles.values.map { it["issuerAlgs"].ints() to it["deviceAlgs"].ints() },
        )
    }

    @Test
    fun `a document without credentials has an empty credentialProfiles`(): Unit = runBlocking {
        assertEquals(0, register(mdocDocument())["mdoc"]["credentialProfiles"].size())
        assertEquals(0, register(sdJwtVcDocument())["sdjwt"]["credentialProfiles"].size())
    }

    /** The credential of the P-384 issuer has expired; the one of the P-256 issuer is not valid yet. */
    @Test
    fun `credentialProfiles leaves out expired credentials and keeps those not valid yet`(): Unit = runBlocking {
        val now = Clock.System.now()
        val expired = now - 2.days to now - 1.days
        val notValidYet = now + 1.days to now + 2.days
        val mdoc = mdocDocument(
            mdocCredential(issuerCurve = EcCurve.P384, keyAlgorithm = Algorithm.ESP256, validity = expired),
            mdocCredential(issuerCurve = EcCurve.P256, keyAlgorithm = Algorithm.ESP256, validity = notValidYet),
        )
        val sdJwtVc = sdJwtVcDocument(
            sdJwtVcCredential(issuerCurve = EcCurve.P384, keyAlgorithm = Algorithm.ESP256, validity = expired),
            sdJwtVcCredential(issuerCurve = EcCurve.P256, keyAlgorithm = Algorithm.ESP256, validity = notValidYet),
        )

        assertEquals(
            listOf(setOf(-7, -9)),
            register(mdoc)["mdoc"]["credentialProfiles"].values.map { it["issuerAlgs"].ints() },
        )
        assertEquals(
            listOf(listOf("ES256")),
            register(sdJwtVc)["sdjwt"]["credentialProfiles"].values.map { it["issuerAlgs"].strings() },
        )
    }

    @Test
    fun `the elements of an array are registered by index and for a null in the claim path`(): Unit = runBlocking {
        val entry = register(
            sdJwtVcDocument(
                """
                {
                  "nationalities": ["GR", "SE"],
                  "addresses": [{"city": "Athens"}, {"city": "Berlin", "country": "DE"}],
                  "degrees": []
                }
                """
            )
        )["sdjwt"]

        assertEquals(
            mapOf(
                "nationalities" to listOf("nationalities", "[GR, SE]", "[GR, SE]"),
                "nationalities.0" to listOf("nationalities", "GR", "GR"),
                "nationalities.1" to listOf("nationalities", "SE", "SE"),
                "nationalities.null" to listOf("nationalities", "[GR, SE]", ""),
                "addresses" to listOf("addresses", ADDRESSES, ADDRESSES),
                "addresses.0" to listOf("addresses", "{city=Athens}", "{city=Athens}"),
                "addresses.0.city" to listOf("city", "Athens", "Athens"),
                "addresses.1" to listOf("addresses", "{city=Berlin, country=DE}", "{city=Berlin, country=DE}"),
                "addresses.1.city" to listOf("city", "Berlin", "Berlin"),
                "addresses.1.country" to listOf("country", "DE", "DE"),
                "addresses.null" to listOf("addresses", ADDRESSES, ""),
                "addresses.null.city" to listOf("city", "[Athens, Berlin]", ""),
                "addresses.null.country" to listOf("country", "[DE]", ""),
                "degrees" to listOf("degrees", "[]", "[]"),
            ),
            entry["claims"].entries.associate { (key, value) -> key.AsString() to value.strings() },
        )
        assertEquals(
            setOf("nationalities.null", "addresses.null", "addresses.null.city", "addresses.null.country"),
            entry["wildcardPaths"].strings().toSet(),
        )
    }

    /** OpenID4VP Section 7.1.1: a string after a `null` is an error when an element is not an object. */
    @Test
    fun `an array with an element that is not an object has no keys after the null`(): Unit = runBlocking {
        val entry = register(sdJwtVcDocument("""{"addresses": [{"city": "Athens"}, "Berlin"]}"""))["sdjwt"]

        assertEquals(listOf("addresses.null"), entry["wildcardPaths"].strings())
    }

    @Test
    fun `an object key named null is not a wildcard path`(): Unit = runBlocking {
        val entry = register(sdJwtVcDocument("""{"address": {"null": "Athens"}}"""))["sdjwt"]

        assertEquals(listOf("null", "Athens", "Athens"), entry["claims"]["address.null"].strings())
        assertEquals(emptyList(), entry["wildcardPaths"].strings())
    }

    @Test
    fun `with TYPES_ONLY an SD-JWT VC document has no claims and the names the issuer declares`(): Unit =
        runBlocking {
            val document = sdJwtVcDocument("""{"family_name": "Doe", "nationalities": ["GR"]}""")
            every { document.issuerMetadata } returns issuerMetadata(
                listOf("family_name") to "Family name",
                listOf("nationalities") to "Nationalities",
                // ["nationalities", null] of the issuer is stored without the null.
                listOf("nationalities") to "Nationality",
                listOf("addresses", "city") to "City",
                listOf("portrait") to "Portrait",
                listOf("sex") to null,
            )

            val entry = register(document, DCAPIRegisteredData.TYPES_ONLY)["sdjwt"]

            assertEquals(
                setOf("documentId", "vct", "credentialProfiles", "omitClaims", "claimDisplayNames"),
                entry.keys.map { it.AsString() }.toSet(),
            )
            assertEquals(true, entry["omitClaims"].AsBoolean())
            assertEquals(
                mapOf(
                    "family_name" to "Family name",
                    "nationalities" to "Nationalities",
                    "addresses.city" to "City",
                    "portrait" to "Portrait",
                ),
                entry["claimDisplayNames"].entries.associate { (key, value) -> key.AsString() to value.AsString() },
            )
        }

    @Test
    fun `with TYPES_ONLY an mdoc document has no claims and the names the issuer declares`(): Unit = runBlocking {
        val document = mdocDocument()
        every { document.issuerMetadata } returns issuerMetadata(listOf(DOC_TYPE, "family_name") to "Family name")

        val entry = register(document, DCAPIRegisteredData.TYPES_ONLY)["mdoc"]

        assertEquals(
            setOf("documentId", "docType", "credentialProfiles", "omitClaims", "claimDisplayNames"),
            entry.keys.map { it.AsString() }.toSet(),
        )
        assertEquals(true, entry["omitClaims"].AsBoolean())
        assertEquals("Family name", entry["claimDisplayNames"]["$DOC_TYPE.family_name"].AsString())
    }

    private suspend fun register(
        document: IssuedDocument,
        registeredData: DCAPIRegisteredData = DCAPIRegisteredData.TYPES_AND_ATTRIBUTES,
    ): CBORObject {
        val registry = DCAPICredentialRegistry(
            context = context,
            documents = listOf(document),
            id = "registry",
            protocols = DCAPIProtocol.entries,
            registeredData = registeredData,
            ioDispatcher = Dispatchers.Unconfined,
        ).single()
        return CBORObject.DecodeFromBytes(registry.credentials)["credentials"].values.single()
    }

    private fun sdJwtVcDocument(vararg credentials: SecureAreaBoundCredential): IssuedDocument =
        document(SdJwtVcFormat(VCT), mockk<SdJwtVcData> { every { claims } returns emptyList() }, credentials)

    private suspend fun sdJwtVcDocument(claims: String): IssuedDocument {
        val sdJwt = SdJwt.create(
            issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256),
            kbKey = null,
            claims = claims,
            nonSdClaims = """{"iss":"https://issuer.example","vct":"$VCT"}""",
        )
        val format = SdJwtVcFormat(VCT)
        return document(format, SdJwtVcData(format, issuerMetadata = null, sdJwt.compactSerialization), emptyArray())
    }

    private fun mdocDocument(vararg credentials: SecureAreaBoundCredential): IssuedDocument =
        document(MsoMdocFormat(DOC_TYPE), mockk<MsoMdocData> { every { claims } returns emptyList() }, credentials)

    private fun document(
        documentFormat: DocumentFormat,
        documentData: DocumentData,
        credentials: Array<out SecureAreaBoundCredential>,
    ): IssuedDocument = mockk {
        every { id } returns "document"
        every { name } returns "Document"
        every { format } returns documentFormat
        every { issuerMetadata } returns null
        every { data } returns documentData
        coEvery { getCredentials() } returns credentials.toList()
    }

    /** Issuer metadata with the name of each claim path in English and in Greek. */
    private fun issuerMetadata(vararg claims: Pair<List<String>, String?>) = IssuerMetadata(
        documentConfigurationIdentifier = "pid",
        display = emptyList(),
        claims = claims.map { (path, name) ->
            IssuerMetadata.Claim(
                path = path,
                display = listOf(
                    IssuerMetadata.Claim.Display(name = "Όνομα", locale = Locale.forLanguageTag("el")),
                    IssuerMetadata.Claim.Display(name = name, locale = Locale.ENGLISH),
                ),
            )
        },
        credentialIssuerIdentifier = "https://issuer.example",
        issuerDisplay = null,
    )

    private suspend fun sdJwtVcCredential(
        issuerCurve: EcCurve,
        keyAlgorithm: Algorithm,
        validity: Pair<Instant, Instant> = VALID_NOW,
    ): KeyBoundSdJwtVcCredential {
        val key = secureArea.createKey(alias = null, createKeySettings = CreateKeySettings(keyAlgorithm))
        val sdJwt = SdJwt.create(
            issuerKey = issuerKey(issuerCurve),
            kbKey = key.publicKey,
            claims = """{"family_name":"Doe"}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"$VCT"}""",
        )
        return mockk {
            every { secureArea } returns this@DCAPICredentialRegistryTest.secureArea
            every { alias } returns key.alias
            every { issuerProvidedData } returns ByteString(sdJwt.compactSerialization.encodeToByteArray())
            every { validFrom } returns validity.first
            every { validUntil } returns validity.second
        }
    }

    private suspend fun mdocCredential(
        issuerCurve: EcCurve,
        keyAlgorithm: Algorithm,
        validity: Pair<Instant, Instant> = VALID_NOW,
    ): KeyBoundMdocCredential {
        val key = secureArea.createKey(alias = null, createKeySettings = CreateKeySettings(keyAlgorithm))
        val issuerKey = issuerKey(issuerCurve)
        val signed = Cose.coseSign1Sign(
            signingKey = issuerKey,
            message = byteArrayOf(0x00),
            includeMessageInPayload = true,
            protectedHeaders = mapOf(
                Cose.COSE_LABEL_ALG.toCoseLabel to
                    issuerCurve.defaultSigningAlgorithm.coseAlgorithmIdentifier!!.toDataItem()
            ),
        )
        return mockk {
            every { secureArea } returns this@DCAPICredentialRegistryTest.secureArea
            every { alias } returns key.alias
            every { issuerAuth } returns signed
            every { issuerCertChain } returns issuerKey.certChain
            every { validFrom } returns validity.first
            every { validUntil } returns validity.second
        }
    }

    private suspend fun issuerKey(curve: EcCurve): AsymmetricKey.X509CertifiedExplicit {
        val privateKey = Crypto.createEcPrivateKey(curve)
        val now = Instant.fromEpochSeconds(Clock.System.now().epochSeconds)
        val certificate = X509Cert.Builder(
            publicKey = privateKey.publicKey,
            signingKey = AsymmetricKey.anonymous(privateKey),
            serialNumber = ASN1Integer.fromRandom(128),
            subject = X500Name.fromName("C=GR,CN=Issuer"),
            issuer = X500Name.fromName("C=GR,CN=Issuer"),
            validFrom = now - 1.days,
            validUntil = now + 1.days,
        ).build()
        return AsymmetricKey.X509CertifiedExplicit(X509CertChain(listOf(certificate)), privateKey)
    }

    private fun CBORObject.strings(): List<String> = values.map { it.AsString() }

    private fun CBORObject.ints(): Set<Int> = values.map { it.AsInt32() }.toSet()

    private companion object {
        const val VCT = "urn:eudi:pid:1"
        const val DOC_TYPE = "eu.europa.ec.eudi.pid.1"
        const val ADDRESSES = "[{city=Athens}, {city=Berlin, country=DE}]"
        val VALID_NOW = Instant.DISTANT_PAST to Instant.DISTANT_FUTURE
    }
}
