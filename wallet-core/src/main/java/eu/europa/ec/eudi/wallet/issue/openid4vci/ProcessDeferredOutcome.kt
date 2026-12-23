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

package eu.europa.ec.eudi.wallet.issue.openid4vci

import eu.europa.ec.eudi.openid4vci.AccessToken
import eu.europa.ec.eudi.openid4vci.DeferredCredentialQueryOutcome
import eu.europa.ec.eudi.wallet.document.DeferredDocument
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Companion.TAG
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.IssuanceMetadata
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceFormatMismatchException
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.recordReissuable
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.IssuanceMetadataStore
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.deferredContextWriteLock
import eu.europa.ec.eudi.wallet.logging.Logger
import eu.europa.ec.eudi.wallet.registration.structuredIdentifier
import eu.europa.ec.eudi.wallet.transactionLogging.producers.interactingPartyName
import eu.europa.ec.eudi.wallet.trust.IssuerTrustConfig
import eu.europa.ec.eudi.wallet.trust.evaluateIssuerTrust
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.withLock

internal class ProcessDeferredOutcome(
    val documentManager: DocumentManager,
    val callback: OpenId4VciManager.OnResult<DeferredIssueResult>,
    val deferredContext: DeferredContext?,
    val tokenSealer: DataSealer,
    val logger: Logger? = null,
    val issuanceMetadataStore: IssuanceMetadataStore? = null,
    val issuerTrustConfig: IssuerTrustConfig? = null
) {

    suspend fun process(
        deferredDocument: DeferredDocument,
        keyAliases: List<String>,
        outcome: DeferredCredentialQueryOutcome,
    ) {
        try {
            when (outcome) {
                is DeferredCredentialQueryOutcome.Errored -> {
                    callback(
                        DeferredIssueResult.DocumentFailed(
                            document = deferredDocument,
                            cause = IllegalStateException(outcome.error)
                        )
                    )
                }

                is DeferredCredentialQueryOutcome.IssuancePending -> {
                    deferredContext?.let { ctx ->
                        val contextToStore = ctx.toBytes(deferredDocument.id, tokenSealer)
                        deferredContextWriteLock.withLock {
                            documentManager.storeDeferredDocument(deferredDocument, contextToStore)
                        }.kotlinResult.onSuccess { document ->
                                callback(DeferredIssueResult.DocumentNotReady(document, outcome.interval))
                            }.onFailure { error ->
                                documentManager.deleteDocumentById(deferredDocument.id)
                                callback(
                                    DeferredIssueResult.DocumentFailed(
                                        document = deferredDocument,
                                        cause = error
                                    )
                                )
                            }
                    } ?: callback(
                        DeferredIssueResult.DocumentNotReady(deferredDocument, outcome.interval)
                    )
                }

                is DeferredCredentialQueryOutcome.Issued -> {
                    // A deferred re-issuance started before reissueDocument checked the format
                    // of the document is checked here, before the document is replaced
                    deferredContext?.replacesDocumentId
                        ?.let { documentManager.getDocumentById(it)?.format }
                        ?.let { documentFormat ->
                            if (documentFormat != deferredDocument.format) {
                                throw ReissuanceFormatMismatchException(documentFormat, deferredDocument.format)
                            }
                        }
                    val credentials = outcome.credentials.map { it.credential }.zip(keyAliases)
                    val trustResult = evaluateIssuerTrust(
                        issuerTrustConfig = issuerTrustConfig,
                        document = deferredDocument,
                        credentials = credentials.map { it.first },
                        logger = logger,
                    )
                    documentManager.storeIssuedDocument(deferredDocument, credentials) {
                        logger?.d(TAG, message = it)
                    }.onSuccess { document ->
                        // If this deferred credential replaces an old document (deferred re-issuance),
                        // delete the old document now that the new one is successfully issued.
                        deferredContext?.replacesDocumentId?.let { oldDocId ->
                            documentManager.deleteDocumentById(oldDocId)
                            logger?.d(TAG, "Deleted old document $oldDocId after deferred re-issuance")
                        }

                        // Store issuance metadata so the new document can be re-issued later
                        val reissuable = if (deferredContext == null) false
                        else storeIssuanceMetadata(document.id, deferredContext, keyAliases)
                        document.recordReissuable(reissuable, logger)

                        callback(DeferredIssueResult.DocumentIssued(document, trustResult))
                    }.onFailure { error ->
                        documentManager.deleteDocumentById(deferredDocument.id)
                        callback(
                            DeferredIssueResult.DocumentFailed(
                                document = deferredDocument,
                                cause = error
                            )
                        )
                    }
                }
            }
        } catch (e: Throwable) {
            callback(DeferredIssueResult.DocumentFailed(deferredDocument, e))
        }
    }

    private suspend fun storeIssuanceMetadata(
        documentId: String,
        deferredContext: DeferredContext,
        keyAliases: List<String>,
    ): Boolean? {
        val store = issuanceMetadataStore ?: return false
        val credentialConfigId = deferredContext.credentialConfigurationIdentifier ?: return false
        val credentialEndpoint = deferredContext.credentialEndpoint ?: return false

        return runCatching {
            val ctx = deferredContext.issuanceContext
            val cfg = ctx.config
            val tx = ctx.authorizedTransaction

            val issuanceMetadata = IssuanceMetadata(
                credentialIssuerId = cfg.credentialIssuerId.toString(),
                credentialConfigurationIdentifier = credentialConfigId,
                credentialEndpoint = credentialEndpoint,
                tokenEndpoint = cfg.tokenEndpoint.toString(),
                authorizationServerId = cfg.authorizationServerId.toString(),
                challengeEndpoint = cfg.challengeEndpoint?.toString(),
                clientId = cfg.clientAuthentication.id,
                clientAttestationJwt = null,
                clientAttestationPopKeyId = deferredContext.clientAttestationPopKeyId,
                popKeyAliases = keyAliases,
                dPoPKeyAlias = deferredContext.dPoPKeyAlias,
                accessToken = tx.authorizedRequest.accessToken.accessToken,
                accessTokenType = when (tx.authorizedRequest.accessToken) {
                    is AccessToken.DPoP -> "DPoP"
                    is AccessToken.Bearer -> "Bearer"
                },
                refreshToken = tx.authorizedRequest.refreshToken?.refreshToken,
                tokenTimestamp = tx.authorizedRequest.timestamp.epochSecond,
                grantType = if (tx.authorizedRequest.grant::class.simpleName == "PreAuthorizedCodeGrant") {
                    "pre-authorized_code"
                } else {
                    "authorization_code"
                },
                issuerIdentifier = deferredContext.interactingParty
                    ?.toRegistrationCertificate()
                    ?.structuredIdentifier(),
                issuerName = deferredContext.interactingParty
                    ?.toRegistrationCertificate()
                    ?.interactingPartyName()
            )

            store.insert(documentId, issuanceMetadata)

            logger?.d(TAG, "Stored issuance metadata for deferred document $documentId")
            tx.authorizedRequest.refreshToken != null
        }.onFailure { error ->
            logger?.log(
                Logger.Record(
                    level = Logger.Companion.LEVEL_ERROR,
                    message = "Failed to store issuance metadata for deferred document $documentId: ${error.message}",
                    sourceClassName = "ProcessDeferredOutcome",
                    sourceMethod = "storeIssuanceMetadata",
                    thrown = error
                )
            )
        }.getOrElse { if (it is CancellationException) null else false }
    }
}