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

import eu.europa.ec.eudi.openid4vci.AccessToken
import eu.europa.ec.eudi.openid4vci.AuthorizedRequest
import eu.europa.ec.eudi.openid4vci.AuthorizedTransaction
import eu.europa.ec.eudi.openid4vci.ClientAuthentication
import eu.europa.ec.eudi.openid4vci.CredentialIssuerId
import eu.europa.ec.eudi.openid4vci.DeferredCredentialQueryOutcome
import eu.europa.ec.eudi.openid4vci.DeferredIssuanceContext
import eu.europa.ec.eudi.openid4vci.DeferredIssuerConfig
import eu.europa.ec.eudi.openid4vci.Grant
import eu.europa.ec.eudi.openid4vci.IssuedCredential
import eu.europa.ec.eudi.openid4vci.RefreshToken
import eu.europa.ec.eudi.openid4vci.TransactionId
import eu.europa.ec.eudi.wallet.document.DeferredDocument
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.Outcome
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.crypto.SoftwareAeadCipher
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.IssuanceMetadataStore
import io.mockk.Runs
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import org.multipaz.storage.Storage
import org.multipaz.storage.ephemeral.EphemeralStorage
import java.net.URI
import java.time.Clock
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals

class ProcessDeferredOutcomeReissuableTest {

    private val sealer = DataSealer(SoftwareAeadCipher())
    private val storage = EphemeralStorage()
    private val documentManager = mockk<DocumentManager>(relaxed = true)
    private val issuedDocument = mockk<IssuedDocument> {
        every { id } returns DOCUMENT_ID
        every { name } returns "Test Document"
        every { format } returns SdJwtVcFormat("test.vct")
        coEvery { setReissuable(any()) } just Runs
    }

    init {
        every { documentManager.storeIssuedDocument(any(), any()) } returns Outcome.success(issuedDocument)
    }

    @Test
    fun `a deferred credential issued with a refresh token is reissuable`() = runTest {
        process(refreshToken = "rt")

        assertEquals("rt", IssuanceMetadataStore(storage, sealer).get(DOCUMENT_ID)?.refreshToken)
        coVerify(exactly = 1) { issuedDocument.setReissuable(true) }
    }

    @Test
    fun `a deferred credential issued without a refresh token is not reissuable`() = runTest {
        process(refreshToken = null)

        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `a deferred credential without a metadata store is not reissuable`() = runTest {
        process(refreshToken = "rt", withStore = false)

        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `a deferred credential without its deferred context is not reissuable`() = runTest {
        process(refreshToken = "rt", withContext = false)

        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `a deferred credential whose issuance metadata cannot be stored is not reissuable`() = runTest {
        val failing = mockk<Storage> {
            coEvery { getTable(any()) } throws IllegalStateException("storage closed")
        }

        process(refreshToken = "rt", storage = failing)

        coVerify(exactly = 1) { issuedDocument.setReissuable(false) }
    }

    @Test
    fun `nothing is recorded when storing the deferred metadata is cancelled`() = runTest {
        val cancelling = mockk<Storage> {
            coEvery { getTable(any()) } throws CancellationException("cancelled")
        }

        val results = process(refreshToken = "rt", storage = cancelling)

        coVerify(exactly = 0) { issuedDocument.setReissuable(any()) }
        assertEquals(listOf(DOCUMENT_ID), results.map { (it as DeferredIssueResult.DocumentIssued).document.id })
    }

    @Test
    fun `the deferred document is reported issued only once its metadata and flag are stored`() = runTest {
        var recorded: Boolean? = null
        coEvery { issuedDocument.setReissuable(any()) } answers { recorded = firstArg() }
        var recordedOnIssued: Boolean? = null

        val results = process(refreshToken = "rt") { recordedOnIssued = recorded }

        assertEquals(listOf(DOCUMENT_ID), results.map { (it as DeferredIssueResult.DocumentIssued).document.id })
        assertEquals(true, recordedOnIssued)
    }

    @Test
    fun `a deferred credential is reported issued even when recording the flag is cancelled`() = runTest {
        coEvery { issuedDocument.setReissuable(any()) } throws CancellationException("cancelled")

        val results = process(refreshToken = "rt")

        assertEquals(listOf(DOCUMENT_ID), results.map { (it as DeferredIssueResult.DocumentIssued).document.id })
        coVerify(exactly = 0) { documentManager.deleteDocumentById(any()) }
    }

    private suspend fun process(
        refreshToken: String?,
        withStore: Boolean = true,
        withContext: Boolean = true,
        storage: Storage = this.storage,
        onResult: () -> Unit = {},
    ): List<DeferredIssueResult> {
        val authorizedRequest = AuthorizedRequest(
            accessToken = AccessToken.Bearer("at", null),
            refreshToken = refreshToken?.let { RefreshToken(it) },
            credentialIdentifiers = emptyMap(),
            timestamp = Instant.ofEpochSecond(1800000000L),
            authorizationServerDpopNonce = null,
            resourceServerDpopNonce = null,
            grant = Grant.AuthorizationCode,
        )
        val issuanceContext = DeferredIssuanceContext(
            config = DeferredIssuerConfig(
                credentialIssuerId = CredentialIssuerId("https://issuer.example.com").getOrThrow(),
                clientAuthentication = ClientAuthentication.None("wallet-client"),
                deferredEndpoint = URI("https://issuer.example.com/deferred").toURL(),
                authorizationServerId = URI("https://auth.example.com").toURL(),
                challengeEndpoint = null,
                tokenEndpoint = URI("https://auth.example.com/token").toURL(),
                requestEncryptionSpec = null,
                responseEncryptionParams = null,
                dPoPConfig = null,
                clock = Clock.systemUTC(),
            ),
            authorizedTransaction = AuthorizedTransaction(authorizedRequest, TransactionId("transaction-1")),
        )
        val deferredContext = DeferredContext(
            issuanceContext = issuanceContext,
            keyAliases = listOf("key-alias-1"),
            clientAttestationPopKeyId = null,
            dPoPKeyAlias = null,
            credentialConfigurationIdentifier = "pid",
            credentialEndpoint = "https://issuer.example.com/credential",
        )
        val outcome = mockk<DeferredCredentialQueryOutcome.Issued> {
            every { credentials } returns listOf(IssuedCredential.string("credential"))
        }
        val results = mutableListOf<DeferredIssueResult>()
        ProcessDeferredOutcome(
            documentManager = documentManager,
            callback = { results.add(it); onResult() },
            deferredContext = deferredContext.takeIf { withContext },
            tokenSealer = sealer,
            issuanceMetadataStore = if (withStore) IssuanceMetadataStore(storage, sealer) else null,
        ).process(mockk<DeferredDocument>(relaxed = true), listOf("key-alias-1"), outcome)
        return results
    }

    private companion object {
        const val DOCUMENT_ID = "doc-id"
    }
}
