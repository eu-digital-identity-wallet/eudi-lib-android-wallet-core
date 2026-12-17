/*
 * Copyright (c) 2024-2026 European Commission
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

package eu.europa.ec.eudi.iso18013.transfer.response.device

import android.util.Log
import eu.europa.ec.eudi.iso18013.transfer.DeviceRequest
import eu.europa.ec.eudi.iso18013.transfer.KeyLockPassphrase
import eu.europa.ec.eudi.iso18013.transfer.createDocumentManager
import eu.europa.ec.eudi.iso18013.transfer.mockAndroidLog
import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.ResponseResult
import eu.europa.ec.eudi.iso18013.transfer.zkp.ZkResponsePolicy
import eu.europa.ec.eudi.wallet.document.DocumentManager
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.mockito.MockedStatic
import org.multipaz.cbor.Cbor
import org.multipaz.mdoc.response.DeviceResponseParser
import org.multipaz.mdoc.request.DeviceRequest as MultipazDeviceRequest
import org.multipaz.mdoc.request.DeviceRequestInfo
import org.multipaz.mdoc.request.DocRequestInfo
import org.multipaz.mdoc.request.DocumentSet
import org.multipaz.mdoc.request.UseCase
import org.multipaz.mdoc.request.ZkRequest
import org.multipaz.mdoc.zkp.ZkSystem
import org.multipaz.mdoc.zkp.ZkSystemRepository
import org.multipaz.mdoc.zkp.ZkSystemSpec
import org.multipaz.presentment.PresentmentSelection
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.request.MdocRequestedClaim
import org.multipaz.request.RequestedClaim
import org.multipaz.credential.SecureAreaBoundCredential
import org.multipaz.securearea.software.SoftwareKeyUnlockData
import org.multipaz.securearea.software.SoftwareSecureArea
import org.multipaz.util.Constants
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

/**
 * Integration tests for [DeviceRequestProcessor] using real sample mdoc credentials
 */
class DeviceRequestProcessorTest {

    private lateinit var mockLog: MockedStatic<Log>

    @BeforeTest
    fun setUp() {
        mockLog = mockAndroidLog()
    }

    @AfterTest
    fun tearDown() {
        mockLog.close()
    }

    @Test
    fun `process returns ProcessedDeviceRequest with matched mDL credential and the expected requested claims`() =
        runBlocking {
            val documentManager = createDocumentManager(keyLockPassphrase = null)
            val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())

            val processed = processor.process(DeviceRequest)

            val success = assertIs<ProcessedDeviceRequest>(processed)
            // One PresentmentUseCase per DocRequest (here: one) with one matching mDL.
            val match = success.presentmentData.useCases.single()
                .solutions.flatMap { it.matches }.single()

            val claimsByName = match.claims.keys
                .filterIsInstance<MdocRequestedClaim>()
                .map { it.namespaceName to it.dataElementName }
                .toSet()

            // Soft matching: the verifier asked for five elements but the sample mDL doesn't
            // carry the `Utopia/UtopiaID` element — so it's omitted from the match.
            assertEquals(
                setOf(
                    "org.iso.18013.5.1" to "given_name",
                    "org.iso.18013.5.1" to "birth_date",
                    "org.iso.18013.5.1" to "issue_date",
                    "org.iso.18013.5.1" to "portrait",
                ),
                claimsByName,
            )
        }

    @Test
    fun `process returns Failure when the request is not a DeviceRequest`(): Unit = runBlocking {
        val documentManager = createDocumentManager(keyLockPassphrase = null)
        val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())
        val unknownRequest = mockk<Request>()

        val processed = processor.process(unknownRequest)

        assertIs<RequestProcessor.ProcessedRequest.Failure>(processed)
    }

    @Test
    fun `process plus generateResponse produces a valid signed DeviceResponse end-to-end`() =
        runBlocking {
            val documentManager = createDocumentManager(keyLockPassphrase = null)
            val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(DeviceRequest))
            val match = processed.firstMatch()

            // Full disclosure: the user confirms every matched claim.
            val selection = PresentmentSelection(matches = listOf(match))
            val result = processed.generateResponse(
                selection = selection,
                keyUnlockData = emptyMap(),
            )

            val success = assertIs<ResponseResult.Success>(result)
            val response = assertIs<DeviceResponse>(success.response)
            assertEquals(1, response.documentIds.size)

            val parsed = DeviceResponseParser(
                encodedDeviceResponse = response.deviceResponseBytes,
                encodedSessionTranscript = response.sessionTranscriptBytes,
            ).parse()
            assertEquals(Constants.DEVICE_RESPONSE_STATUS_OK, parsed.status)
            assertEquals(1, parsed.documents.size)
            val doc = parsed.documents.single()
            assertEquals("org.iso.18013.5.1.mDL", doc.docType)
        }

    @Test
    fun `generateResponse includes only the user-selected subset of claims in the issuer-signed payload`() =
        runBlocking {
            // The user confirms only a *subset* of the matched claims (1 of 4). The response
            // must include exactly that subset on the wire — none of the un-confirmed claims
            // may leak through. This is the new-API equivalent of the old `DisclosedDocument`
            // constructor + filtering behaviour: building a selection with a narrower
            // `match.claims` map and verifying it reaches the issuer-signed output.
            val documentManager = createDocumentManager(keyLockPassphrase = null)
            val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(DeviceRequest))
            val fullMatch = processed.firstMatch()

            // Narrow the user's confirmed claims down to `given_name` only.
            val narrowedMatch = fullMatch.copy(
                claims = fullMatch.claims.filterKeys { req ->
                    req is MdocRequestedClaim && req.dataElementName == "given_name"
                },
            )
            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(narrowedMatch)),
                keyUnlockData = emptyMap(),
            )

            val response = assertIs<DeviceResponse>(assertIs<ResponseResult.Success>(result).response)
            val parsed = DeviceResponseParser(
                encodedDeviceResponse = response.deviceResponseBytes,
                encodedSessionTranscript = response.sessionTranscriptBytes,
            ).parse()
            val disclosed = parsed.documents.single().run {
                issuerNamespaces.flatMap { ns -> getIssuerEntryNames(ns).map { ns to it } }.toSet()
            }
            assertEquals(setOf("org.iso.18013.5.1" to "given_name"), disclosed)
        }

    @Test
    fun `process plus generateResponse returns the nearest age attestation for an mDL age_over_NN request`() =
        runBlocking {
            // The sample mDL has age_over_15, 18 and 21 true, and age_over_60, 65 and 68 false.
            val sessionTranscript = Cbor.decode(byteArrayOf(0))
            val deviceRequest = MultipazDeviceRequest.Builder(sessionTranscript)
                .addDocRequest(
                    docType = "org.iso.18013.5.1.mDL",
                    nameSpaces = mapOf("org.iso.18013.5.1" to mapOf("age_over_20" to false)),
                )
                .build()
            val request = DeviceRequest(
                sessionTranscriptBytes = Cbor.encode(sessionTranscript),
                deviceRequestBytes = Cbor.encode(deviceRequest.toDataItem()),
            )
            val processor = DeviceRequestProcessor(
                createDocumentManager(keyLockPassphrase = null),
                ReaderAuthPolicy.DoNotEnforce(),
            )
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(request))

            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(processed.firstMatch())),
                keyUnlockData = emptyMap(),
            )

            val response = assertIs<DeviceResponse>(assertIs<ResponseResult.Success>(result).response)
            val document = DeviceResponseParser(
                encodedDeviceResponse = response.deviceResponseBytes,
                encodedSessionTranscript = response.sessionTranscriptBytes,
            ).parse().documents.single()
            assertEquals(listOf("age_over_21"), document.getIssuerEntryNames("org.iso.18013.5.1"))
            assertEquals(true, document.getIssuerEntryBoolean("org.iso.18013.5.1", "age_over_21"))
        }

    @Test
    fun `generateResponse with a PIN-locked credential succeeds when matching KeyUnlockData is provided`() =
        runBlocking {
            val documentManager = createDocumentManager(keyLockPassphrase = KeyLockPassphrase)
            val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(DeviceRequest))
            val match = processed.firstMatch()

            // Provide the correct unlock data keyed by the credential's own identifier —
            // the wallet routes the per-credential entry to SecureArea.sign during signing.
            val boundCredential = assertIs<SecureAreaBoundCredential>(match.credential)
            val keyUnlockData = mapOf(
                boundCredential.identifier to SoftwareKeyUnlockData(
                    secureArea = assertIs<SoftwareSecureArea>(boundCredential.secureArea),
                    alias = boundCredential.alias,
                    passphrase = KeyLockPassphrase,
                ),
            )

            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(match)),
                keyUnlockData = keyUnlockData,
            )

            val response = assertIs<DeviceResponse>(assertIs<ResponseResult.Success>(result).response)
            assertEquals(
                response.documentIds.size,
                1,
                "Locked-key signing must produce one signed document"
            )
            val parsed = DeviceResponseParser(
                encodedDeviceResponse = response.deviceResponseBytes,
                encodedSessionTranscript = response.sessionTranscriptBytes,
            ).parse()
            assertEquals(Constants.DEVICE_RESPONSE_STATUS_OK, parsed.status)
        }

    @Test
    fun `process propagates CancellationException from suspending work instead of returning Failure`(): Unit =
        runBlocking {
            // process() flows through DocRequest.toPresentmentUseCase, which calls
            // getValidIssuedMsoMdocDocuments -> documentManager.getDocuments(). Throwing
            // CancellationException from there exercises the outer `catch (Throwable)` —
            // it must re-throw so the parent scope's cancellation propagates instead of
            // being swallowed into a spurious ProcessedRequest.Failure.
            val documentManager = mockk<DocumentManager> {
                coEvery { getDocuments(any()) } throws CancellationException("scope cancelled")
            }
            val processor = DeviceRequestProcessor(documentManager, ReaderAuthPolicy.DoNotEnforce())

            val thrown = assertFailsWith<CancellationException> {
                processor.process(DeviceRequest)
            }
            assertEquals("scope cancelled", thrown.message)
        }

    @Test
    fun `with zkRequired, a credential is not offered when no ZK system is configured`() = runBlocking {
        val processor = DeviceRequestProcessor(
            createDocumentManager(keyLockPassphrase = null),
            ReaderAuthPolicy.DoNotEnforce(),
            zkSystemRepository = null,
        )

        val processed = assertIs<ProcessedDeviceRequest>(processor.process(zkDeviceRequest(zkRequired = true)))

        assertEquals(emptyList(), processed.presentmentData.useCases)
    }

    @Test
    fun `without zkRequired, a credential is offered when no ZK system is configured`() = runBlocking {
        val processor = DeviceRequestProcessor(
            createDocumentManager(keyLockPassphrase = null),
            ReaderAuthPolicy.DoNotEnforce(),
            zkSystemRepository = null,
        )

        val processed = assertIs<ProcessedDeviceRequest>(processor.process(zkDeviceRequest(zkRequired = false)))

        assertEquals(2, processed.firstMatch().claims.size)
    }

    @Test
    fun `with zkRequired, a credential is offered only when a ZK system matches its claims`() = runBlocking {
        val documentManager = createDocumentManager(keyLockPassphrase = null)
        val matching = DeviceRequestProcessor(
            documentManager,
            ReaderAuthPolicy.DoNotEnforce(),
            zkSystemRepository = zkSystemRepository(provableClaims = 2, proofError = IllegalStateException()),
        )
        val notMatching = DeviceRequestProcessor(
            documentManager,
            ReaderAuthPolicy.DoNotEnforce(),
            zkSystemRepository = zkSystemRepository(provableClaims = 3, proofError = IllegalStateException()),
        )

        val offered = assertIs<ProcessedDeviceRequest>(matching.process(zkDeviceRequest(zkRequired = true)))
        val notOffered = assertIs<ProcessedDeviceRequest>(notMatching.process(zkDeviceRequest(zkRequired = true)))

        assertEquals(2, offered.firstMatch().claims.size)
        assertEquals(emptyList(), notOffered.presentmentData.useCases)
    }

    @Test
    fun `with zkRequired, generateResponse fails when proof generation fails, also with FallbackToFullDisclosure`() =
        runBlocking {
            val processor = DeviceRequestProcessor(
                createDocumentManager(keyLockPassphrase = null),
                ReaderAuthPolicy.DoNotEnforce(),
                zkSystemRepository = zkSystemRepository(provableClaims = 2, proofError = IllegalStateException("proof")),
                zkResponsePolicy = ZkResponsePolicy.FallbackToFullDisclosure,
            )
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(zkDeviceRequest(zkRequired = true)))

            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(processed.firstMatch())),
                keyUnlockData = emptyMap(),
            )

            assertEquals("proof", assertIs<ResponseResult.Failure>(result).throwable.message)
        }

    @Test
    fun `without zkRequired, generateResponse with FallbackToFullDisclosure returns the document when proof generation fails`() =
        runBlocking {
            val processor = DeviceRequestProcessor(
                createDocumentManager(keyLockPassphrase = null),
                ReaderAuthPolicy.DoNotEnforce(),
                zkSystemRepository = zkSystemRepository(provableClaims = 2, proofError = IllegalStateException("proof")),
                zkResponsePolicy = ZkResponsePolicy.FallbackToFullDisclosure,
            )
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(zkDeviceRequest(zkRequired = false)))

            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(processed.firstMatch())),
                keyUnlockData = emptyMap(),
            )

            val response = assertIs<DeviceResponse>(assertIs<ResponseResult.Success>(result).response)
            val document = DeviceResponseParser(
                encodedDeviceResponse = response.deviceResponseBytes,
                encodedSessionTranscript = response.sessionTranscriptBytes,
            ).parse().documents.single()
            assertEquals(
                setOf("given_name", "birth_date"),
                document.getIssuerEntryNames("org.iso.18013.5.1").toSet(),
            )
        }

    @Test
    fun `with zkRequired, generateResponse fails when no ZK system spec matches the disclosed claims`(): Unit =
        runBlocking {
            val processor = DeviceRequestProcessor(
                createDocumentManager(keyLockPassphrase = null),
                ReaderAuthPolicy.DoNotEnforce(),
                zkSystemRepository = zkSystemRepository(provableClaims = 2, proofError = IllegalStateException("proof")),
            )
            val processed = assertIs<ProcessedDeviceRequest>(processor.process(zkDeviceRequest(zkRequired = true)))
            val match = processed.firstMatch()
            // The user discloses one of the two claims, and the ZK system proves only two.
            val narrowedMatch = match.copy(
                claims = match.claims.filterKeys { (it as MdocRequestedClaim).dataElementName == "given_name" },
            )

            val result = processed.generateResponse(
                selection = PresentmentSelection(matches = listOf(narrowedMatch)),
                keyUnlockData = emptyMap(),
            )

            val error = assertIs<IllegalStateException>(assertIs<ResponseResult.Failure>(result).throwable)
            assertEquals(
                "The DocRequest for org.iso.18013.5.1.mDL requires a ZK proof, but no ZK system spec " +
                        "matches the disclosed data elements",
                error.message,
            )
        }

    /** A request for two elements of the sample mDL, with a ZK request for the system "test-zk". */
    private fun zkDeviceRequest(zkRequired: Boolean): DeviceRequest {
        val sessionTranscript = Cbor.decode(byteArrayOf(0))
        val deviceRequestInfo = DeviceRequestInfo.fromValues(
            useCases = listOf(
                UseCase(
                    mandatory = true,
                    documentSets = listOf(DocumentSet(docRequestIds = listOf(0))),
                    purposeHints = emptyMap(),
                )
            ),
        )
        val deviceRequest = MultipazDeviceRequest.Builder(sessionTranscript, deviceRequestInfo)
            .addDocRequest(
                docType = "org.iso.18013.5.1.mDL",
                nameSpaces = mapOf("org.iso.18013.5.1" to mapOf("given_name" to false, "birth_date" to false)),
                docRequestInfo = DocRequestInfo(
                    zkRequest = ZkRequest(
                        systemSpecs = listOf(ZkSystemSpec(id = "spec-1", system = "test-zk")),
                        zkRequired = zkRequired,
                    ),
                ),
            )
            .build()
        return DeviceRequest(
            sessionTranscriptBytes = Cbor.encode(sessionTranscript),
            deviceRequestBytes = Cbor.encode(deviceRequest.toDataItem()),
        )
    }

    /**
     * A repository with the ZK system "test-zk", which has a spec only for [provableClaims] claims
     * and whose proof generation throws [proofError].
     */
    private fun zkSystemRepository(provableClaims: Int, proofError: Throwable): ZkSystemRepository {
        val zkSystem = mockk<ZkSystem> {
            every { name } returns "test-zk"
            every { getMatchingSystemSpec(any(), any()) } answers {
                ZkSystemSpec(id = "spec-1", system = "test-zk")
                    .takeIf { secondArg<List<RequestedClaim>>().size == provableClaims }
            }
            every { generateProof(any(), any(), any(), any()) } throws proofError
        }
        return ZkSystemRepository().add(zkSystem)
    }

    private fun ProcessedDeviceRequest.firstMatch(): PresentmentCredentialMatch =
        presentmentData.useCases.single()
            .solutions.flatMap { it.matches }.single()
}