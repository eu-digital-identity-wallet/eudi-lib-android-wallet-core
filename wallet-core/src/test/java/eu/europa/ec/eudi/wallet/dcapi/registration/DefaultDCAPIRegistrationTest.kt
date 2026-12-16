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
import androidx.credentials.registry.provider.RegisterCredentialsRequest
import androidx.credentials.registry.provider.RegistryManager
import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.wallet.dcapi.DCAPIConfig
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRegisteredData
import eu.europa.ec.eudi.wallet.dcapi.internal.getAppName
import eu.europa.ec.eudi.wallet.dcapi.internal.getLocale
import eu.europa.ec.eudi.wallet.dcapi.internal.getMatcher
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.Outcome
import eu.europa.ec.eudi.wallet.document.format.MsoMdocData
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkObject
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.multipaz.cbor.Cbor
import org.multipaz.cbor.Tstr
import org.multipaz.context.applicationContext
import org.multipaz.document.NameSpacedData
import java.util.Locale
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DefaultDCAPIRegistrationTest {

    private val context = mockk<Context>(relaxed = true)
    private val registryManager = mockk<RegistryManager>()

    /** The calls made while registering, in order. */
    private val events = mutableListOf<String>()
    private val registered = mutableListOf<RegisterCredentialsRequest>()

    @Before
    fun setUp() {
        mockkObject(RegistryManager.Companion)
        every { RegistryManager.create(any()) } returns registryManager
        coEvery { registryManager.clearCredentialRegistry(any()) } answers {
            events += "clear"
            mockk(relaxed = true)
        }
        coEvery { registryManager.registerCredentials(capture(registered)) } answers {
            events += "register"
            mockk(relaxed = true)
        }
        mockkStatic(Context::getAppName, Context::getLocale, Context::getMatcher)
        every { context.getAppName() } returns "Wallet"
        every { context.getLocale() } returns Locale.ENGLISH
        every { context.getMatcher(any()) } returns byteArrayOf(0x00)
    }

    @After
    fun tearDown() = unmockkAll()

    @Test
    fun `a document whose data cannot be read is left out and the other documents are registered`(): Unit =
        runBlocking {
            val unreadable = mockk<IssuedDocument> {
                every { id } returns "unreadable"
                every { name } returns "Unreadable document"
                every { format } returns MsoMdocFormat(DOC_TYPE)
                every { issuerMetadata } returns null
                every { data } throws StackOverflowError()
            }

            registration(listOf(unreadable, mdocDocument())).registerCredentials()

            val credentials = CBORObject.DecodeFromBytes(registered.single().credentials)["credentials"]
            assertEquals(listOf("Readable document"), credentials.values.map { it["title"].AsString() })
        }

    @Test
    fun `the current registrations are cleared after the new ones are built`(): Unit = runBlocking {
        registration(listOf(mdocDocument { events += "read" })).registerCredentials()

        assertEquals(listOf("read", "clear", "register"), events)
    }

    @Test
    fun `the claims of a document are registered with the default of the configuration`(): Unit = runBlocking {
        DefaultDCAPIRegistration(
            context = context,
            documentManager = documentManager(listOf(mdocDocument())),
            supportedProtocols = listOf(DCAPIProtocol.ISO_MDOC),
            registeredData = DCAPIConfig.Builder().build().registeredData,
            ioDispatcher = Dispatchers.Unconfined,
        ).registerCredentials()

        val credentials = CBORObject.DecodeFromBytes(registered.single().credentials)["credentials"]
        assertTrue(credentials.values.single()["mdoc"].ContainsKey("namespaces"))
    }

    @Test
    fun `the document manager registers the data that the setting selects`() {
        mockkStatic("org.multipaz.context.ContextUtilKt")
        every { applicationContext } returns context
        val delegate = documentManager(listOf(mdocDocument()))
        every { delegate.deleteDocumentById(any()) } returns Outcome.success(null)

        DocumentManagerWithDCAPI(
            delegate = delegate,
            supportedProtocols = listOf(DCAPIProtocol.ISO_MDOC),
            registeredData = DCAPIRegisteredData.TYPES_ONLY,
        ).deleteDocumentById("other")

        coVerify(timeout = 5_000) { registryManager.registerCredentials(any()) }
        val credentials = CBORObject.DecodeFromBytes(registered.single().credentials)["credentials"]
        assertFalse(credentials.values.single()["mdoc"].ContainsKey("namespaces"))
    }

    private fun documentManager(documents: List<IssuedDocument>): DocumentManager = mockk {
        every { getDocuments(predicate = any()) } returns documents
        every { getDocuments(predicate = null) } returns documents
    }

    private fun registration(documents: List<IssuedDocument>) = DefaultDCAPIRegistration(
        context = context,
        documentManager = documentManager(documents),
        supportedProtocols = listOf(DCAPIProtocol.ISO_MDOC),
        registeredData = DCAPIRegisteredData.TYPES_AND_ATTRIBUTES,
        ioDispatcher = Dispatchers.Unconfined,
    )

    private fun mdocDocument(onDataRead: () -> Unit = {}): IssuedDocument {
        val nameSpacedData = NameSpacedData.Builder()
            .putEntry(NAME_SPACE, "family_name", Cbor.encode(Tstr("Doe")))
            .build()
        return mockk {
            every { id } returns "readable"
            every { name } returns "Readable document"
            every { format } returns MsoMdocFormat(DOC_TYPE)
            every { issuerMetadata } returns null
            every { data } answers {
                onDataRead()
                MsoMdocData(MsoMdocFormat(DOC_TYPE), issuerMetadata = null, nameSpacedData = nameSpacedData)
            }
            coEvery { getCredentials() } returns emptyList()
        }
    }

    private companion object {
        const val DOC_TYPE = "org.iso.18013.5.1.mDL"
        const val NAME_SPACE = "org.iso.18013.5.1"
    }
}
