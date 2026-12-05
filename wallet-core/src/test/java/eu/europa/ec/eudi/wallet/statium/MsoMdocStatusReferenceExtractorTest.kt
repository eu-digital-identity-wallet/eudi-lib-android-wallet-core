/*
 * Copyright (c) 2025 European Commission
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

package eu.europa.ec.eudi.wallet.statium

import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.statium.StatusReference
import eu.europa.ec.eudi.statium.TokenStatusListSpec.IDX
import eu.europa.ec.eudi.statium.TokenStatusListSpec.STATUS
import eu.europa.ec.eudi.statium.TokenStatusListSpec.STATUS_LIST
import eu.europa.ec.eudi.statium.TokenStatusListSpec.URI
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.format.DocumentData
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkConstructor
import io.mockk.mockkStatic
import io.mockk.spyk
import io.mockk.unmockkAll
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import kotlinx.io.bytestring.ByteString
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.multipaz.cbor.Bstr
import org.multipaz.cbor.Cbor
import org.multipaz.cbor.Tagged
import org.multipaz.cose.CoseSign1
import org.multipaz.credential.SecureAreaBoundCredential
import org.multipaz.mdoc.mso.StaticAuthDataParser
import kotlin.test.assertIs

class MsoMdocStatusReferenceExtractorTest {

    private lateinit var statusListExtractor: MsoMdocStatusReferenceExtractor
    private lateinit var mockDocument: IssuedDocument

    @Before
    fun setUp() {
        statusListExtractor = MsoMdocStatusReferenceExtractor

        // Mock the IssuedDocument
        mockDocument = mockk(relaxed = true)
        val mockDocFormat = MsoMdocFormat(docType = "eu.europa.ec.eudi.pid.1")
        val mockDocData = mockk<DocumentData> {
            every { format } returns mockDocFormat
        }

        every { mockDocument.format } returns mockDocFormat
        every { mockDocument.data } returns mockDocData
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    // Tests for parseMso method

    @Test
    fun `parseMso correctly parses valid MSO data`() = runTest {
        val mso = createMockCborMapWithStatus("https://example.com/status", 7)
        val document = documentWithIssuerAuth(issuerAuthWithMso(mso))

        assertEquals(mso, statusListExtractor.parseMso(document))
        verify { anyConstructed<StaticAuthDataParser>().parse() }
    }

    @Test
    fun `parseMso accepts a tagged COSE_Sign1 issuerAuth`() = runTest {
        val mso = createMockCborMapWithStatus("https://example.com/status", 7)
        val tagged = Cbor.encode(Tagged(18, Cbor.decode(issuerAuthWithMso(mso))))
        val document = documentWithIssuerAuth(tagged)

        assertEquals(mso, statusListExtractor.parseMso(document))
    }

    @Test
    fun `extractStatusReference reads the status list from a real issuerAuth`() = runTest {
        val mso = createMockCborMapWithStatus("https://example.com/status", 7)
        val document = documentWithIssuerAuth(issuerAuthWithMso(mso))

        val statusReference = statusListExtractor.extractStatusReference(document).getOrThrow()

        assertEquals("https://example.com/status", statusReference.uri)
        assertEquals(7, statusReference.index.value)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `parseMso throws exception for non-MsoMdoc format`() = runTest {
        // Setup document with SdJwtVcFormat
        val wrongFormatDoc = mockk<IssuedDocument> {
            every { format } returns SdJwtVcFormat(vct = "TestVct")
        }

        // This should throw IllegalArgumentException
        statusListExtractor.parseMso(wrongFormatDoc)
    }

    @Test(expected = Exception::class)
    fun `parseMso handles StaticAuthDataParser exceptions`() = runTest {
        // Setup
        val mockFormat = MsoMdocFormat(docType = "eu.europa.ec.eudi.pid.1")
        val expectedCborMap = createMockCborMapWithoutStatus()
        val mockCredential = mockk<SecureAreaBoundCredential> {
            every { issuerProvidedData } returns ByteString(ByteArray(10))
        }
        val mockDocument = mockk<IssuedDocument> {
            every { format } returns mockFormat
            coEvery { findCredential() } returns mockCredential
        }

        // Mock StaticAuthDataParser to throw exception
        mockkStatic(StaticAuthDataParser::class)
        every { StaticAuthDataParser(any()) } throws RuntimeException("Parser error")

        // This should propagate the exception
        statusListExtractor.parseMso(mockDocument)
    }

    @Test(expected = Exception::class)
    fun `parseMso handles COSE Message decoding exceptions`() = runTest {
        // issuerAuth that is not a COSE_Sign1
        statusListExtractor.parseMso(documentWithIssuerAuth(ByteArray(5)))
    }

    /**
     * An mso_mdoc document whose issuerAuth, as read by [StaticAuthDataParser], is [issuerAuth].
     */
    private fun documentWithIssuerAuth(issuerAuth: ByteArray): IssuedDocument {
        val credential = mockk<SecureAreaBoundCredential> {
            every { issuerProvidedData } returns ByteString(ByteArray(10))
        }
        val staticAuthData = mockk<StaticAuthDataParser.StaticAuthData> {
            every { this@mockk.issuerAuth } returns issuerAuth
        }
        mockkConstructor(StaticAuthDataParser::class)
        every { anyConstructed<StaticAuthDataParser>().parse() } returns staticAuthData
        return mockk {
            every { format } returns MsoMdocFormat(docType = "eu.europa.ec.eudi.pid.1")
            coEvery { findCredential() } returns credential
        }
    }

    /**
     * An untagged COSE_Sign1 whose payload is the MobileSecurityObjectBytes of [mso]
     * (ISO/IEC 18013-5 9.1.2.4). The signature is not checked by the extractor.
     */
    private fun issuerAuthWithMso(mso: CBORObject): ByteArray {
        val msoBytes = Cbor.encode(Tagged(24, Bstr(mso.EncodeToBytes())))
        return Cbor.encode(
            CoseSign1(
                protectedHeaders = emptyMap(),
                unprotectedHeaders = emptyMap(),
                signature = ByteArray(64),
                payload = msoBytes,
            ).toDataItem()
        )
    }

    // Original tests for extractRevocationStatusData

    @Test
    fun `extractRevocationStatusData returns status list when valid data is present`() = runTest {
        // Setup CBOR data with valid status info
        val statusUri = "https://example.com/status"
        val statusIdx = 42
        val mockCborMap = createMockCborMapWithStatus(statusUri, statusIdx)

        // Use spy to avoid mocking complex dependencies
        val spiedExtractor = spyk(statusListExtractor)
        coEvery { spiedExtractor.parseMso(mockDocument) } returns mockCborMap

        // Execute test
        val result = spiedExtractor.extractStatusReference(mockDocument)

        // Verify result
        assertTrue(result.isSuccess)
        val statusData = result.getOrNull()
        requireNotNull(statusData)
        assertIs<StatusReference>(statusData)
        assertEquals(statusUri, statusData.uri)
        assertEquals(statusIdx, statusData.index.value)
    }

    @Test
    fun `extractRevocationStatusData returns failure when status is missing`() = runTest {
        // Setup CBOR data without status info
        val mockCborMap = createMockCborMapWithoutStatus()

        // Use spy to avoid mocking complex dependencies
        val spiedExtractor = spyk(statusListExtractor)
        coEvery { spiedExtractor.parseMso(mockDocument) } returns mockCborMap

        // Execute test
        val result = spiedExtractor.extractStatusReference(mockDocument)

        // Verify result
        assertTrue(result.isFailure)
    }

    @Test
    fun `extractRevocationStatusData returns failure when status URI is missing`() = runTest {
        // Setup CBOR data with missing URI
        val statusIdx = 42
        val mockCborMap = createMockCborMapWithMissingUri(statusIdx)

        // Use spy to avoid mocking complex dependencies  
        val spiedExtractor = spyk(statusListExtractor)
        coEvery { spiedExtractor.parseMso(mockDocument) } returns mockCborMap

        // Execute test
        val result = spiedExtractor.extractStatusReference(mockDocument)

        // Verify result
        assertTrue(result.isFailure)
    }

    @Test
    fun `extractRevocationStatusData returns failure when status index is missing`() = runTest {
        // Setup CBOR data with missing index
        val statusUri = "https://example.com/status"
        val mockCborMap = createMockCborMapWithMissingIndex(statusUri)

        // Use spy to avoid mocking complex dependencies
        val spiedExtractor = spyk(statusListExtractor)
        coEvery { spiedExtractor.parseMso(mockDocument) } returns mockCborMap

        // Execute test
        val result = spiedExtractor.extractStatusReference(mockDocument)

        // Verify result
        assertTrue(result.isFailure)
    }

    @Test
    fun `extractRevocationStatusData returns failure for wrong document format`() = runTest {
        // Mock document with wrong format
        val wrongFormatDoc = mockk<IssuedDocument> {
            every { format } returns mockk<DocumentFormat>() // Not MsoMdocFormat
        }

        // Execute test
        val result = statusListExtractor.extractStatusReference(wrongFormatDoc)

        // Verify result
        assertTrue(result.isFailure)
    }

    // Helper methods to create test data

    private fun createMockCborMapWithStatus(statusUri: String, statusIdx: Int): CBORObject {
        return CBORObject.NewMap()
            .Add(
                STATUS, CBORObject.NewMap()
                    .Add(
                        STATUS_LIST, CBORObject.NewMap()
                            .Add(URI, statusUri)
                            .Add(IDX, statusIdx)
                    )
            )
    }

    private fun createMockCborMapWithoutStatus(): CBORObject {
        return CBORObject.NewMap()
            .Add("other_field", "value")
    }

    private fun createMockCborMapWithMissingUri(statusIdx: Int): CBORObject {
        return CBORObject.NewMap()
            .Add(
                STATUS, CBORObject.NewMap()
                    .Add(
                        STATUS_LIST, CBORObject.NewMap()
                            .Add(IDX, statusIdx)
                    )
            )
    }

    private fun createMockCborMapWithMissingIndex(statusUri: String): CBORObject {
        return CBORObject.NewMap()
            .Add(
                STATUS, CBORObject.NewMap()
                    .Add(
                        STATUS_LIST, CBORObject.NewMap()
                            .Add(URI, statusUri)
                    )
            )
    }
}

