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

package eu.europa.ec.eudi.wallet.dcapi.process.openid4vp

import androidx.credentials.ExperimentalDigitalCredentialApi
import androidx.credentials.GetDigitalCredentialOption
import androidx.credentials.provider.CallingAppInfo
import androidx.credentials.provider.ProviderGetCredentialRequest
import androidx.credentials.registry.provider.SelectedCredentialSet
import androidx.credentials.registry.provider.selectedCredentialSet
import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.wallet.dcapi.DCAPIException
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRequest
import eu.europa.ec.eudi.wallet.dcapi.SelectedDocumentMismatchException
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.transfer.openId4vp.ReaderTrustFixture
import eu.europa.ec.eudi.wallet.transfer.openId4vp.ReaderTrustFixture.Companion.VERIFIER_ORIGIN
import eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql.DcqlRequestProcessor
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.addJsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import kotlinx.serialization.json.putJsonObject
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.multipaz.cbor.Tstr
import org.multipaz.claim.MdocClaim
import org.multipaz.credential.SecureAreaBoundCredential
import org.multipaz.presentment.PresentmentCredentialMatchSourceOpenID4VP
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs

/**
 * Tests which documents [OpenId4VpDCAPIRequestProcessor] offers for the documents that the user
 * selected in the credential picker.
 */
@OptIn(ExperimentalDigitalCredentialApi::class)
class OpenId4VpDCAPIRequestProcessorSelectionTest {

    private val fixture = ReaderTrustFixture()

    // The wallet has two documents of each type, and only the second has the birth date.
    private val documents = listOf(
        mdoc("pid-1", PID, "family_name"),
        mdoc("pid-2", PID, "family_name", "birth_date"),
        mdoc("mdl-1", MDL, "family_name"),
        mdoc("mdl-2", MDL, "family_name", "birth_date"),
    )

    @Before
    fun setUp() {
        mockkStatic("androidx.credentials.registry.provider.ProviderGetCredentialRequest")
    }

    @After
    fun tearDown() = unmockkAll()

    @Test
    fun `a selected document without a requested claim is rejected with the documents that have it`(): Unit =
        runBlocking {
            val processed = process("""{"credentials": [${query("pid", PID)}]}""", selected = listOf("pid-1"))

            val failure = assertIs<RequestProcessor.ProcessedRequest.Failure>(processed)
            val error = assertIs<SelectedDocumentMismatchException>(failure.error)
            assertEquals(listOf(listOf("pid-2")), error.alternatives?.documentChoices())
        }

    @Test
    fun `a selected document is rejected when no document of the wallet has the requested claim`(): Unit =
        runBlocking {
            val processed = process(
                """{"credentials": [${query("pid", PID, element = "resident_city")}]}""",
                selected = listOf("pid-1"),
            )

            val failure = assertIs<RequestProcessor.ProcessedRequest.Failure>(processed)
            assertIs<DCAPIException>(failure.error)
            assertFalse(failure.error is SelectedDocumentMismatchException)
        }

    @Test
    fun `a selection that leaves a required credential without a document is rejected`(): Unit = runBlocking {
        val processed = process(
            """{"credentials": [${query("pid", PID)}, ${query("mdl", MDL)}]}""",
            selected = listOf("pid-1", "mdl-2"),
        )

        val failure = assertIs<RequestProcessor.ProcessedRequest.Failure>(processed)
        val error = assertIs<SelectedDocumentMismatchException>(failure.error)
        assertEquals(listOf(listOf("pid-2", "mdl-2")), error.alternatives?.documentChoices())
    }

    @Test
    fun `an option with two credentials is not offered when only one of its documents was selected`(): Unit =
        runBlocking {
            val processed = process(
                """{
                    "credentials": [${query("pid", PID)}, ${query("mdl", MDL)}],
                    "credential_sets": [{"options": [["pid", "mdl"]]}]
                }""",
                selected = listOf("pid-2", "mdl-1"),
            )

            val failure = assertIs<RequestProcessor.ProcessedRequest.Failure>(processed)
            assertIs<DCAPIException>(failure.error)
        }

    @Test
    fun `a selected document that does not match an optional credential_set is left out`(): Unit = runBlocking {
        val processed = process(
            """{
                "credentials": [${query("pid", PID)}, ${query("mdl", MDL)}],
                "credential_sets": [{"options": [["pid"]]}, {"options": [["mdl"]], "required": false}]
            }""",
            selected = listOf("pid-2", "mdl-1"),
        )

        val success = assertIs<RequestProcessor.ProcessedRequest.Success>(processed)
        assertEquals(
            listOf("pid-2"),
            success.presentmentSelections.single().matches.map { it.credential.document.identifier },
        )
    }

    @Test
    fun `the choice with both selected documents is first when one of them is optional`(): Unit = runBlocking {
        val processed = process(
            """{
                "credentials": [${query("pid", PID)}, ${query("mdl", MDL)}],
                "credential_sets": [{"options": [["pid"]]}, {"options": [["mdl"]], "required": false}]
            }""",
            selected = listOf("pid-2", "mdl-2"),
        )

        assertEquals(listOf(listOf("pid", "mdl"), listOf("pid")), processed.choices())
    }

    @Test
    fun `the choice without the optional credential is first when one document answers both`(): Unit = runBlocking {
        val processed = process(
            """{
                "credentials": [${query("name", PID, element = "family_name")}, ${query("birth", PID)}],
                "credential_sets": [{"options": [["name"]]}, {"options": [["birth"]], "required": false}]
            }""",
            selected = listOf("pid-2"),
        )

        assertEquals(listOf(listOf("name"), listOf("name", "birth")), processed.choices())
    }

    @Test
    fun `there is no empty choice when every credential_set is optional`(): Unit = runBlocking {
        val processed = process(
            """{
                "credentials": [${query("pid", PID)}, ${query("mdl", MDL)}],
                "credential_sets": [
                    {"options": [["pid"]], "required": false},
                    {"options": [["mdl"]], "required": false}
                ]
            }""",
            selected = listOf("pid-2"),
        )

        assertEquals(listOf(listOf("pid")), processed.choices())
    }

    /** The document ids of each choice. */
    private fun RequestProcessor.ProcessedRequest.Success.documentChoices(): List<List<String>> =
        presentmentSelections.map { selection -> selection.matches.map { it.credential.document.identifier } }

    /** The credential query ids of each choice. */
    private fun RequestProcessor.ProcessedRequest.choices(): List<List<String>> =
        assertIs<RequestProcessor.ProcessedRequest.Success>(this).presentmentSelections.map { selection ->
            selection.matches.map {
                assertIs<PresentmentCredentialMatchSourceOpenID4VP>(it.source).credentialQuery.id
            }
        }

    private suspend fun process(dcql: String, selected: List<String>): RequestProcessor.ProcessedRequest =
        OpenId4VpDCAPIRequestProcessor(
            openId4VpConfig = fixture.config(),
            dcqlRequestProcessor = DcqlRequestProcessor(
                documentManager = mockk<DocumentManager> {
                    every { getDocuments(predicate = any()) } returns documents
                    every { getDocuments(predicate = null) } returns documents
                },
                readerTrustStore = fixture.readerTrustStore,
                readerAuthPolicy = ReaderAuthPolicy.DoNotEnforce(),
            ),
            privilegedAllowlist = "{}",
            supportedProtocols = listOf(DCAPIProtocol.OPENID4VP_V1_UNSIGNED),
        ).process(dcApiRequest(dcql, selected))

    /** A credential query with [id] for [element] of a document of [docType]. */
    private fun query(id: String, docType: String, element: String = "birth_date") =
        """{"id": "$id", "format": "mso_mdoc", "meta": {"doctype_value": "$docType"},
            "claims": [{"path": ["$docType", "$element"]}]}"""

    private fun dcApiRequest(dcql: String, selectedIds: List<String>): DCAPIRequest {
        val protocol = DCAPIProtocol.OPENID4VP_V1_UNSIGNED.identifier
        val json = buildJsonObject {
            putJsonArray("requests") {
                addJsonObject {
                    put("protocol", protocol)
                    putJsonObject("data") {
                        put("response_type", "vp_token")
                        put("response_mode", "dc_api")
                        put("nonce", fixture.nonce())
                        put("dcql_query", Json.parseToJsonElement(dcql))
                    }
                }
            }
        }.toString()
        val option = mockk<GetDigitalCredentialOption> { every { requestJson } returns json }
        val appInfo = mockk<CallingAppInfo> { every { getOrigin(any()) } returns VERIFIER_ORIGIN }
        val setId = "0 $protocol"
        val selectedSet = mockk<SelectedCredentialSet> {
            every { credentialSetId } returns setId
            every { credentials } returns selectedIds.map { id ->
                mockk { every { credentialId } returns "$setId $id" }
            }
        }
        val request = mockk<ProviderGetCredentialRequest> {
            every { credentialOptions } returns listOf(option)
            every { callingAppInfo } returns appInfo
        }
        every { request.selectedCredentialSet } returns selectedSet
        return DCAPIRequest(request)
    }

    /** A document whose namespace is named as its [docType]. */
    private fun mdoc(id: String, docType: String, vararg elements: String): IssuedDocument {
        val boundCredential = mockk<SecureAreaBoundCredential> {
            every { identifier } returns "credential-$id"
            every { document.identifier } returns id
            coEvery { getClaims(documentTypeRepository = null) } returns elements.map {
                MdocClaim(
                    displayName = it,
                    attribute = null,
                    docType = docType,
                    namespaceName = docType,
                    dataElementName = it,
                    value = Tstr("value"),
                )
            }
        }
        return mockk {
            every { format } returns MsoMdocFormat(docType)
            coEvery { findCredential(now = any()) } returns boundCredential
        }
    }

    private companion object {
        const val PID = "eu.europa.ec.eudi.pid.1"
        const val MDL = "org.iso.18013.5.1.mDL"
    }
}
