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

package eu.europa.ec.eudi.wallet.issue.openid4vci

import com.nimbusds.oauth2.sdk.id.Issuer as AuthorizationServerId
import eu.europa.ec.eudi.openid4vci.AccessToken
import eu.europa.ec.eudi.openid4vci.AuthorizedRequest
import eu.europa.ec.eudi.openid4vci.ClientAuthentication
import eu.europa.ec.eudi.openid4vci.CredentialConfigurationIdentifier
import eu.europa.ec.eudi.openid4vci.CredentialIssuerEndpoint
import eu.europa.ec.eudi.openid4vci.CredentialIssuerId
import eu.europa.ec.eudi.openid4vci.CredentialIssuerMetadata
import eu.europa.ec.eudi.openid4vci.Grant
import eu.europa.ec.eudi.openid4vci.IssuedCredential
import eu.europa.ec.eudi.openid4vci.Issuer
import eu.europa.ec.eudi.openid4vci.RefreshToken
import eu.europa.ec.eudi.openid4vci.SdJwtVcCredential
import eu.europa.ec.eudi.openid4vci.SubmissionOutcome
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.Outcome
import eu.europa.ec.eudi.wallet.document.UnsignedDocument
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.crypto.SoftwareAeadCipher
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.IssuanceMetadata
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.IssuanceMetadataStore
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.multipaz.storage.Storage
import org.multipaz.storage.ephemeral.EphemeralStorage
import java.net.URI
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals

class ProcessResponseReissuableTest {

    private val storage = EphemeralStorage()
    private val sealer = DataSealer(SoftwareAeadCipher())
    private val issuedDocument = mockk<IssuedDocument>(relaxed = true) {
        every { id } returns DOCUMENT_ID
        coEvery { setReissuable(any()) } just Runs
    }
    private val unsignedDocument = mockk<UnsignedDocument>(relaxed = true) {
        every { id } returns "unsigned"
        every { format } returns SdJwtVcFormat(VCT)
    }
    private val documentManager = mockk<DocumentManager>(relaxed = true) {
        every { storeIssuedDocument(any(), any()) } returns Outcome.success(issuedDocument)
    }

    @Test
    fun `a document issued with a refresh token is reissuable`() = runBlocking {
        process(refreshToken = "rt")

        assertEquals("rt", storedMetadata()?.refreshToken)
        coVerify(exactly = 1) { issuedDocument.setReissuable(true) }
    }

    @Test
    fun `a document issued without a refresh token is not reissuable`() = runBlocking {
        process(refreshToken = null)

        assertEquals(null, storedMetadata()?.refreshToken)
        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `a document whose issuance metadata cannot be stored is not reissuable`() = runBlocking {
        val failing = mockk<Storage> {
            coEvery { getTable(any()) } throws IllegalStateException("storage closed")
        }

        process(refreshToken = "rt", issuanceMetadataStorage = failing)

        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `a failure to record it does not fail the issuance`() = runBlocking {
        coEvery { issuedDocument.setReissuable(any()) } throws IllegalStateException("storage closed")
        val events = mutableListOf<IssueEvent>()

        process(refreshToken = "rt", listener = { events.add(it) })

        assertEquals(listOf(DOCUMENT_ID), events.filterIsInstance<IssueEvent.DocumentIssued>().map { it.documentId })
        assertEquals(emptyList(), events.filterIsInstance<IssueEvent.DocumentFailed>())
    }

    @Test
    fun `a cancelled recording still reports the document issued`() = runBlocking {
        coEvery { issuedDocument.setReissuable(any()) } throws CancellationException("cancelled")
        val events = mutableListOf<IssueEvent>()

        process(refreshToken = "rt", listener = { events.add(it) })

        assertEquals(listOf(DOCUMENT_ID), events.filterIsInstance<IssueEvent.DocumentIssued>().map { it.documentId })
        coVerify(exactly = 0) { documentManager.deleteDocumentById(any()) }
    }

    @Test
    fun `nothing is recorded when storing the metadata is cancelled`() = runBlocking {
        val cancelling = mockk<Storage> {
            coEvery { getTable(any()) } throws CancellationException("cancelled")
        }
        val events = mutableListOf<IssueEvent>()

        process(refreshToken = "rt", issuanceMetadataStorage = cancelling, listener = { events.add(it) })

        coVerify(exactly = 0) { issuedDocument.setReissuable(any()) }
        assertEquals(listOf(DOCUMENT_ID), events.filterIsInstance<IssueEvent.DocumentIssued>().map { it.documentId })
    }

    @Test
    fun `the document is reported issued only once its metadata and flag are stored`() = runBlocking {
        var recorded: Boolean? = null
        coEvery { issuedDocument.setReissuable(any()) } answers { recorded = firstArg() }
        var seenOnIssued: Pair<String?, Boolean?>? = null

        process(refreshToken = "rt", listener = { event ->
            if (event is IssueEvent.DocumentIssued) {
                seenOnIssued = runBlocking { storedMetadata()?.refreshToken } to recorded
            }
        })

        assertEquals("rt" to true, seenOnIssued)
    }

    private suspend fun process(
        refreshToken: String?,
        issuanceMetadataStorage: Storage = storage,
        listener: OpenId4VciManager.OnResult<IssueEvent> = OpenId4VciManager.OnResult { },
    ) {
        val authorizedRequest = AuthorizedRequest(
            accessToken = AccessToken.DPoP("at", null),
            refreshToken = refreshToken?.let { RefreshToken(it) },
            credentialIdentifiers = emptyMap(),
            timestamp = Instant.ofEpochSecond(1800000000L),
            authorizationServerDpopNonce = null,
            resourceServerDpopNonce = null,
            grant = Grant.AuthorizationCode,
        )
        val offeredDocument = Offer.OfferedDocument(
            offer = mockk(relaxed = true),
            configurationIdentifier = CredentialConfigurationIdentifier(CONFIGURATION_ID),
            configuration = mockk(relaxed = true),
        )
        ProcessResponse(
            documentManager = documentManager,
            deferredContextFactory = mockk(relaxed = true),
            clientAttestationPopKeyId = null,
            listener = listener,
            issuedDocumentIds = mutableListOf(),
            deferredDocumentIds = mutableListOf(),
            authorizedRequest = authorizedRequest,
            issuer = issuer(),
            documentToConfigurationMap = mapOf(unsignedDocument to (offeredDocument to mockk(relaxed = true))),
            dpopKeyAlias = null,
            issuanceMetadataStore = IssuanceMetadataStore(issuanceMetadataStorage, sealer),
            tokenSealer = sealer,
            clientAuthentication = ClientAuthentication.None("client"),
        ).processSubmittedRequest(
            unsignedDocument = unsignedDocument,
            keyAliases = listOf("key"),
            outcome = SubmissionOutcome.Success(
                credentials = listOf(IssuedCredential.string("issued-sd-jwt")),
                notificationId = null,
            ),
        )
    }

    private fun issuer(): Issuer {
        val issuerId = CredentialIssuerId(ISSUER).getOrThrow()
        val configurationId = CredentialConfigurationIdentifier(CONFIGURATION_ID)
        return mockk {
            every { credentialOffer } returns mockk {
                every { credentialIssuerMetadata } returns CredentialIssuerMetadata(
                    credentialIssuerIdentifier = issuerId,
                    credentialEndpoint = CredentialIssuerEndpoint("$ISSUER/credential").getOrThrow(),
                    credentialConfigurationsSupported = mapOf(
                        configurationId to SdJwtVcCredential(credentialMetadata = null, type = VCT),
                    ),
                    issuerInfo = null,
                )
                every { authorizationServerMetadata } returns mockk {
                    every { issuer } returns AuthorizationServerId("https://auth.example.com")
                    every { tokenEndpointURI } returns URI("https://auth.example.com/token")
                }
            }
        }
    }

    private suspend fun storedMetadata(): IssuanceMetadata? =
        IssuanceMetadataStore(storage, sealer).get(DOCUMENT_ID)

    private companion object {
        const val ISSUER = "https://issuer.example.com"
        const val CONFIGURATION_ID = "eu.europa.ec.eudi.pid_vc_sd_jwt"
        const val VCT = "urn:eudi:pid:1"
        const val DOCUMENT_ID = "issued"
    }
}
