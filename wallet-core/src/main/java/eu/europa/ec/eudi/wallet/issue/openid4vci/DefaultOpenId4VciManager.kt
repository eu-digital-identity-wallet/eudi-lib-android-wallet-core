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

import android.content.Context
import android.net.Uri
import androidx.core.net.toUri
import eu.europa.ec.eudi.openid4vci.CredentialConfigurationIdentifier
import eu.europa.ec.eudi.openid4vci.CredentialIdentifier
import eu.europa.ec.eudi.openid4vci.CredentialIssuanceError
import eu.europa.ec.eudi.openid4vci.CredentialIssuerId
import eu.europa.ec.eudi.openid4vci.CredentialIssuerMetadata
import eu.europa.ec.eudi.openid4vci.CredentialIssuerMetadataResolver
import eu.europa.ec.eudi.openid4vci.DeferredIssuer
import eu.europa.ec.eudi.openid4vci.IssuanceRequestPayload
import eu.europa.ec.eudi.openid4vci.Issuer
import eu.europa.ec.eudi.openid4vci.IssuerMetadataPolicy
import eu.europa.ec.eudi.openid4vci.SubmissionOutcome
import eu.europa.ec.eudi.wallet.document.DeferredDocument
import eu.europa.ec.eudi.wallet.document.DocumentId
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.UnsignedDocument
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.internal.crypto.AeadCipher
import eu.europa.ec.eudi.wallet.internal.crypto.AndroidKeystoreAeadCipher
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.crypto.SealedDataUnreadableException
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.internal.e
import eu.europa.ec.eudi.wallet.internal.mainExecutor
import eu.europa.ec.eudi.wallet.internal.wrappedWithContentNegotiation
import eu.europa.ec.eudi.wallet.internal.wrappedWithLogging
import eu.europa.ec.eudi.wallet.issue.openid4vci.IssueEvent.Companion.failure
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Companion.TAG
import eu.europa.ec.eudi.wallet.issue.openid4vci.dpop.DPopConfig
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceAuthorizationException
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceFormatMismatchException
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceIssuer
import eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.tokenRefreshLock
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.IssuanceMetadataStore
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.TOKEN_KEY_ALIAS
import eu.europa.ec.eudi.wallet.issue.openid4vci.tokens.deferredContextWriteLock
import eu.europa.ec.eudi.wallet.logging.Logger
import eu.europa.ec.eudi.wallet.provider.WalletAttestationsProvider
import eu.europa.ec.eudi.wallet.provider.WalletKeyManager
import eu.europa.ec.eudi.wallet.registration.RegistrationCertificateResult
import eu.europa.ec.eudi.wallet.registration.RegistrationFailureReason
import eu.europa.ec.eudi.wallet.registration.issuer.IssuerRegistrationResolver
import eu.europa.ec.eudi.wallet.trust.IssuerTrustConfig
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json
import org.multipaz.storage.Storage
import org.multipaz.storage.android.AndroidStorage
import java.io.File
import java.util.concurrent.CancellationException
import java.util.concurrent.Executor

/**
 * Default implementation of [OpenId4VciManager].
 * @property config the configuration
 *
 * @constructor Creates a default OpenId4VCI manager.
 * @param context The context.
 * @param documentManager The document manager.
 * @param config The configuration.
 * @see OpenId4VciManager
 */
internal class DefaultOpenId4VciManager(
    private val context: Context,
    private val documentManager: DocumentManager,
    private val walletProvider: WalletAttestationsProvider? = null,
    private val walletAttestationKeyManager: WalletKeyManager,
    var config: OpenId4VciManager.Config,
    var logger: Logger? = null,
    var ktorHttpClientFactory: (() -> HttpClient)? = null,
    val issuerTrustConfig: IssuerTrustConfig? = null,
    val issuerRegistrationEnabled: Boolean = false,
    val issuerRegistration: IssuerRegistrationResolver? = null,
    tokenCipher: AeadCipher = AndroidKeystoreAeadCipher(TOKEN_KEY_ALIAS),
) : OpenId4VciManager {

    internal val httpClientFactory
        get() = (ktorHttpClientFactory ?: DefaultHttpClientFactory)
            .wrappedWithLogging(logger)
            .wrappedWithContentNegotiation()

    private val issuerMetadataPolicy: IssuerMetadataPolicy
        get() = issuerTrustConfig?.issuerMetadataPolicy ?: IssuerMetadataPolicy.IgnoreSigned

    private val offerResolver: OfferResolver by lazy {
        OfferResolver(config, httpClientFactory, issuerMetadataPolicy)
    }
    internal val issuerCreator: IssuerCreator by lazy {
        IssuerCreator(
            context,
            config,
            httpClientFactory,
            walletProvider,
            walletAttestationKeyManager,
            logger,
            issuerMetadataPolicy,
            issuerRegistrationEnabled,
            issuerRegistration
        )
    }
    internal val issuerAuthorization: IssuerAuthorization by lazy {
        val handler = config.authorizationHandler ?: BrowserAuthorizationHandler(context, logger)
        IssuerAuthorization(handler, logger)
    }

    /**
     * Storage for issuance metadata.
     * If not configured in [config], uses a default AndroidStorage with a separate database file.
     */
    private val issuanceMetadataStorage: Storage by lazy {
        config.issuanceMetadataStorage ?: run {
            val storagePath = File(
                context.noBackupFilesDir,
                "issuance_metadata.db"
            ).absolutePath
            AndroidStorage(storagePath)
        }
    }

    /** Encrypts and decrypts the tokens stored for re-issuance and deferred issuance. */
    private val tokenSealer = DataSealer(tokenCipher)

    private val issuanceMetadataStore: IssuanceMetadataStore by lazy {
        IssuanceMetadataStore(issuanceMetadataStorage, tokenSealer, logger)
    }

    override suspend fun getIssuerMetadata(issuerUrl: String): Result<CredentialIssuerMetadata> {
        return CredentialIssuerId(issuerUrl).mapCatching {
            CredentialIssuerMetadataResolver(httpClientFactory()).resolve(
                issuer = it,
                policy = issuerMetadataPolicy
            ).getOrThrow()
        }
    }

    @Deprecated("Use issueDocumentByConfigurationIdentifiers that accepts a list of identifiers")
    override fun issueDocumentByConfigurationIdentifier(
        issuerUrl: String,
        credentialConfigurationId: String,
        txCode: String?,
        executor: Executor?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent
    ) {
        issueDocumentByConfigurationIdentifiers(
            issuerUrl,
            listOf(credentialConfigurationId),
            txCode,
            executor,
            onIssueEvent = onIssueEvent
        )
    }

    override fun issueDocumentByConfigurationIdentifiers(
        issuerUrl: String,
        credentialConfigurationIds: List<String>,
        txCode: String?,
        executor: Executor?,
        additionalAuthorizationParameters: Map<String, String>?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent,
    ) {
        launch(executor, onIssueEvent) { coroutineScope, listener ->
            try {
                issuanceMetadataStore.encryptLegacyRecords()
                val (issuer, issuerRegistration, clientAttestationPopKeyId) = issuerCreator.createIssuer(
                    issuerUrl,
                    credentialConfigurationIds.map { id -> CredentialConfigurationIdentifier(id) }
                )
                val offer = Offer(issuer.credentialOffer, issuerRegistration)
                doIssue(
                    issuer,
                    offer,
                    txCode,
                    listener,
                    userTriggered = true,
                    clientAttestationPopKeyId,
                    additionalAuthorizationParameters,
                )
            } catch (e: Throwable) {
                listener(failure(e))
                coroutineScope.cancel("issueDocumentByConfigurationIdentifier failed", e)
            }
        }
    }

    override fun issueDocumentByFormat(
        issuerUrl: String,
        format: DocumentFormat,
        txCode: String?,
        executor: Executor?,
        additionalAuthorizationParameters: Map<String, String>?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent,
    ) {
        launch(executor, onIssueEvent) { coroutineScope, listener ->
            try {
                issuanceMetadataStore.encryptLegacyRecords()
                val (issuer, issuerRegistration, clientAttestationPopKeyId) = issuerCreator.createIssuer(
                    issuerUrl,
                    format
                )
                val offer = Offer(issuer.credentialOffer, issuerRegistration)
                doIssue(
                    issuer,
                    offer,
                    txCode,
                    listener,
                    userTriggered = true,
                    clientAttestationPopKeyId,
                    additionalAuthorizationParameters,
                )
            } catch (e: Throwable) {
                listener(failure(e))
                coroutineScope.cancel("issueDocumentByDocType failed", e)
            }
        }
    }

    @Deprecated("Use issueDocumentByConfigurationIdentifiers or issueDocumentByFormat instead")
    override fun issueDocumentByDocType(
        issuerUrl: String,
        docType: String,
        txCode: String?,
        executor: Executor?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent,
    ) {
        issueDocumentByFormat(
            issuerUrl = issuerUrl,
            format = MsoMdocFormat(
                docType = docType
            ),
            txCode = txCode,
            executor = executor,
            onIssueEvent = onIssueEvent
        )
    }

    override fun issueDocumentByOffer(
        offer: Offer,
        txCode: String?,
        executor: Executor?,
        additionalAuthorizationParameters: Map<String, String>?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent,
    ) {
        launch(executor, onIssueEvent) { coroutineScope, listener ->
            try {
                issuanceMetadataStore.encryptLegacyRecords()
                val (issuer, issuerRegistration, clientAttestationPopKeyId) = issuerCreator.createIssuer(
                    offer
                )
                doIssue(
                    issuer,
                    offer.copy(issuerRegistration = issuerRegistration),
                    txCode,
                    listener,
                    userTriggered = false,
                    clientAttestationPopKeyId,
                    additionalAuthorizationParameters,
                )
            } catch (e: Throwable) {
                listener(failure(e))
                coroutineScope.cancel("issueDocumentByOffer failed", e)
            }
        }
    }

    override fun issueDocumentByOfferUri(
        offerUri: String,
        txCode: String?,
        executor: Executor?,
        additionalAuthorizationParameters: Map<String, String>?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent,
    ) {
        launch(executor, onIssueEvent) { coroutineScope, listener ->
            try {
                issuanceMetadataStore.encryptLegacyRecords()
                val offer = offerResolver.resolve(offerUri).getOrThrow()
                val (issuer, issuerRegistration, clientAttestationPopKeyId) = issuerCreator.createIssuer(
                    offer
                )
                doIssue(
                    issuer,
                    offer.copy(issuerRegistration = issuerRegistration),
                    txCode,
                    listener,
                    userTriggered = false,
                    clientAttestationPopKeyId,
                    additionalAuthorizationParameters,
                )
            } catch (e: Throwable) {
                listener(failure(e))
                coroutineScope.cancel("issueDocumentByOfferUri failed", e)
            }
        }
    }

    override fun issueDeferredDocument(
        deferredDocument: DeferredDocument,
        executor: Executor?,
        onIssueResult: OpenId4VciManager.OnDeferredIssueResult,
    ) {
        launch(executor, onIssueResult) { coroutineScope, callback ->
            var storedDocument = deferredDocument
            try {
                issuanceMetadataStore.encryptLegacyRecords()

                // Resolve DPopConfig so DeferredContext can recreate the DPoP signer
                val resolvedDpopConfig = when (val cfg = config.dpopConfig) {
                    DPopConfig.Disabled -> null
                    DPopConfig.Default -> DPopConfig.Default.make(context)
                    is DPopConfig.Custom -> cfg
                }

                val deferredContext = DeferredContext.fromBytes(
                    deferredDocument.relatedData,
                    documentId = deferredDocument.id,
                    tokenSealer = tokenSealer,
                    walletKeyManager = walletAttestationKeyManager,
                    walletInstanceAttestationProvider = walletProvider,
                    dpopConfig = resolvedDpopConfig,
                    logger = logger,
                )
                if (DeferredContext.isStoredInPlainText(deferredDocument.relatedData)) {
                    storedDocument = storeEncrypted(deferredDocument, deferredContext)
                }
                val clientAttestationPopKeyId = deferredContext.clientAttestationPopKeyId
                when {
                    deferredContext.issuanceContext.hasExpired -> callback(
                        DeferredIssueResult.DocumentExpired(storedDocument)
                    )

                    else -> {
                        // The query may refresh and rotate the tokens, so it is sent only when the
                        // context can be stored again
                        deferredContext.toBytes(deferredDocument.id, tokenSealer)
                        val (ctx, outcome) = DeferredIssuer.queryForDeferredCredential(
                            ctx = deferredContext.issuanceContext,
                            httpClient = httpClientFactory(),
                            responseEncryptionKey = null // TODO handle encrypted responses
                        ).getOrThrow()

                        ProcessDeferredOutcome(
                            documentManager = documentManager,
                            callback = callback,
                            tokenSealer = tokenSealer,
                            deferredContext = ctx?.let {
                                DeferredContext(
                                    issuanceContext = it,
                                    keyAliases = deferredContext.keyAliases,
                                    clientAttestationPopKeyId = clientAttestationPopKeyId,
                                    dPoPKeyAlias = deferredContext.dPoPKeyAlias,
                                    credentialConfigurationIdentifier = deferredContext.credentialConfigurationIdentifier,
                                    credentialEndpoint = deferredContext.credentialEndpoint,
                                    replacesDocumentId = deferredContext.replacesDocumentId,
                                    interactingParty = deferredContext.interactingParty,
                                )
                            } ?: deferredContext,
                            logger = logger,
                            issuerTrustConfig = issuerTrustConfig,
                            issuanceMetadataStore = issuanceMetadataStore
                        ).process(storedDocument, deferredContext.keyAliases, outcome)
                    }
                }
            } catch (e: Throwable) {
                callback(DeferredIssueResult.DocumentFailed(storedDocument, e))
                coroutineScope.cancel("issueDeferredDocument failed", e)
            }
        }

    }

    override fun resolveDocumentOffer(
        offerUri: String,
        executor: Executor?,
        onResolvedOffer: OpenId4VciManager.OnResolvedOffer,
    ) {
        launch(executor, onResolvedOffer) { coroutineScope, callback ->
            try {
                val offer = offerResolver.resolve(offerUri, useCache = false).getOrThrow()
                    .withIssuerRegistration()
                callback(OfferResult.Success(offer))
                coroutineScope.cancel("resolveDocumentOffer succeeded")
            } catch (e: Throwable) {
                callback(OfferResult.Failure(e))
                coroutineScope.cancel("resolveDocumentOffer failed", e)
            }
        }
    }

    /**
     * Evaluates the credential issuer's registration certificate for this offer and returns a copy
     * carrying the outcome; the outcome is null when issuer registration validation is disabled, signed
     * issuer metadata is not required, or the evaluation could not be performed.
     */
    private suspend fun Offer.withIssuerRegistration(): Offer =
        copy(
            issuerRegistration = evaluateIssuerRegistration(
                metadata = issuerMetadata,
                configurationIds = credentialOffer.credentialConfigurationIdentifiers,
            ).getOrNull()
        )

    /**
     * Authenticates and evaluates the credential issuer's registration certificate for the given
     * metadata and offered configurations. A success carries the validation verdict, or
     * [RegistrationFailureReason.CERTIFICATE_ABSENT] when the issuer published no registration
     * certificate; a failure means no validation applied — signed issuer metadata is not required or
     * no resolver is available — or carries the underlying error when the resolution itself failed.
     */
    private suspend fun evaluateIssuerRegistration(
        metadata: CredentialIssuerMetadata,
        configurationIds: List<CredentialConfigurationIdentifier>,
    ): Result<RegistrationCertificateResult> {
        if (issuerMetadataPolicy !is IssuerMetadataPolicy.RequireSigned) {
            return Result.failure(IllegalStateException("issuer registration validation not applicable: signed issuer metadata is not required"))
        }
        val resolver = issuerRegistration
            ?: return Result.failure(IllegalStateException("issuer registration validation not applicable: no registration resolver configured"))
        return runCatching {
            resolver.resolve(metadata = metadata, offeredConfigurationIds = configurationIds)
        }.fold(
            onSuccess = { result ->
                Result.success(
                    result ?: RegistrationCertificateResult.Failed(
                        RegistrationFailureReason.CERTIFICATE_ABSENT
                    )
                )
            },
            onFailure = { error ->
                logger?.e(TAG, "issuer registration resolution failed", error)
                Result.failure(error)
            },
        )
    }

    override suspend fun resolveIssuerRegistration(
        issuerUrl: String,
        credentialConfigurationIds: List<String>
    ): Result<RegistrationCertificateResult> =
        getIssuerMetadata(issuerUrl).fold(
            onSuccess = { metadata ->
                evaluateIssuerRegistration(
                    metadata = metadata,
                    configurationIds = credentialConfigurationIds.map {
                        CredentialConfigurationIdentifier(
                            it
                        )
                    },
                )
            },
            onFailure = { error ->
                logger?.e(TAG, "issuer metadata resolution failed", error)
                Result.failure(error)
            },
        )

    override suspend fun resolveIssuerRegistration(documentId: DocumentId): Result<RegistrationCertificateResult> {
        val issuanceMetadata = issuanceMetadataStore.getWithoutTokens(documentId)
            ?: return Result.failure(IllegalStateException("No issuance metadata stored for document $documentId"))
        return resolveIssuerRegistration(
            issuerUrl = issuanceMetadata.credentialIssuerId,
            credentialConfigurationIds = listOf(issuanceMetadata.credentialConfigurationIdentifier),
        )
    }

    override fun resumeWithAuthorization(uri: Uri) = issuerAuthorization.resumeFromUri(uri)

    override fun resumeWithAuthorization(uri: String) {
        resumeWithAuthorization(uri.toUri())
    }

    override fun reissueDocument(
        documentId: DocumentId,
        allowAuthorizationFallback: Boolean,
        executor: Executor?,
        onIssueEvent: OpenId4VciManager.OnIssueEvent
    ) {
        launch(executor, onIssueEvent) { coroutineScope, listener ->
            try {
                issuanceMetadataStore.encryptLegacyRecords()

                //  Load issuance metadata from storage; the tokens are read below, under tokenRefreshLock
                val issuanceMetadata = issuanceMetadataStore.getWithoutTokens(documentId)
                    ?: throw IllegalStateException("No issuance metadata found for document $documentId")

                logger?.d(
                    TAG,
                    "Loaded issuanceMetadata: credentialIssuerId=${issuanceMetadata.credentialIssuerId}"
                )

                val documentFormat = documentManager.getDocumentById(documentId)?.format
                    ?: throw IllegalStateException("Document $documentId not found")

                //  Create Issuer using IssuerCreator (resolves issuer metadata)
                //  Pass existing DPoP key alias so the same key is reused
                //  (access token is bound to original key's thumbprint), and the client attestation key,
                //  which the refresh token is bound to
                val (issuer, issuerRegistration, clientAttestationPopKeyId) = issuerCreator.createIssuer(
                    issuanceMetadata.credentialIssuerId,
                    listOf(CredentialConfigurationIdentifier(issuanceMetadata.credentialConfigurationIdentifier)),
                    existingDpopKeyAlias = issuanceMetadata.dPoPKeyAlias,
                    existingClientAttestationKey = issuanceMetadata.clientAttestationPopKeyId?.let { alias ->
                        issuanceMetadata.authorizationServerId?.let {
                            StoredClientAttestationKey(
                                alias,
                                it
                            )
                        }
                    },
                )

                val offer = Offer(issuer.credentialOffer, issuerRegistration)

                //  The credential configuration must still have the format of the document, with
                //  the same docType or vct. This is checked before the tokens are refreshed, the
                //  document keys are created and the credential is requested.
                val configurationFormat = offer.offeredDocuments.single().documentFormat
                if (configurationFormat != documentFormat) {
                    throw ReissuanceFormatMismatchException(documentFormat, configurationFormat)
                }

                //  Refresh the access token using the stored refresh token.
                //  Only fall back to full OAuth authorization on 400 invalid_grant
                //  (RFC 6749 §5.2: refresh token expired/revoked). Server errors (5xx),
                //  network failures, and other OAuth error codes are re-thrown — falling
                //  back to authorization would hit the same broken server or mask
                //  configuration errors.
                //
                //  The tokens are read, refreshed and stored under tokenRefreshLock, and stored
                //  before anything else can fail: documents issued together share the refresh
                //  token, and a rotated one must replace the old one in all of them. They are read
                //  under the lock because another re-issuance may have rotated them.
                //
                //  Stored tokens that can never be decrypted are handled as an expired refresh token;
                //  any other failure to read them is thrown.
                val refreshResult = tokenRefreshLock.withLock {
                    runCatching {
                        val metadataWithLatestTokens = issuanceMetadataStore.get(documentId)
                            ?: throw IllegalStateException("No issuance metadata found for document $documentId")
                        // The issuer was created from the record read before the lock, so the record read
                        // under the lock must name the same issuer, credential configuration, DPoP key,
                        // client attestation key and authorization server
                        check(
                            metadataWithLatestTokens.credentialIssuerId == issuanceMetadata.credentialIssuerId &&
                                    metadataWithLatestTokens.credentialConfigurationIdentifier ==
                                    issuanceMetadata.credentialConfigurationIdentifier &&
                                    metadataWithLatestTokens.dPoPKeyAlias == issuanceMetadata.dPoPKeyAlias &&
                                    metadataWithLatestTokens.clientAttestationPopKeyId ==
                                    issuanceMetadata.clientAttestationPopKeyId &&
                                    metadataWithLatestTokens.authorizationServerId == issuanceMetadata.authorizationServerId
                        ) {
                            "The issuance metadata of document $documentId changed during its re-issuance"
                        }
                        issuanceMetadataStore.checkTokensCanBeStored(
                            documentId,
                            metadataWithLatestTokens
                        )
                        val refreshedRequest = with(issuer) {
                            ReissuanceIssuer().reconstructAuthorizedRequest(metadataWithLatestTokens)
                                .refresh().getOrThrow()
                        }
                        metadataWithLatestTokens.refreshToken?.let { oldRefreshToken ->
                            runCatching {
                                issuanceMetadataStore.storeRefreshedTokens(
                                    oldRefreshToken,
                                    refreshedRequest,
                                    recordReadBeforeRefresh = documentId to metadataWithLatestTokens,
                                ) { failedId, error ->
                                    logger?.e(
                                        TAG,
                                        "Failed to store refreshed tokens for document $failedId",
                                        error
                                    )
                                }
                            }
                                .onSuccess {
                                    logger?.d(
                                        TAG,
                                        "Stored refreshed tokens for documents $it"
                                    )
                                }
                                .onFailure {
                                    logger?.e(
                                        TAG,
                                        "Failed to store refreshed tokens",
                                        it
                                    )
                                }
                        }
                        refreshedRequest
                    }
                }
                val updatedAuthorizedRequest = refreshResult.getOrElse { e ->
                    val isInvalidGrant = e is CredentialIssuanceError.AccessTokenRequestFailed
                            && e.error == "invalid_grant"
                    val tokensUnreadable = e is SealedDataUnreadableException
                    if (!isInvalidGrant && !tokensUnreadable) throw e
                    val reason =
                        if (tokensUnreadable) "stored tokens cannot be read" else "refresh token expired"
                    if (!allowAuthorizationFallback) {
                        throw ReissuanceAuthorizationException(
                            "Re-issuance of document $documentId requires user authorization ($reason)",
                            cause = e
                        )
                    }
                    logger?.d(
                        TAG,
                        "Re-issuance of $documentId falls back to full authorization ($reason)"
                    )
                    issuerAuthorization.authorize(issuer, null)
                }

                //  Resolve issuance request payloads based on credential identifiers
                //  from the token response (one IdentifierBased payload per credential
                //  identifier, or one ConfigurationBased payload when none are present).
                val issuancePayloads = resolveIssuanceRequestPayloads(
                    offer,
                    updatedAuthorizedRequest.credentialIdentifiers
                )

                //  Create a new UnsignedDocument (fresh keys) via DocumentCreator
                //    This fires IssueEvent.DocumentRequiresCreateSettings.MandatoryReusePolicy
                //    or IssueEvent.DocumentRequiresCreateSettings.OptionalReusePolicy so the app
                //    can provide the required settings (secure area, key settings, etc.)
                val documentCreator = DocumentCreator(
                    documentManager = documentManager,
                    listener = listener,
                    supportedPolicies = config.supportedCredentialReusePolicies,
                    logger = logger
                )
                val requestMap = documentCreator.createDocuments(issuancePayloads)

                listener(IssueEvent.Started(requestMap.size))

                val issuedDocumentIds = mutableListOf<DocumentId>()
                val deferredDocumentIds = mutableListOf<DocumentId>()
                try {
                    //  Submit the issuance request using stored AuthorizedRequest
                    //  (skips the authorization flow - uses refresh token instead)
                    val submit = SubmitRequest(
                        walletProvider,
                        issuer,
                        updatedAuthorizedRequest,
                        config.issuanceProofProfile
                    )
                    var response = submit.request(requestMap)
                    var authorizedRequest = submit.authorizedRequest

                    //  Check for authentication failure (401 / InvalidToken)
                    //    This happens when both stored access token AND refresh token are invalid.
                    //    Fall back to full OAuth authorization flow and retry with fresh tokens.
                    if (isAuthenticationFailure(response)) {
                        if (!allowAuthorizationFallback) {
                            throw ReissuanceAuthorizationException(
                                "Re-issuance of document $documentId requires user authorization (tokens expired)"
                            )
                        }
                        logger?.d(
                            TAG,
                            "Re-issuance token expired for $documentId, falling back to full authorization"
                        )
                        authorizedRequest = issuerAuthorization.authorize(issuer, null)
                        val retrySubmit = SubmitRequest(
                            walletProvider,
                            issuer,
                            authorizedRequest,
                            config.issuanceProofProfile
                        )
                        response = retrySubmit.request(requestMap).also {
                            authorizedRequest = retrySubmit.authorizedRequest
                        }
                    }

                    //  Process the response: store new document, then delete old one
                    ProcessResponse(
                        documentManager = documentManager,
                        deferredContextFactory = DeferredContextFactory(
                            issuer,
                            authorizedRequest,
                            issuerCreator.dpopKeyAlias
                        ),
                        clientAttestationPopKeyId = clientAttestationPopKeyId,
                        listener = listener,
                        issuedDocumentIds = issuedDocumentIds,
                        deferredDocumentIds = deferredDocumentIds,
                        logger = logger,
                        authorizedRequest = authorizedRequest,
                        issuer = issuer,
                        documentToConfigurationMap = requestMap,
                        dpopKeyAlias = issuerCreator.dpopKeyAlias,
                        issuanceMetadataStore = issuanceMetadataStore,
                        tokenSealer = tokenSealer,
                        clientAuthentication = issuerCreator.clientAuthentication,
                        replacesDocumentId = documentId,
                        issuerTrustConfig = issuerTrustConfig,
                        interactingParty = offer.issuerRegistration.toStoredIssuerRegistration(),
                        // A re-issuance the User asked for allows falling back to a full authorization;
                        // a background one does not.
                        isUserTriggered = allowAuthorizationFallback,
                    ).process(response)
                } finally {
                    deleteUnissuedDocuments(requestMap.keys)
                }

                //  If new document(s) issued successfully, delete the old document.
                //  If the outcome was deferred, the old document stays alive — the
                //  replacesDocumentId stored in the deferred context will trigger
                //  deletion when issueDeferredDocument() eventually succeeds.
                if (issuedDocumentIds.isNotEmpty()) {
                    documentManager.deleteDocumentById(documentId)
                    logger?.d(TAG, "Deleted old document $documentId after re-issuance")
                }

                listener(IssueEvent.Finished(issuedDocumentIds + deferredDocumentIds))

            } catch (e: Throwable) {
                if (e !is CancellationException) {
                    listener(failure(e))
                }
                coroutineScope.cancel("reissueDocument failed", e)
            }
        }
    }

    /**
     * Checks if a submission response contains an authentication failure,
     * indicating the stored access token is no longer valid and fresh
     * authorization is needed.
     *
     * Handles two scenarios:
     * - Clean path: Server returns 401 with proper JSON body → parsed as
     *   [SubmissionOutcome.Failed] with [CredentialIssuanceError.InvalidToken]
     * - Fallback path: Server returns 401 without content-type → Ktor throws
     *   NoTransformationFoundException containing "401 Unauthorized" in its message
     */
    private fun isAuthenticationFailure(response: SubmitRequest.Response): Boolean {
        return response.values.any { result ->
            // Clean path: SubmissionOutcome.Failed with InvalidToken
            val outcome = result.outcome.getOrNull()
            if (outcome is SubmissionOutcome.Failed && outcome.error is CredentialIssuanceError.InvalidToken) {
                return@any true
            }
            // Fallback path: exception when the 401 response cannot be parsed as a typed error
            // (e.g. response has no content-type or no JSON body)
            val exception = result.outcome.exceptionOrNull() ?: return@any false
            exception is CredentialIssuanceError.InvalidToken
                    || exception.message?.contains("401 Unauthorized") == true
        }
    }

    /**
     * Stores [deferredContext], encrypted, as the context of [deferredDocument], whose context was
     * stored in plain text.
     *
     * @return the document as stored, with the encrypted context
     * @throws IllegalStateException when the stored context has changed, or the document was deleted,
     * since [deferredDocument] was read
     */
    private suspend fun storeEncrypted(
        deferredDocument: DeferredDocument,
        deferredContext: DeferredContext,
    ): DeferredDocument {
        val encrypted = deferredContextWriteLock.withLock {
            val stored = documentManager.getDocumentById(deferredDocument.id) as? DeferredDocument
            check(stored?.relatedData?.contentEquals(deferredDocument.relatedData) == true) {
                "The deferred context of document ${deferredDocument.id} changed or was deleted since it was read"
            }
            documentManager.storeDeferredDocument(
                deferredDocument,
                deferredContext.toBytes(deferredDocument.id, tokenSealer)
            ).getOrThrow()
        }
        logger?.d(TAG, "Stored the deferred context of document ${deferredDocument.id} encrypted")
        return encrypted
    }

    /**
     * Issues the given [Offer].
     *
     * [userTriggered] says whether the User started this issuance, as opposed to the issuer offering
     * the credentials. It is only kept with a deferred credential (TS10 §3.5 `isUserTriggered`).
     */
    private suspend fun doIssue(
        issuer: Issuer,
        offer: Offer,
        txCode: String?,
        listener: OpenId4VciManager.OnResult<IssueEvent>,
        userTriggered: Boolean,
        clientAttestationPopKeyId: String?,
        additionalAuthorizationParameters: Map<String, String>? = null,
    ) {
        var authorizedRequest =
            issuerAuthorization.authorize(issuer, txCode, additionalAuthorizationParameters)
        val issuancePayloads =
            resolveIssuanceRequestPayloads(offer, authorizedRequest.credentialIdentifiers)
        listener(IssueEvent.Started(issuancePayloads.size))
        val issuedDocumentIds = mutableListOf<DocumentId>()
        val deferredDocumentIds = mutableListOf<DocumentId>()
        val documentCreator = DocumentCreator(
            documentManager = documentManager,
            listener = listener,
            supportedPolicies = config.supportedCredentialReusePolicies,
            logger = logger
        )
        val requestMap = documentCreator.createDocuments(issuancePayloads)

        try {
            val submit = SubmitRequest(
                walletProvider,
                issuer,
                authorizedRequest,
                config.issuanceProofProfile
            )
            val response = submit.request(requestMap).also {
                authorizedRequest = submit.authorizedRequest
            }
            ProcessResponse(
                documentManager = documentManager,
                deferredContextFactory = DeferredContextFactory(
                    issuer,
                    authorizedRequest,
                    issuerCreator.dpopKeyAlias
                ),
                clientAttestationPopKeyId = clientAttestationPopKeyId,
                listener = listener,
                issuedDocumentIds = issuedDocumentIds,
                deferredDocumentIds = deferredDocumentIds,
                logger = logger,
                issuerTrustConfig = issuerTrustConfig,
                authorizedRequest = authorizedRequest,
                issuer = issuer,
                documentToConfigurationMap = requestMap,
                dpopKeyAlias = issuerCreator.dpopKeyAlias,
                issuanceMetadataStore = issuanceMetadataStore,
                tokenSealer = tokenSealer,
                clientAuthentication = issuerCreator.clientAuthentication,
                interactingParty = offer.issuerRegistration.toStoredIssuerRegistration(),
                isUserTriggered = userTriggered,
            ).process(response)
        } finally {
            deleteUnissuedDocuments(requestMap.keys)
        }
        listener(IssueEvent.Finished(issuedDocumentIds + deferredDocumentIds))
    }

    /**
     * Deletes each of [documents], created for an issuance, that was stored neither as an
     * [IssuedDocument] nor as a [DeferredDocument], with its keys.
     */
    private fun deleteUnissuedDocuments(documents: Collection<UnsignedDocument>) {
        for (document in documents) {
            val stored = documentManager.getDocumentById(document.id)
            if (stored is UnsignedDocument && stored !is DeferredDocument) {
                documentManager.deleteDocumentById(document.id)
                    .exceptionOrNull()
                    ?.let {
                        logger?.e(
                            TAG,
                            "Failed to delete document ${document.id} of a failed issuance",
                            it
                        )
                    }
            }
        }
    }

    /**
     * Launches a coroutine.
     * @param onResult The result listener.
     * @param block The coroutine block.
     */
    private inline fun <reified V : OpenId4VciResult> launch(
        executor: Executor?,
        onResult: OpenId4VciManager.OnResult<V>,
        crossinline block: suspend (coroutineScope: CoroutineScope, onResult: OpenId4VciManager.OnResult<V>) -> Unit,
    ) {
        val scope = CoroutineScope(Dispatchers.IO)
        scope.launch {
            block(
                scope, onResult
                    .runOn(executor ?: context.mainExecutor())
                    .wrapLogging(logger)
            )
        }
    }

    companion object {
        private val DefaultHttpClientFactory: () -> HttpClient = {
            HttpClient {
                install(ContentNegotiation) {
                    json(
                        json = Json {
                            ignoreUnknownKeys = true
                            prettyPrint = true
                        },
                    )
                }
            }
        }
    }

}

/**
 * Resolves the [IssuanceRequestPayload] for each offered document based on the credential
 * identifiers returned in the token response.
 *
 * When the Authorization Server returns `credential_identifiers` for a configuration,
 * each identifier represents a distinct credential dataset that requires its own request.
 * This function creates one [IssuanceRequestPayload.IdentifierBased] entry per identifier.
 * When no identifiers are present for a configuration, a single
 * [IssuanceRequestPayload.ConfigurationBased] entry is produced (preserving backward
 * compatibility).
 */
internal fun resolveIssuanceRequestPayloads(
    offer: Offer,
    credentialIdentifiers: Map<CredentialConfigurationIdentifier, List<CredentialIdentifier>>?,
): List<Pair<Offer.OfferedDocument, IssuanceRequestPayload>> =
    offer.offeredDocuments.flatMap { offeredDocument ->
        val configId = offeredDocument.configurationIdentifier
        val identifiers = credentialIdentifiers?.get(configId)
        if (!identifiers.isNullOrEmpty()) {
            identifiers.map { credentialIdentifier ->
                offeredDocument to IssuanceRequestPayload.IdentifierBased(
                    configId,
                    credentialIdentifier
                )
            }
        } else {
            listOf(offeredDocument to IssuanceRequestPayload.ConfigurationBased(configId))
        }
    }
