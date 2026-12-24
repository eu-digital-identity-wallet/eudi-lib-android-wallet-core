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
import eu.europa.ec.eudi.openid4vci.ClientAuthentication
import eu.europa.ec.eudi.openid4vci.CredentialIssuanceError
import eu.europa.ec.eudi.openid4vci.Grant
import eu.europa.ec.eudi.openid4vci.SubmissionOutcome
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.UnsignedDocument
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.runBlocking
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

class ProcessResponseFailedTest {

    private val unsignedDocument = mockk<UnsignedDocument>(relaxed = true) {
        every { id } returns DOCUMENT_ID
    }
    private val documentManager = mockk<DocumentManager>(relaxed = true)

    @Test
    fun `a refused credential request reports the issuer's error`() = runBlocking {
        val denied = CredentialIssuanceError.IssuanceRequestFailed(
            error = "credential_request_denied",
            errorDescription = "Could not get driver license from register",
        )
        val events = mutableListOf<IssueEvent>()

        processFailed(denied) { events.add(it) }

        val failed = events.filterIsInstance<IssueEvent.DocumentFailed>().single()
        assertSame(denied, failed.cause)
        assertEquals(DOCUMENT_ID, failed.documentId)
        verify(exactly = 1) { documentManager.deleteDocumentById(DOCUMENT_ID) }
    }

    private suspend fun processFailed(
        error: CredentialIssuanceError,
        listener: OpenId4VciManager.OnResult<IssueEvent>,
    ) {
        val authorizedRequest = AuthorizedRequest(
            accessToken = AccessToken.DPoP("at", null),
            refreshToken = null,
            credentialIdentifiers = emptyMap(),
            timestamp = Instant.ofEpochSecond(1800000000L),
            authorizationServerDpopNonce = null,
            resourceServerDpopNonce = null,
            grant = Grant.AuthorizationCode,
        )
        ProcessResponse(
            documentManager = documentManager,
            deferredContextFactory = mockk(relaxed = true),
            clientAttestationPopKeyId = null,
            listener = listener,
            issuedDocumentIds = mutableListOf(),
            deferredDocumentIds = mutableListOf(),
            authorizedRequest = authorizedRequest,
            issuer = mockk(relaxed = true),
            documentToConfigurationMap = emptyMap(),
            dpopKeyAlias = null,
            issuanceMetadataStore = mockk(relaxed = true),
            tokenSealer = mockk(relaxed = true),
            clientAuthentication = ClientAuthentication.None("client"),
        ).processSubmittedRequest(
            unsignedDocument = unsignedDocument,
            keyAliases = listOf("key"),
            outcome = SubmissionOutcome.Failed(error),
        )
    }

    private companion object {
        const val DOCUMENT_ID = "unsigned"
    }
}
