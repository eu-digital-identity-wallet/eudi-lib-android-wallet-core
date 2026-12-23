/*
 * Copyright (c) 2024-2025 European Commission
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

package eu.europa.ec.eudi.wallet.document

import android.util.Log
import com.nimbusds.jose.JOSEObjectType
import com.nimbusds.jose.JWSAlgorithm
import com.nimbusds.jose.JWSHeader
import com.nimbusds.jose.crypto.ECDSASigner
import com.nimbusds.jose.jwk.JWK
import com.nimbusds.jose.util.Base64
import com.nimbusds.jwt.JWTClaimsSet
import com.nimbusds.jwt.SignedJWT
import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.wallet.document.credential.IssuerProvidedCredential
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import eu.europa.ec.eudi.wallet.document.internal.POLICY_TYPE_ROTATING_BATCH
import eu.europa.ec.eudi.wallet.document.sample.generateData
import eu.europa.ec.eudi.wallet.document.sample.generateMso
import eu.europa.ec.eudi.wallet.document.sample.issuerCertificate
import eu.europa.ec.eudi.wallet.document.sample.issuerPrivateKey
import eu.europa.ec.eudi.wallet.document.sample.signMso
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import kotlinx.coroutines.runBlocking
import kotlinx.io.bytestring.ByteString
import org.multipaz.cbor.Cbor
import org.multipaz.cbor.buildCborMap
import org.multipaz.crypto.Algorithm
import org.multipaz.crypto.Crypto
import org.multipaz.crypto.EcCurve
import org.multipaz.crypto.EcPublicKey
import org.multipaz.crypto.EcSignature
import org.multipaz.crypto.SignatureVerificationException
import org.multipaz.document.AbstractDocumentMetadata
import org.multipaz.mdoc.credential.KeyBoundMdocCredential
import org.multipaz.securearea.BatchCreateKeyResult
import org.multipaz.securearea.CreateKeySettings
import org.multipaz.securearea.SecureArea
import org.multipaz.securearea.SecureAreaRepository
import org.multipaz.securearea.software.SoftwareCreateKeySettings
import org.multipaz.securearea.software.SoftwareSecureArea
import org.multipaz.storage.Storage
import org.multipaz.storage.ephemeral.EphemeralStorage
import java.security.KeyPairGenerator
import java.security.PrivateKey
import java.security.interfaces.ECPrivateKey
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DocumentManagerImplTest {

    lateinit var documentManager: DocumentManagerImpl
    lateinit var storage: Storage
    lateinit var secureArea: SecureArea
    lateinit var secureAreaRepository: SecureAreaRepository

    @BeforeTest
    fun setUp() {
        storage = EphemeralStorage()
        secureArea = runBlocking { SoftwareSecureArea.create(storage) }
        secureAreaRepository = runBlocking {
            SecureAreaRepository.Builder().apply {
                add(SoftwareSecureArea.create(storage))
            }.build()
        }
        documentManager = DocumentManagerImpl(
            identifier = "document_manager",
            storage = EphemeralStorage(),
            secureAreaRepository = secureAreaRepository,
        )
    }

    @AfterTest
    fun tearDown() {
        documentManager.getDocuments().forEach { documentManager.deleteDocumentById(it.id) }
    }

    @OptIn(ExperimentalStdlibApi::class)
    @Test
    fun nameSpacedData() {
        val issuerData = getResourceAsText("eu_pid.hex").hexToByteArray(HexFormat.Default)

        Cbor.decode(issuerData)
    }

    @Test
    fun `should return failure result when document is not found when storing issued document`() {
        val mockDocument = mockk<UnsignedDocument>(relaxed = true) { // Added relaxed = true
            every { id } returns "non_existent_document_id_123"
        }
        // issuerProvidedData needs to be List<IssuerProvidedCredential>
        val dummyIssuerProvidedData = listOf(
            IssuerProvidedCredential("dummyAlias", byteArrayOf(0x01, 0x02))
        )
        val storeDocumentResult = documentManager.storeIssuedDocument(
            unsignedDocument = mockDocument,
            issuerProvidedData = dummyIssuerProvidedData
        )
        assertTrue(storeDocumentResult.isFailure)
        // The original test expected IllegalArgumentException. This might vary based on implementation.
        // If the document is not found in an internal map/list by its ID,
        // NoSuchElementException or a custom domain exception might also be plausible.
        // Sticking to IllegalArgumentException as per the original commented test's intent.
        assertIs<IllegalArgumentException>(storeDocumentResult.exceptionOrNull())
    }

    @Test
    fun `should return failure result when public keys of document and mso don't match`() {
        val unsignedDocument = createPidDocument()
        val otherDeviceKey = runBlocking { Crypto.createEcPrivateKey(EcCurve.P256).publicKey }
        val issuerProvidedCredentials = issuerProvidedCredentials(
            unsignedDocument = unsignedDocument,
            msoDocType = PID_DOC_TYPE,
            msoNameSpaces = pidNameSpaces("Doe"),
            issuedNameSpaces = pidNameSpaces("Doe"),
            msoDeviceKey = otherDeviceKey,
        )

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        assertTrue(storeDocumentResult.isFailure)
        assertContains(storeDocumentResult.exceptionOrNull()?.message.orEmpty(), "Public key in MSO")
    }

    @Test
    fun `should return failure result when the mso signature does not verify with the x5chain certificate`() {
        val unsignedDocument = createPidDocument()
        val issuerProvidedCredentials = issuerProvidedCredentials(
            unsignedDocument = unsignedDocument,
            msoDocType = PID_DOC_TYPE,
            msoNameSpaces = pidNameSpaces("Doe"),
            issuedNameSpaces = pidNameSpaces("Doe"),
            msoSigningKey = otherIssuerKey(),
        )

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        assertTrue(storeDocumentResult.isFailure)
        assertIs<SignatureVerificationException>(storeDocumentResult.exceptionOrNull())
    }

    @Test
    fun `should store an sd-jwt vc whose signature verifies with the x5c certificate`() {
        val unsignedDocument = createSdJwtVcDocument()

        val storeDocumentResult = documentManager.storeIssuedDocument(
            unsignedDocument,
            sdJwtVcCredentials(unsignedDocument, signingKey = issuerPrivateKey),
        )

        assertTrue(storeDocumentResult.isSuccess, "${storeDocumentResult.exceptionOrNull()}")
    }

    @Test
    fun `should return failure result when the sd-jwt vc signature does not verify with the x5c certificate`() {
        val unsignedDocument = createSdJwtVcDocument()

        val storeDocumentResult = documentManager.storeIssuedDocument(
            unsignedDocument,
            sdJwtVcCredentials(unsignedDocument, signingKey = otherIssuerKey()),
        )

        assertTrue(storeDocumentResult.isFailure)
        assertIs<SignatureVerificationException>(storeDocumentResult.exceptionOrNull())
    }

    @Test
    fun `should return failure result when a data element does not match its digest in the mso`() {
        val unsignedDocument = createPidDocument()
        val issuerProvidedCredentials = issuerProvidedCredentials(
            unsignedDocument = unsignedDocument,
            msoDocType = PID_DOC_TYPE,
            msoNameSpaces = pidNameSpaces("Doe"),
            issuedNameSpaces = pidNameSpaces("Roe"),
        )

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        assertTrue(storeDocumentResult.isFailure)
        assertContains(storeDocumentResult.exceptionOrNull()?.message.orEmpty(), "Digest mismatch")
    }

    @Test
    fun `should return failure result when the docType in the mso does not match the document`() {
        val unsignedDocument = createPidDocument()
        val issuerProvidedCredentials = issuerProvidedCredentials(
            unsignedDocument = unsignedDocument,
            msoDocType = "org.iso.18013.5.1.mDL",
            msoNameSpaces = pidNameSpaces("Doe"),
            issuedNameSpaces = pidNameSpaces("Doe"),
        )

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        assertTrue(storeDocumentResult.isFailure)
        assertContains(storeDocumentResult.exceptionOrNull()?.message.orEmpty(), "DocType in MSO")
    }

    @Test
    @OptIn(ExperimentalStdlibApi::class)
    fun `should use an mdoc stored with multipaz 0_101 next to a new one`() = runBlocking {
        val oldStore = getResourceAsText("mdoc_store_multipaz_0_101.hex").hexToByteArray()
        val upgraded = EphemeralStorage.deserialize(ByteString(oldStore))
        val oldId = managerWithKeysIn(upgraded).getDocuments().single().id
        val newId = managerWithKeysIn(upgraded).let { manager ->
            val unsignedDocument = createPidDocument(manager)
            manager.storeIssuedDocument(
                unsignedDocument,
                issuerProvidedCredentials(
                    unsignedDocument = unsignedDocument,
                    msoDocType = PID_DOC_TYPE,
                    msoNameSpaces = pidNameSpaces("Roe"),
                    issuedNameSpaces = pidNameSpaces("Roe"),
                ),
            ).getOrThrow().id
        }

        val reopened = managerWithKeysIn(EphemeralStorage.deserialize(upgraded.serialize()))

        assertEquals(setOf(oldId, newId), reopened.getDocuments().map { it.id }.toSet())
        for (id in listOf(oldId, newId)) {
            val document = assertIs<IssuedDocument>(reopened.getDocumentById(id))
            val credential = assertIs<KeyBoundMdocCredential>(document.getCredentials().single())
            val message = byteArrayOf(1, 2, 3)
            val signature = credential.secureArea.sign(credential.alias, message)
            Crypto.checkSignature(
                publicKey = assertIs<EcPublicKey>(credential.secureArea.getKeyInfo(credential.alias).publicKey),
                message = message,
                algorithm = Algorithm.ES256,
                signature = assertIs<EcSignature>(signature),
            )
        }
    }

    /** The store of an earlier release has one mdoc, whose policy is a RotatingBatch without a trigger. */
    @Test
    @OptIn(ExperimentalStdlibApi::class)
    fun `should list a document whose policy was stored with a renamed class`() = runBlocking {
        val oldStore = getResourceAsText("mdoc_store_multipaz_0_101.hex").hexToByteArray()
        val storage = withRenamedPolicy(
            store = EphemeralStorage.deserialize(ByteString(oldStore)),
            policyName = CreateDocumentSettings.CredentialPolicy.RotatingBatch::class.java.name,
        )

        val oldDocument = assertIs<IssuedDocument>(managerWithKeysIn(storage).getDocuments().single())
        val newDocument = createPidDocument(managerWithKeysIn(storage))

        // Not used yet: it can be a OnceOnly or a RotatingBatch
        assertEquals(CreateDocumentSettings.CredentialPolicy.OnceOnly(1), oldDocument.credentialPolicy)
        assertEquals(1, oldDocument.credentialsCount())
        assertEquals(
            setOf(oldDocument.id, newDocument.id),
            managerWithKeysIn(storage).getDocuments().map { it.id }.toSet(),
        )
    }

    @Test
    fun `should read a used document with a renamed policy as RotatingBatch`() = runBlocking {
        val store = storeWithUsedDocument(CreateDocumentSettings.CredentialPolicy.RotatingBatch(2))
        val storage = withRenamedPolicy(store, policyName = POLICY_TYPE_ROTATING_BATCH)

        val document = assertIs<IssuedDocument>(managerWithKeysIn(storage).getDocuments().single())

        assertEquals(CreateDocumentSettings.CredentialPolicy.RotatingBatch(2), document.credentialPolicy)
        assertEquals(2, document.credentialsCount())
    }

    @Test
    fun `should not change a stored OnceOnly policy when a credential has been used`() = runBlocking {
        val storage = storeWithUsedDocument(CreateDocumentSettings.CredentialPolicy.OnceOnly(2))

        val document = assertIs<IssuedDocument>(managerWithKeysIn(storage).getDocuments().single())

        assertEquals(CreateDocumentSettings.CredentialPolicy.OnceOnly(2), document.credentialPolicy)
        assertEquals(1, document.credentialsCount())
    }

    @Test
    fun `should list a document with a renamed policy when its credentials cannot be loaded`() = runBlocking {
        val store = storeWithUsedDocument(CreateDocumentSettings.CredentialPolicy.RotatingBatch(2))
        val managerWithoutSecureArea = DocumentManagerImpl(
            identifier = "document_manager",
            storage = withRenamedPolicy(store, policyName = POLICY_TYPE_ROTATING_BATCH),
            secureAreaRepository = SecureAreaRepository.Builder().build(),
        )

        // The failure is logged through android.util.Log, which is not available in unit tests
        mockkStatic(Log::class) {
            every { Log.w(any(), any(), any()) } returns 0
            assertEquals(1, managerWithoutSecureArea.getDocuments().size)
        }
    }

    /** A store with one mdoc that has the [policy] and one used credential. */
    private suspend fun storeWithUsedDocument(policy: CreateDocumentSettings.CredentialPolicy): EphemeralStorage {
        val storage = EphemeralStorage()
        val manager = managerWithKeysIn(storage)
        val unsignedDocument = manager.createDocument(
            format = MsoMdocFormat(docType = PID_DOC_TYPE),
            createSettings = CreateDocumentSettings(
                secureAreaIdentifier = secureArea.identifier,
                createKeySettings = SoftwareCreateKeySettings.Builder().build(),
                credentialPolicy = policy,
            ),
        ).getOrThrow()
        val issuerProvidedCredentials = issuerProvidedCredentials(
            unsignedDocument = unsignedDocument,
            msoDocType = PID_DOC_TYPE,
            msoNameSpaces = pidNameSpaces("Roe"),
            issuedNameSpaces = pidNameSpaces("Roe"),
        )
        val document = manager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials).getOrThrow()
        document.getCredentials().first().increaseUsageCount()
        return storage
    }

    /** The [store] with another name in place of [policyName], as after an update of a minified application. */
    @OptIn(ExperimentalStdlibApi::class)
    private suspend fun withRenamedPolicy(store: EphemeralStorage, policyName: String): EphemeralStorage {
        val renamed = "x".repeat(policyName.length) // same length, so that the CBOR stays valid
        val renamedStore = store.serialize().toByteArray().toHexString()
            .replace(policyName.toByteArray().toHexString(), renamed.toByteArray().toHexString())
        return EphemeralStorage.deserialize(ByteString(renamedStore.hexToByteArray()))
    }

    /**
     * Builds issuer-provided credentials whose MSO is signed over [msoNameSpaces] and [msoDocType],
     * while the credential carries [issuedNameSpaces]. The MSO binds [msoDeviceKey], or the key of
     * the credential when null, and is signed with [msoSigningKey].
     */
    private fun issuerProvidedCredentials(
        unsignedDocument: UnsignedDocument,
        msoDocType: String,
        msoNameSpaces: CBORObject,
        issuedNameSpaces: CBORObject,
        msoDeviceKey: EcPublicKey? = null,
        msoSigningKey: PrivateKey = issuerPrivateKey,
    ): List<IssuerProvidedCredential> {
        // The MSO generator logs through android.util.Log, which is not available in unit tests
        mockkStatic(Log::class)
        every { Log.w(any(), any<String>()) } returns 0
        try {
            return runBlocking {
                unsignedDocument.getPoPSigners().map { signer ->
                    val keyInfo = signer.getKeyInfo()
                    val deviceKey = msoDeviceKey ?: keyInfo.publicKey
                    val mso = generateMso("sha-256", msoDocType, deviceKey, msoNameSpaces)
                    IssuerProvidedCredential(
                        publicKeyAlias = keyInfo.alias,
                        data = generateData(issuedNameSpaces, signMso(mso, msoSigningKey)),
                    )
                }
            }
        } finally {
            unmockkStatic(Log::class)
        }
    }

    @Test
    fun `should return failure result when the vct of the sd-jwt vc does not match the document`() {
        val unsignedDocument = createSdJwtVcDocument()

        val storeDocumentResult = documentManager.storeIssuedDocument(
            unsignedDocument,
            sdJwtVcCredentials(unsignedDocument, signingKey = issuerPrivateKey, vct = "urn:eudi:pid:2"),
        )

        assertTrue(storeDocumentResult.isFailure)
        assertContains(storeDocumentResult.exceptionOrNull()?.message.orEmpty(), "vct in SD-JWT VC")
    }

    @Test
    fun `should return failure result when the sd-jwt vc has no vct`() {
        val unsignedDocument = createSdJwtVcDocument()

        val storeDocumentResult = documentManager.storeIssuedDocument(
            unsignedDocument,
            sdJwtVcCredentials(unsignedDocument, signingKey = issuerPrivateKey, vct = null),
        )

        assertTrue(storeDocumentResult.isFailure)
        assertContains(storeDocumentResult.exceptionOrNull()?.message.orEmpty(), "vct in SD-JWT VC")
    }

    /**
     * Builds issuer-provided SD-JWT VCs of type [vct], or without `vct` when null, bound to the
     * keys of [unsignedDocument], signed with [signingKey] and carrying the sample issuer
     * certificate in their x5c header.
     */
    private fun sdJwtVcCredentials(
        unsignedDocument: UnsignedDocument,
        signingKey: PrivateKey,
        vct: String? = SD_JWT_VCT,
    ): List<IssuerProvidedCredential> = runBlocking {
        unsignedDocument.getPoPSigners().map { signer ->
            val keyInfo = signer.getKeyInfo()
            val header = JWSHeader.Builder(JWSAlgorithm.ES256)
                .type(JOSEObjectType("dc+sd-jwt"))
                .x509CertChain(listOf(Base64.encode(issuerCertificate.encoded)))
                .build()
            val claims = JWTClaimsSet.Builder()
                .issuer("https://issuer.example")
                .apply { if (vct != null) claim("vct", vct) }
                .claim("cnf", mapOf("jwk" to JWK.parse(keyInfo.publicKey.toJwk().toString()).toJSONObject()))
                .build()
            val jwt = SignedJWT(header, claims).apply { sign(ECDSASigner(signingKey as ECPrivateKey)) }
            IssuerProvidedCredential(
                publicKeyAlias = keyInfo.alias,
                data = "${jwt.serialize()}~".encodeToByteArray(),
            )
        }
    }

    /** Returns a key of the curve of the sample issuer key, which its certificate does not certify. */
    private fun otherIssuerKey(): PrivateKey =
        KeyPairGenerator.getInstance("EC")
            .apply { initialize((issuerPrivateKey as ECPrivateKey).params) }
            .generateKeyPair()
            .private

    private fun createSdJwtVcDocument(): UnsignedDocument =
        documentManager.createDocument(
            format = SdJwtVcFormat(vct = SD_JWT_VCT),
            createSettings = CreateDocumentSettings(
                secureAreaIdentifier = secureArea.identifier,
                createKeySettings = SoftwareCreateKeySettings.Builder().build(),
            ),
        ).getOrThrow()

    private fun createPidDocument(manager: DocumentManagerImpl = documentManager): UnsignedDocument =
        manager.createDocument(
            format = MsoMdocFormat(docType = PID_DOC_TYPE),
            createSettings = CreateDocumentSettings(
                secureAreaIdentifier = secureArea.identifier,
                createKeySettings = SoftwareCreateKeySettings.Builder().build(),
            ),
        ).getOrThrow()

    private fun pidNameSpaces(familyName: String): CBORObject {
        val issuerSignedItem = CBORObject.NewOrderedMap()
            .Add("digestID", 0)
            .Add("random", ByteArray(16) { 1 })
            .Add("elementIdentifier", "family_name")
            .Add("elementValue", familyName)
        return CBORObject.NewMap().Add(
            PID_DOC_TYPE,
            CBORObject.NewArray().Add(CBORObject.FromObjectAndTag(issuerSignedItem.EncodeToBytes(), 24)),
        )
    }

    @Test
    fun `should return failure result when a data element is nested too deeply`() {
        // The MSO generator logs through android.util.Log.
        mockkStatic(Log::class)
        every { Log.w(any(), any<String>()) } returns 0
        val docType = "eu.europa.ec.eudi.pid.1"
        val unsignedDocument = documentManager.createDocument(
            format = MsoMdocFormat(docType = docType),
            createSettings = CreateDocumentSettings(
                secureAreaIdentifier = secureArea.identifier,
                createKeySettings = SoftwareCreateKeySettings.Builder().build(),
            )
        ).getOrThrow()

        // An element value of 20000 nested arrays, embedded with tag 24 after every 10 arrays.
        var elementValue = CBORObject.FromObject(0)
        repeat(2000) {
            repeat(10) { elementValue = CBORObject.NewArray().Add(elementValue) }
            elementValue = CBORObject.FromObjectAndTag(elementValue.EncodeToBytes(), 24)
        }
        val issuerSignedItem = CBORObject.NewMap()
            .Add("digestID", 0)
            .Add("random", ByteArray(16))
            .Add("elementIdentifier", "family_name")
            .Add("elementValue", elementValue)
        val nameSpaces = CBORObject.NewMap().Add(
            docType,
            CBORObject.NewArray().Add(CBORObject.FromObjectAndTag(issuerSignedItem.EncodeToBytes(), 24))
        )
        val issuerProvidedCredentials = runBlocking {
            unsignedDocument.getPoPSigners().map {
                val keyInfo = it.getKeyInfo()
                val mso = generateMso("sha-256", docType, keyInfo.publicKey, nameSpaces)
                IssuerProvidedCredential(keyInfo.alias, generateData(nameSpaces, signMso(mso)))
            }
        }

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        val error = assertIs<IllegalArgumentException>(storeDocumentResult.exceptionOrNull())
        assertIs<IllegalArgumentException>(error.cause)
        assertFalse(documentManager.getDocumentById(unsignedDocument.id) is IssuedDocument)
    }

    @Test
    fun `should return failure result when a claim of an SD-JWT VC is nested too deeply`() {
        val vct = "urn:eudi:pid:1"
        val unsignedDocument = documentManager.createDocument(
            format = SdJwtVcFormat(vct = vct),
            createSettings = CreateDocumentSettings(
                secureAreaIdentifier = secureArea.identifier,
                createKeySettings = SoftwareCreateKeySettings.Builder().build(),
            )
        ).getOrThrow()
        val issuerProvidedCredentials = runBlocking {
            unsignedDocument.getPoPSigners().map {
                val keyInfo = it.getKeyInfo()
                // A claim of 65 nested arrays. The cnf claim holds the key of the credential.
                val payload = """{"vct":"$vct","cnf":{"jwk":${keyInfo.publicKey.toJwk()}},""" +
                    """"nationalities":${"[".repeat(65)}"GR"${"]".repeat(65)}}"""
                IssuerProvidedCredential(keyInfo.alias, sdJwt(payload).toByteArray())
            }
        }

        val storeDocumentResult =
            documentManager.storeIssuedDocument(unsignedDocument, issuerProvidedCredentials)

        val error = assertIs<IllegalArgumentException>(storeDocumentResult.exceptionOrNull())
        assertIs<IllegalArgumentException>(error.cause)
        assertFalse(documentManager.getDocumentById(unsignedDocument.id) is IssuedDocument)
    }

    /** An SD-JWT without disclosures, whose JWT carries [payload] and is not signed. */
    private fun sdJwt(payload: String): String {
        fun String.base64Url() = java.util.Base64.getUrlEncoder().withoutPadding().encodeToString(toByteArray())
        return """{"alg":"ES256","typ":"dc+sd-jwt"}""".base64Url() + "." + payload.base64Url() + ".c2lnbmF0dXJl~"
    }

    @Test
    fun `should create document with null issuerMetaData if not provided`() {
        val createKeySettings = SoftwareCreateKeySettings.Builder().build()
        val createSettings = CreateDocumentSettings(
            secureAreaIdentifier = secureArea.identifier,
            createKeySettings = createKeySettings,

        )
        val result = documentManager.createDocument(
            format = MsoMdocFormat(docType = "eu.europa.ec.eudi.pid.1"),
            createSettings = createSettings
            // Assuming issuerMetadata is not passed here and UnsignedDocument.issuerMetadata defaults to null
        )

        assertTrue(result.isSuccess)
        val document = result.getOrThrow()
        // This assertion assumes UnsignedDocument has an 'issuerMetadata' property that is nullable
        // and defaults to null or is not set by the createDocument method without explicit input.
        assertNull(document.issuerMetadata)
    }

    @OptIn(ExperimentalStdlibApi::class)
    @Test
    fun `should store deferred document successfully`() {
        // Prepare an unsigned document first
        val createKeySettings = SoftwareCreateKeySettings.Builder().build()
        val createDocumentSettings = CreateDocumentSettings(
            secureAreaIdentifier = secureArea.identifier,
            createKeySettings = createKeySettings
        )
        val createDocumentResult = documentManager.createDocument(
            format = MsoMdocFormat(docType = "eu.europa.ec.eudi.pid.1"),
            createSettings = createDocumentSettings
        )
        assertTrue(createDocumentResult.isSuccess)
        val unsignedDocument = createDocumentResult.getOrThrow()
        unsignedDocument.name = "Deferred Document Test"

        // Sample related data for deferred issuance
        val deferredRelatedData = "Sample deferred issuance data".encodeToByteArray()

        // Store the document for deferred issuance
        val storeDeferredResult = documentManager.storeDeferredDocument(
            unsignedDocument = unsignedDocument,
            relatedData = deferredRelatedData
        )

        // Validate result
        assertTrue(storeDeferredResult.isSuccess)
        val deferredDocument = storeDeferredResult.getOrThrow()

        // Verify properties of the deferred document
        assertEquals(unsignedDocument.id, deferredDocument.id)
        assertEquals(unsignedDocument.name, deferredDocument.name)
        assertEquals(documentManager.identifier, deferredDocument.documentManagerId)

        // Verify document is in deferred state
        assertFalse(deferredDocument.isCertified)

        // Verify we can retrieve the document from the manager
        val retrievedDocument = documentManager.getDocumentById(deferredDocument.id)
        assertNotNull(retrievedDocument)
        assertIs<DeferredDocument>(retrievedDocument)
    }

    @Test
    fun `should return failure when document not found for deferred issuance`() {
        val mockDocument = mockk<UnsignedDocument>(relaxed = true) {
            every { id } returns "non_existent_document_id_456"
        }

        // Sample related data
        val dummyRelatedData = "Test related data".toByteArray()

        // Attempt to store a deferred document with non-existent ID
        val storeDeferredResult = documentManager.storeDeferredDocument(
            unsignedDocument = mockDocument,
            relatedData = dummyRelatedData
        )

        // Validate failure
        assertTrue(storeDeferredResult.isFailure)
        assertIs<IllegalArgumentException>(storeDeferredResult.exceptionOrNull())
    }

    @Test
    fun `should not delete a document managed by another document manager`() {
        val sharedStorage = EphemeralStorage()
        val document = createPidDocument(managerOver("owner", sharedStorage))

        val result = managerOver("other", sharedStorage).deleteDocumentById(document.id)

        assertIs<IllegalArgumentException>(result.exceptionOrNull())
        assertNotNull(managerOver("owner", sharedStorage).getDocumentById(document.id))
    }

    @Test
    fun `should report a document without metadata as not found when deleting`() {
        val sharedStorage = EphemeralStorage()
        val document = runBlocking { managerOver("owner", sharedStorage).documentStore.createDocument() }

        val result = managerOver("other", sharedStorage).deleteDocumentById(document.identifier)

        assertIs<IllegalArgumentException>(result.exceptionOrNull())
    }

    @Test
    fun `should return a failure when deleting a document whose metadata cannot be read`() {
        val sharedStorage = EphemeralStorage()
        val unreadableMetadata = object : AbstractDocumentMetadata {
            override fun serialize() = ByteString(Cbor.encode(buildCborMap {}))
        }
        val document = runBlocking {
            managerOver("owner", sharedStorage).documentStore.createDocument(metadata = unreadableMetadata)
        }

        val result = managerOver("other", sharedStorage).deleteDocumentById(document.identifier)

        assertIs<IllegalStateException>(result.exceptionOrNull())
    }

    @Test
    fun `should not store as issued a document managed by another document manager`() {
        val sharedStorage = EphemeralStorage()
        val document = createPidDocument(managerOver("owner", sharedStorage))
        val credentials = issuerProvidedCredentials(
            unsignedDocument = document,
            msoDocType = PID_DOC_TYPE,
            msoNameSpaces = pidNameSpaces("Doe"),
            issuedNameSpaces = pidNameSpaces("Doe"),
        )

        val result = managerOver("other", sharedStorage).storeIssuedDocument(document, credentials)

        assertIs<IllegalArgumentException>(result.exceptionOrNull())
        val stored = assertNotNull(managerOver("owner", sharedStorage).getDocumentById(document.id))
        assertFalse(stored is IssuedDocument)
    }

    @Test
    fun `should not store for deferred issuance a document managed by another document manager`() {
        val sharedStorage = EphemeralStorage()
        val document = createPidDocument(managerOver("owner", sharedStorage))

        val result = managerOver("other", sharedStorage)
            .storeDeferredDocument(document, "related data".encodeToByteArray())

        assertIs<IllegalArgumentException>(result.exceptionOrNull())
        val stored = assertNotNull(managerOver("owner", sharedStorage).getDocumentById(document.id))
        assertFalse(stored is DeferredDocument)
    }

    @Test
    fun `should delete the document when creating its keys fails`() {
        for (format in listOf(MsoMdocFormat(docType = PID_DOC_TYPE), SdJwtVcFormat(vct = SD_JWT_VCT))) {
            val failingSecureArea = FailingSecureArea(runBlocking { SoftwareSecureArea.create(EphemeralStorage()) })
            val manager = DocumentManagerImpl(
                identifier = "document_manager",
                storage = EphemeralStorage(),
                secureAreaRepository = runBlocking {
                    SecureAreaRepository.Builder().apply { add(failingSecureArea) }.build()
                },
            )

            val result = manager.createDocument(
                format = format,
                createSettings = CreateDocumentSettings(
                    secureAreaIdentifier = failingSecureArea.identifier,
                    createKeySettings = SoftwareCreateKeySettings.Builder().build(),
                ),
            )

            assertEquals(FailingSecureArea.FAILURE_MESSAGE, result.exceptionOrNull()?.message)
            assertTrue(runBlocking { manager.documentStore.listDocumentIds() }.isEmpty())
        }
    }

    /** A [SecureArea] whose [batchCreateKey] fails. */
    private class FailingSecureArea(delegate: SecureArea) : SecureArea by delegate {
        override suspend fun batchCreateKey(
            numKeys: Int,
            createKeySettings: CreateKeySettings,
        ): BatchCreateKeyResult = error(FAILURE_MESSAGE)

        companion object {
            const val FAILURE_MESSAGE = "Key creation failed"
        }
    }

    private fun managerOver(identifier: String, storage: Storage) = DocumentManagerImpl(
        identifier = identifier,
        storage = storage,
        secureAreaRepository = secureAreaRepository,
    )

    /** Returns a manager whose documents and keys are both in [storage]. */
    private suspend fun managerWithKeysIn(storage: Storage) = DocumentManagerImpl(
        identifier = "document_manager",
        storage = storage,
        secureAreaRepository = SecureAreaRepository.Builder()
            .add(SoftwareSecureArea.create(storage))
            .build(),
    )

    private companion object {
        private const val PID_DOC_TYPE = "eu.europa.ec.eudi.pid.1"
        private const val SD_JWT_VCT = "urn:eudi:pid:1"
    }
}
