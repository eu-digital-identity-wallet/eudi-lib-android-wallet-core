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
import androidx.annotation.IntDef
import com.nimbusds.jose.jwk.Curve
import eu.europa.ec.eudi.openid4vci.AuthorizationResponseIssChecking
import eu.europa.ec.eudi.openid4vci.CredentialConfigurationIdentifier
import eu.europa.ec.eudi.openid4vci.CredentialIssuerMetadata
import eu.europa.ec.eudi.openid4vci.CredentialResponseEncryptionPolicy
import eu.europa.ec.eudi.openid4vci.CredentialReusePolicies
import eu.europa.ec.eudi.openid4vci.EcConfig
import eu.europa.ec.eudi.openid4vci.EncryptionSupportConfig
import eu.europa.ec.eudi.openid4vci.RsaConfig
import eu.europa.ec.eudi.wallet.document.DeferredDocument
import eu.europa.ec.eudi.wallet.document.DocumentId
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.registration.RegistrationCertificateResult
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Config.ParUsage.Companion.IF_SUPPORTED
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Config.ParUsage.Companion.NEVER
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Config.ParUsage.Companion.REQUIRED
import eu.europa.ec.eudi.wallet.issue.openid4vci.dpop.DPopConfig
import eu.europa.ec.eudi.wallet.logging.Logger
import org.multipaz.storage.Storage
import eu.europa.ec.eudi.wallet.provider.WalletAttestationsProvider
import eu.europa.ec.eudi.wallet.provider.WalletInstanceAttestationProvider
import eu.europa.ec.eudi.wallet.provider.WalletKeyManager
import org.multipaz.crypto.Algorithm
import eu.europa.ec.eudi.wallet.registration.issuer.IssuerRegistrationResolver
import eu.europa.ec.eudi.wallet.trust.IssuerTrustConfig
import io.ktor.client.HttpClient
import java.util.concurrent.Executor

/**
 * OpenId4VciManager is the main entry point to issue documents using the OpenId4Vci protocol
 * It provides methods to issue documents using a document type or an offer, and to resolve an offer
 * @see[OpenId4VciManager.Config] for the configuration options
 */
interface OpenId4VciManager {

    /**
     * Provides the issuer metadata for the given issuer URL.
     * @param issuerUrl the issuer URL to resolve metadata from
     */
    suspend fun getIssuerMetadata(issuerUrl: String): Result<CredentialIssuerMetadata>

    /**
     * Resolves the credential issuer's registration certificate (ETSI TS 119 472-3 `issuer_info`)
     * for the given issuer and credential configurations, without starting an issuance. Use it to
     * obtain the outcome up front — to present it to the user or to decide whether to proceed — for
     * flows that do not carry a resolved [Offer], such as direct configuration-identifier issuance.
     *
     * @param issuerUrl the issuer URL to resolve metadata from
     * @param credentialConfigurationIds the offered credential configuration identifiers
     * @return success with the validation verdict, or `Failed(CERTIFICATE_ABSENT)` when the issuer
     *   published no registration certificate; a failure when no validation applied (issuer
     *   registration validation is disabled or the wallet does not require signed issuer metadata); or
     *   a failure carrying the underlying error when the check could not be performed
     */
    suspend fun resolveIssuerRegistration(
        issuerUrl: String,
        credentialConfigurationIds: List<String>
    ): Result<RegistrationCertificateResult>

    /**
     * Resolves the credential issuer's registration certificate for the issuer and credential
     * configuration of a previously issued [documentId], without starting a re-issuance. Use it to
     * obtain the outcome before re-issuing, so a decision to refuse lands before the existing
     * document is replaced.
     *
     * @param documentId the identifier of the document that would be re-issued
     * @return success with the outcome, as for the issuer and configuration overload; a failure when
     *   no validation applied; or a failure carrying the underlying error when the check could not be
     *   performed, including when no issuance metadata is stored for [documentId]
     */
    suspend fun resolveIssuerRegistration(documentId: DocumentId): Result<RegistrationCertificateResult>


    /**
     * Issue a document using a configuration identifier.
     *
     * The credential configuration identifier can be obtained from the [getIssuerMetadata]
     *
     * @see [CredentialConfigurationIdentifier] for the configuration identifier
     *
     * @param credentialConfigurationId the configuration identifier to issue the document
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param onIssueEvent the callback to be called when the document is issued
     */
    @Deprecated("Use issueDocumentByConfigurationIdentifiers that accepts a list of identifiers")
    fun issueDocumentByConfigurationIdentifier(
        issuerUrl: String,
        credentialConfigurationId: String,
        txCode: String? = null,
        executor: Executor? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a list of documents using a list of configuration identifiers.
     *
     * The credential configuration identifier can be obtained from the [getIssuerMetadata]
     *
     * @see [CredentialConfigurationIdentifier] for the configuration identifier
     *
     * @param credentialConfigurationIds the list of configuration identifiers to issue the document
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param additionalAuthorizationParameters optional parameters appended to the authorization request
     * @param onIssueEvent the callback to be called when the document is issued
     */
    fun issueDocumentByConfigurationIdentifiers(
        issuerUrl: String,
        credentialConfigurationIds: List<String>,
        txCode: String? = null,
        executor: Executor? = null,
        additionalAuthorizationParameters: Map<String, String>? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a document using a document format
     * @see DocumentFormat for the available formats
     * @param format the document format to issue
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param additionalAuthorizationParameters optional parameters appended to the authorization request
     * @param onIssueEvent the callback to be called when the document is issued
     */
    fun issueDocumentByFormat(
        issuerUrl: String,
        format: DocumentFormat,
        txCode: String? = null,
        executor: Executor? = null,
        additionalAuthorizationParameters: Map<String, String>? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a document using a document type
     * @param docType the document type to issue
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param onIssueEvent the callback to be called when the document is issued
     * @see[IssueEvent] on how to handle the result
     * @deprecated use [issueDocumentByConfigurationIdentifier] or [issueDocumentByFormat] instead
     */
    @Deprecated("Use issueDocumentByConfigurationIdentifiers or issueDocumentByFormat instead")
    fun issueDocumentByDocType(
        issuerUrl: String,
        docType: String,
        txCode: String? = null,
        executor: Executor? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a document using an offer
     * @param offer the offer to issue
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param additionalAuthorizationParameters optional parameters appended to the authorization request
     * @param onIssueEvent the callback to be called when the document is issued. This callback may be called multiple times, each for every document in the offer
     *
     * @see[IssueEvent] on how to handle the result
     */
    fun issueDocumentByOffer(
        offer: Offer,
        txCode: String? = null,
        executor: Executor? = null,
        additionalAuthorizationParameters: Map<String, String>? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a document using an offer URI
     * @param offerUri the offer URI
     * @param txCode the transaction code to use for pre-authorized issuing
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param additionalAuthorizationParameters optional parameters appended to the authorization request
     * @param onIssueEvent the callback to be called when the document is issued. This callback may be called multiple times, each for every document in the offer
     * @see[IssueEvent] on how to handle the result
     */
    fun issueDocumentByOfferUri(
        offerUri: String,
        txCode: String? = null,
        executor: Executor? = null,
        additionalAuthorizationParameters: Map<String, String>? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Issue a deferred document
     * @param deferredDocument the deferred document to issue
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param onIssueResult the callback to be called when the document is issued
     * @see[OnDeferredIssueResult] on how to handle the result
     */
    fun issueDeferredDocument(
        deferredDocument: DeferredDocument,
        executor: Executor? = null,
        onIssueResult: OnDeferredIssueResult,
    )

    /**
     * Re-issue a previously issued document using stored authorization context.
     *
     * This method allows re-issuing a credential without requiring the user to go through
     * the full authorization flow again. It uses the stored refresh token to obtain a new
     * access token if needed, and issues a new credential bound to new keys.
     *
     * **Prerequisites:**
     * - The document must have been issued successfully with a refresh token
     * - Re-issuance metadata must have been stored during the original issuance
     * - The refresh token must still be valid (not expired)
     *
     * **Use Cases:**
     * - Credential renewal/refresh before expiration
     * - Updating credential data
     * - Re-issuing after credential revocation
     *
     * The document and its keys are deleted once the new document is stored. It is kept when the
     * credential configuration no longer has the format of the document, for example another
     * docType or vct: a
     * [eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceFormatMismatchException] is
     * then delivered via [IssueEvent.Failure], and no token and no credential is requested. It is
     * also kept when the new credential is rejected, for example under
     * [eu.europa.ec.eudi.wallet.trust.TrustPolicy.Action.ENFORCE] when its issuer is not trusted.
     * Under [eu.europa.ec.eudi.wallet.trust.TrustPolicy.Action.INFORM], the new document replaces
     * the document whatever the trust result.
     *
     * @param documentId the ID of the document to re-issue
     * @param allowAuthorizationFallback if `true` (default), falls back to a full OAuth authorization
     *   flow when stored tokens are expired. Set to `false` for background re-issuance (e.g. WorkManager)
     *   where opening a browser is not possible; in this case, a [eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceAuthorizationException] is
     *   delivered via [IssueEvent.Failure] instead.
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param onIssueEvent the callback to be called during the re-issuance process
     * @see OnIssueEvent for the possible events during re-issuance
     * @see eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceAuthorizationException
     */
    fun reissueDocument(
        documentId: DocumentId,
        allowAuthorizationFallback: Boolean = true,
        executor: Executor? = null,
        onIssueEvent: OnIssueEvent,
    )

    /**
     * Resolve an offer using OpenId4Vci protocol
     *
     * @param offerUri the offer URI
     * @param executor the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread
     * @param onResolvedOffer the callback to be called when the offer is resolved
     *
     */
    fun resolveDocumentOffer(
        offerUri: String,
        executor: Executor? = null,
        onResolvedOffer: OnResolvedOffer,
    )


    /**
     * Resume the authorization flow after the user has been redirected back to the app.
     *
     * **Note:** This method should only be called when using the default [BrowserAuthorizationHandler].
     * If you are using a custom [AuthorizationHandler] implementation, you are responsible for
     * providing the authorization code, state and `iss` directly to your handler. Custom handlers should
     * manage their own authorization flow completion without relying on this method.
     *
     * @param uri the redirect uri, unmodified, with the authorization code, state and, when the
     *        authorization server sends it, `iss` (RFC 9207) parameters
     * @throws [IllegalStateException] if no authorization request to resume or if a custom
     *         [AuthorizationHandler] is being used
     *
     * @see [BrowserAuthorizationHandler]
     * @see [AuthorizationHandler]
     */
    fun resumeWithAuthorization(uri: Uri)

    /**
     * Resume the authorization flow after the user has been redirected back to the app.
     *
     * **Note:** This method should only be called when using the default [BrowserAuthorizationHandler].
     * If you are using a custom [AuthorizationHandler] implementation, you are responsible for
     * providing the authorization code, state and `iss` directly to your handler. Custom handlers should
     * manage their own authorization flow completion without relying on this method.
     *
     * @param uri the redirect uri string, unmodified, with the authorization code, state and, when
     *        the authorization server sends it, `iss` (RFC 9207) parameters
     * @throws [IllegalStateException] if no authorization request to resume or if a custom
     *         [AuthorizationHandler] is being used
     *
     * @see [BrowserAuthorizationHandler]
     * @see [AuthorizationHandler]
     */
    fun resumeWithAuthorization(uri: String)

    /**
     * Callback to be called for [OpenId4VciManager.issueDocumentByDocType],
     * [OpenId4VciManager.issueDocumentByOffer], [OpenId4VciManager.issueDocumentByOfferUri]
     * and [OpenId4VciManager.resolveDocumentOffer] methods
     */
    fun interface OnResult<T : OpenId4VciResult> {
        fun onResult(result: T)
        operator fun invoke(result: T) = onResult(result)
    }

    /**
     * Callback to be called when a document is issued
     */
    fun interface OnIssueEvent : OnResult<IssueEvent>

    /**
     * Callback to be called when an offer is resolved
     */
    fun interface OnResolvedOffer : OnResult<OfferResult>

    /**
     * Callback to be called when a deferred document is issued
     */
    fun interface OnDeferredIssueResult : OnResult<DeferredIssueResult>


    /**
     * Client Authentication for the OpenId4Vci issuer
     *
     * @property None no client authentication, only client id is provided
     * @property AttestationBased attestation based client authentication using [WalletInstanceAttestationProvider]
     *           declared via [EudiWallet.walletProvider][eu.europa.ec.eudi.wallet.EudiWallet.walletProvider]
     */
    sealed interface ClientAuthenticationType {
        /**
         * No client authentication, only client id is provided
         * @param clientId the client id
         */
        data class None(val clientId: String) : ClientAuthenticationType

        /**
         * Attestation based client authentication.
         * Requires a [WalletInstanceAttestationProvider] to be available at runtime,
         * typically provided via [EudiWallet.walletProvider][eu.europa.ec.eudi.wallet.EudiWallet.walletProvider]
         * or [OpenId4VciManager.Builder.walletAttestationsProvider].
         * @param clientId the client id
         */
        data class AttestationBased(val clientId: String) : ClientAuthenticationType
    }

    /**
     * Builder to create an instance of [OpenId4VciManager]
     *
     * A manager created with this builder does not use signed issuer metadata, does not verify the
     * issuer against trusted lists, and does not validate the issuer's registration certificate. To
     * apply the issuer trust settings of [eu.europa.ec.eudi.wallet.EudiWalletConfig], use
     * [eu.europa.ec.eudi.wallet.EudiWallet.createOpenId4VciManager].
     *
     * @param context the context
     * @property config the [Config] to use
     * @property documentManager the [DocumentManager] to use
     * @property logger the logger to use
     * @property ktorHttpClientFactory the factory to create the Ktor HTTP client
     * @property walletKeyManager the [WalletKeyManager] to use
     * @property walletAttestationsProvider the [WalletAttestationsProvider] to use
     * requires user authentication
     */
    class Builder(private val context: Context) {
        var config: Config? = null
        var documentManager: DocumentManager? = null
        var logger: Logger? = null
        var ktorHttpClientFactory: (() -> HttpClient)? = null
        var walletKeyManager: WalletKeyManager? = null
        var walletAttestationsProvider: WalletAttestationsProvider? = null
        internal var issuerTrustConfig: IssuerTrustConfig? = null
        internal var issuerRegistrationEnabled: Boolean = false
        internal var issuerRegistration: IssuerRegistrationResolver? = null

        /**
         * Set the [Config] to use
         * @param config the config
         * @return this builder
         */
        fun config(config: Config) = apply { this.config = config }

        /**
         * Set the [DocumentManager] to use
         * @param documentManager the document manager
         * @return this builder
         */
        fun documentManager(documentManager: DocumentManager) =
            apply { this.documentManager = documentManager }


        /**
         * Set the logger to use
         * @param logger the logger
         * @return this builder
         */
        fun logger(logger: Logger) = apply {
            this.logger = logger
        }

        /**
         * Override the Ktor HTTP client factory
         * @param factory the factory to use
         * @return this builder
         */
        fun ktorHttpClientFactory(factory: () -> HttpClient) = apply {
            this.ktorHttpClientFactory = factory
        }

        /**
         * Configures the [WalletKeyManager] responsible for managing cryptographic keys.
         * @param keyManager The instance handling local key lifecycle and signing operations.
         * @return this builder
         */
        fun walletKeyManager(keyManager: WalletKeyManager) = apply {
            this.walletKeyManager = keyManager
        }

        /**
         * Configures the [WalletAttestationsProvider]
         * @param provider The implementation responsible for making network calls to your Wallet Provider
         * to fetch attestation JWTs.
         * @return this builder
         */
        fun walletAttestationsProvider(provider: WalletAttestationsProvider) = apply {
            this.walletAttestationsProvider = provider
        }

        /**
         * Set the [IssuerTrustConfig] to use for issuer trust verification
         * @param config the issuer trust configuration
         * @return this builder
         */
        internal fun issuerTrustConfig(config: IssuerTrustConfig) = apply {
            this.issuerTrustConfig = config
        }

        /**
         * Enable or disable validation of the credential issuer's registration certificate.
         * @return this builder
         */
        internal fun issuerRegistrationEnabled(enabled: Boolean) = apply {
            this.issuerRegistrationEnabled = enabled
        }

        /**
         * Set the resolver that authenticates and evaluates the credential issuer's registration
         * certificate. When null the certificate is not validated.
         * @return this builder
         */
        internal fun issuerRegistration(resolver: IssuerRegistrationResolver?) = apply {
            this.issuerRegistration = resolver
        }

        /**
         * Build the [OpenId4VciManager]
         * @return the [OpenId4VciManager]
         * @throws [IllegalStateException] if config or documentManager is not set
         */
        fun build(): OpenId4VciManager {
            val config = checkNotNull(config) { "config is required" }
            val documentManager = checkNotNull(documentManager) { "documentManager is required" }
            val walletKeyManager = checkNotNull(walletKeyManager) { "walletKeyManager is required" }
            if (config.clientAuthenticationType is ClientAuthenticationType.AttestationBased) {
                checkNotNull(walletAttestationsProvider) {
                    "walletAttestationsProvider is required for AttestationBased client authentication"
                }
            }

            return DefaultOpenId4VciManager(
                context = context,
                config = config,
                documentManager = documentManager,
                logger = logger,
                ktorHttpClientFactory = ktorHttpClientFactory,
                walletProvider = walletAttestationsProvider,
                walletAttestationKeyManager = walletKeyManager,
                issuerTrustConfig = issuerTrustConfig,
                issuerRegistrationEnabled = issuerRegistrationEnabled,
                issuerRegistration = issuerRegistration,
            )
        }
    }

    companion object {
        internal const val TAG = "OpenId4VciManager"

        /**
         * Create an instance of [OpenId4VciManager]
         *
         * The manager does not use signed issuer metadata, does not verify the issuer against
         * trusted lists, and does not validate the issuer's registration certificate (see [Builder]).
         */
        operator fun invoke(context: Context, block: Builder.() -> Unit) =
            Builder(context).apply(block).build()
    }

    /**
     * Declares which proof types this wallet supports, and for each, which signing algorithms.
     *
     * @property isNoProofSupported Whether the wallet supports issuers that require no proof
     * @property jwtProofAlgorithms Supported algorithms for JWT proof with key attestation, or null to disable
     * @property attestationProofAlgorithms Supported algorithms for attestation proof type, or null to disable
     * @property jwtProofsWithoutKeyAttestationAlgorithms Supported algorithms for JWT proof without key attestation, or null to disable
     */
    @Deprecated(
        message = "Use IssuanceProofProfile instead, which unifies proof type capabilities and negotiation order.",
        replaceWith = ReplaceWith("IssuanceProofProfile"),
    )
    data class SupportedProofTypes(
        val isNoProofSupported: Boolean = true,
        val jwtProofAlgorithms: Set<Algorithm>? = null,
        val attestationProofAlgorithms: Set<Algorithm>? = null,
        val jwtProofsWithoutKeyAttestationAlgorithms: Set<Algorithm>? = null,
    ) {

        internal fun toIssuanceProofProfile(): IssuanceProofProfile.Custom {
            val configs = buildList {
                attestationProofAlgorithms?.let {
                    add(IssuanceProofProfile.ProofTypeConfig(IssuanceProofProfile.ProofType.ATTESTATION, it))
                }
                jwtProofAlgorithms?.let {
                    add(IssuanceProofProfile.ProofTypeConfig(IssuanceProofProfile.ProofType.JWT_WITH_KEY_ATTESTATION, it))
                }
                jwtProofsWithoutKeyAttestationAlgorithms?.let {
                    add(IssuanceProofProfile.ProofTypeConfig(IssuanceProofProfile.ProofType.JWT_WITHOUT_KEY_ATTESTATION, it))
                }
                if (isNoProofSupported) {
                    add(IssuanceProofProfile.ProofTypeConfig(IssuanceProofProfile.ProofType.NO_PROOF))
                }
            }
            return IssuanceProofProfile.Custom(configs)
        }

        companion object {
            val Default = SupportedProofTypes(
                isNoProofSupported = true,
                jwtProofAlgorithms = setOf(Algorithm.ESP256, Algorithm.ESP384, Algorithm.ESP512),
                attestationProofAlgorithms = setOf(Algorithm.ESP256, Algorithm.ESP384, Algorithm.ESP512),
                jwtProofsWithoutKeyAttestationAlgorithms = setOf(Algorithm.ESP256, Algorithm.ESP384, Algorithm.ESP512),
            )
        }
    }

    /**
     * Determines the proof type negotiation strategy during credential issuance.
     *
     * Each variant defines a preference order of proof types with their supported algorithms.
     * During issuance, the wallet iterates through this order and selects the first proof type
     * that is both supported by the issuer and can be fulfilled by the wallet.
     *
     * Presence in [preferenceOrder] means the proof type is supported by the wallet.
     * Position determines priority. Each entry carries the signing algorithms the wallet
     * can use for that proof type.
     *
     * @see Config.Builder.withIssuanceProofProfile
     */
    sealed interface IssuanceProofProfile {

        /**
         * The proof types that can be used during credential issuance.
         */
        enum class ProofType {
            ATTESTATION,
            JWT_WITH_KEY_ATTESTATION,
            JWT_WITHOUT_KEY_ATTESTATION,
            NO_PROOF,
        }

        /**
         * A proof type with its supported signing algorithms.
         *
         * @property proofType the proof type
         * @property algorithms the signing algorithms the wallet supports for this proof type
         */
        data class ProofTypeConfig(
            val proofType: ProofType,
            val algorithms: Set<Algorithm> = DEFAULT_ALGORITHMS,
        ) {
            companion object {
                val DEFAULT_ALGORITHMS = setOf(Algorithm.ESP256, Algorithm.ESP384, Algorithm.ESP512)
            }
        }

        /**
         * The ordered list of proof type configurations to attempt during negotiation,
         * highest priority first.
         */
        val preferenceOrder: List<ProofTypeConfig>

        /**
         * Whether a proof that contains a key attestation is sent only with a `c_nonce` from the
         * Nonce Endpoint of the Credential Issuer. When `true` and the Credential Issuer has no
         * Nonce Endpoint, the key attestation is not requested and the issuance fails.
         */
        val requireNonceForKeyAttestation: Boolean

        /**
         * ETSI TS 119 472-3 / EUDI Wallet profile.
         *
         * Prefers attestation-backed proofs. Does not fall back to plain JWT proofs.
         * Requires a [WalletAttestationsProvider] to be configured.
         * A key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential
         * Issuer (ETSI TS 119 472-3, CRED-REQ-4.6.1.2-02 and CRED-REQ-4.6.1.3-02).
         */
        data object Etsi : IssuanceProofProfile {
            override val preferenceOrder = listOf(
                ProofTypeConfig(ProofType.ATTESTATION),
                ProofTypeConfig(ProofType.JWT_WITH_KEY_ATTESTATION),
            )
            override val requireNonceForKeyAttestation = true
        }

        /**
         * Standard OpenID4VCI without ETSI profiling.
         *
         * Accepts plain JWT proofs. Key attestation is used when available but not required.
         * A key attestation contains a `c_nonce` when the Credential Issuer has a Nonce Endpoint
         * (OpenID4VCI 1.0, Appendix F.1 and F.3).
         */
        data object Standard : IssuanceProofProfile {
            override val preferenceOrder = listOf(
                ProofTypeConfig(ProofType.JWT_WITHOUT_KEY_ATTESTATION),
                ProofTypeConfig(ProofType.JWT_WITH_KEY_ATTESTATION),
                ProofTypeConfig(ProofType.ATTESTATION),
                ProofTypeConfig(ProofType.NO_PROOF),
            )
            override val requireNonceForKeyAttestation = false
        }

        /**
         * Custom negotiation order defined by the integrator.
         *
         * @property preferenceOrder ordered list of proof type configurations, highest priority first
         * @property requireNonceForKeyAttestation whether a key attestation is sent only with a
         * `c_nonce` from the Nonce Endpoint of the Credential Issuer
         */
        data class Custom @JvmOverloads constructor(
            override val preferenceOrder: List<ProofTypeConfig>,
            override val requireNonceForKeyAttestation: Boolean = true,
        ) : IssuanceProofProfile
    }

    /**
     * Configuration for the OpenId4Vci issuer
     *
     * @property clientAuthenticationType the client authentication type
     * @property authFlowRedirectionURI the redirection URI for the authorization flow
     * @property authorizationHandler the handler for authorization requests. If null, uses [BrowserAuthorizationHandler]
     * @property dpopConfig The DPoP (Demonstrating Proof-of-Possession) configuration for credential issuance.
     *           DPoP binds OAuth 2.0 access tokens to cryptographic keys to prevent token theft and replay attacks.
     *
     *           **Available options:**
     *           - [DPopConfig.Default] - Uses Android Keystore with default settings (recommended)
     *           - [DPopConfig.Custom] - Uses a custom secure area with custom key settings
     *           - [DPopConfig.Disabled] - Disables DPoP (not recommended for production)
     *
     *           **Default:** [DPopConfig.Default]
     *
     *           When DPoP is enabled, the library will:
     *           1. Check if the authorization server supports DPoP
     *           2. Negotiate a signing algorithm supported by both server and secure area
     *           3. Create a DPoP key in the secure area
     *           4. Sign all token requests with DPoP proofs
     *
     *           @see DPopConfig for configuration options
     * @property parUsage if PAR should be used
     * @property responseEncryptionConfig configuration for credential response encryption.
     *           Controls whether credential responses from the issuer are encrypted, and which
     *           algorithms are supported.
     *
     *           **Default:** encryption required with EC P-256 and RSA 2048
     *
     *           @see EncryptionSupportConfig
     *           @see CredentialResponseEncryptionPolicy
     * @property supportedCredentialReusePolicies the credential reuse policies supported by this wallet
     * @property issuanceProofProfile how the wallet negotiates proof types with issuers
     * @property authResponseIssChecking how the `iss` parameter of the authorization response
     *           ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)) is checked, to prevent mix-up attacks.
     *
     *           - [AuthorizationResponseIssChecking.IfSupported] checks it whenever it is present, and
     *             requires it when the authorization server advertises
     *             `authorization_response_iss_parameter_supported`
     *           - [AuthorizationResponseIssChecking.Required] also refuses an authorization server
     *             that does not advertise it
     *           - [AuthorizationResponseIssChecking.Never] does not check it
     *
     *           **Default:** [AuthorizationResponseIssChecking.IfSupported]
     */
    data class Config @JvmOverloads constructor(
        val clientAuthenticationType: ClientAuthenticationType,
        val authFlowRedirectionURI: String,
        val authorizationHandler: AuthorizationHandler? = null,
        val dpopConfig: DPopConfig = DPopConfig.Default,
        @ParUsage val parUsage: Int = IF_SUPPORTED,
        val issuanceMetadataStorage: Storage? = null,
        val responseEncryptionConfig: EncryptionSupportConfig = EncryptionSupportConfig(
            credentialResponseEncryptionPolicy = CredentialResponseEncryptionPolicy.REQUIRED,
            ecConfig = EcConfig(ecKeyCurve = Curve.P_256),
            rsaConfig = RsaConfig(rcaKeySize = 2048),
        ),
        val supportedCredentialReusePolicies: CredentialReusePolicies? = null,
        val issuanceProofProfile: IssuanceProofProfile = IssuanceProofProfile.Etsi,
        val authResponseIssChecking: AuthorizationResponseIssChecking = AuthorizationResponseIssChecking.IfSupported,
    ) {
        /**
         * PAR usage for the OpenId4Vci issuer
         * @property IF_SUPPORTED use PAR if supported
         * @property REQUIRED use PAR always
         * @property NEVER never use PAR
         */
        @Retention(AnnotationRetention.SOURCE)
        @IntDef(value = [IF_SUPPORTED, REQUIRED, NEVER])
        annotation class ParUsage {
            companion object {
                const val IF_SUPPORTED = 2
                const val REQUIRED = 4
                const val NEVER = 0
            }
        }

        companion object {
            /**
             * Create a [Config] instance
             * @param block the builder block
             * @return the [Config]
             */
            operator fun invoke(block: Builder.() -> Unit) = Builder().apply(block).build()
        }

        /**
         * Builder for [Config]
         *
         * @property clientAuthenticationType the client authentication type
         * @property authFlowRedirectionURI the redirection URI for the authorization flow
         * @property authorizationHandler the handler for authorization requests. If null, uses [BrowserAuthorizationHandler]
         * @property dpopConfig The DPoP configuration for credential issuance.
         *
         *           **DPoP (Demonstrating Proof-of-Possession)** is a security mechanism that binds
         *           access tokens to cryptographic keys, preventing token theft and replay attacks.
         *
         *           **Configuration Options:**
         *
         *           - **[DPopConfig.Default]** (Recommended): Uses Android Keystore with secure defaults
         *             - Keys stored in hardware-backed Android Keystore when available
         *             - Storage in app's no-backup directory
         *             - StrongBox support if device supports it
         *             - Algorithm automatically negotiated with authorization server
         *
         *           - **[DPopConfig.Custom]**: Full control over secure area and key settings
         *             - Specify custom secure area (e.g., cloud-based HSM)
         *             - Configure key creation settings per algorithm
         *             - Optional user authentication (biometric/PIN) for key usage
         *
         *           - **[DPopConfig.Disabled]**: DPoP is not used (not recommended for production)
         *             - Access tokens are not cryptographically bound
         *             - More vulnerable to token theft and replay attacks
         *
         *           **Default value:** [DPopConfig.Default]
         *
         *           **Example - Using Default Configuration:**
         *           ```kotlin
         *           val config = Config.Builder()
         *               .withClientAuthenticationType(ClientAuthenticationType.None("client-id"))
         *               .withAuthFlowRedirectionURI("app://callback")
         *               // DPoP is enabled by default with DPopConfig.Default
         *               .build()
         *           ```
         *
         *           **Example - Using Custom Configuration:**
         *           ```kotlin
         *           val customDPopConfig = DPopConfig.Custom(
         *               secureArea = mySecureArea,
         *               createKeySettingsBuilder = { algorithm ->
         *                   AndroidKeystoreCreateKeySettings.Builder(challenge)
         *                       .setAlgorithm(algorithm)
         *                       .setUserAuthenticationRequired(true, 30_000, setOf(
         *                           UserAuthenticationType.BIOMETRIC
         *                       ))
         *                       .build()
         *               }
         *           )
         *
         *           val config = Config.Builder()
         *               .withClientAuthenticationType(ClientAuthenticationType.None("client-id"))
         *               .withAuthFlowRedirectionURI("app://callback")
         *               .withDPopConfig(customDPopConfig)
         *               .build()
         *           ```
         *
         *           **Example - Disabling DPoP:**
         *           ```kotlin
         *           val config = Config.Builder()
         *               .withClientAuthenticationType(ClientAuthenticationType.None("client-id"))
         *               .withAuthFlowRedirectionURI("app://callback")
         *               .withDPopConfig(DPopConfig.Disabled)
         *               .build()
         *           ```
         *
         *           @see DPopConfig for detailed configuration options
         * @property parUsage if PAR should be used
         * @property authResponseIssChecking how the `iss` parameter of the authorization response is checked
         */
        class Builder {
            var clientAuthenticationType: ClientAuthenticationType? = null
            var authFlowRedirectionURI: String? = null
            var authorizationHandler: AuthorizationHandler? = null
            var dpopConfig: DPopConfig = DPopConfig.Default

            @ParUsage
            var parUsage: Int = IF_SUPPORTED

            var issuanceMetadataStorage: Storage? = null

            var responseEncryptionConfig: EncryptionSupportConfig = EncryptionSupportConfig(
                credentialResponseEncryptionPolicy = CredentialResponseEncryptionPolicy.REQUIRED,
                ecConfig = EcConfig(ecKeyCurve = Curve.P_256),
                rsaConfig = RsaConfig(rcaKeySize = 2048),
            )

            var supportedCredentialReusePolicies: CredentialReusePolicies? = null

            @Deprecated("Use issuanceProofProfile instead")
            var proofTypes: SupportedProofTypes? = null

            var issuanceProofProfile: IssuanceProofProfile? = null

            var authResponseIssChecking: AuthorizationResponseIssChecking = AuthorizationResponseIssChecking.IfSupported

            /**
             * Set the client authentication type
             *
             * Can be either:
             *  - [ClientAuthenticationType.None] provided a client id
             *  - [ClientAuthenticationType.AttestationBased] using [WalletAttestationsProvider]
             *
             * @param clientAuthenticationType the client authentication
             * @return this builder
             */
            fun withClientAuthenticationType(clientAuthenticationType: ClientAuthenticationType) =
                apply {
                    this.clientAuthenticationType = clientAuthenticationType
                }

            /**
             * Set the redirection URI for the authorization flow
             * @param authFlowRedirectionURI the redirection URI
             * @return this builder
             */
            fun withAuthFlowRedirectionURI(authFlowRedirectionURI: String) =
                apply { this.authFlowRedirectionURI = authFlowRedirectionURI }

            /**
             * Set the authorization handler for handling authorization requests.
             * If not set, [BrowserAuthorizationHandler] will be used by default.
             * @param authorizationHandler the authorization handler
             * @return this builder
             */
            fun withAuthorizationHandler(authorizationHandler: AuthorizationHandler) =
                apply { this.authorizationHandler = authorizationHandler }

            /**
             * Sets the DPoP (Demonstrating Proof-of-Possession) configuration.
             *
             * DPoP is a security mechanism that cryptographically binds access tokens to keys,
             * preventing token theft and replay attacks during credential issuance.
             *
             * ## How It Works
             *
             * When DPoP is enabled:
             * 1. A cryptographic key pair is created in a secure area
             * 2. For each token request, a DPoP proof JWT is generated and signed
             * 3. The authorization server validates the proof and binds the token to the key
             * 4. The same key must be used for all subsequent requests with that token
             *
             * ## Configuration Options
             *
             * **[DPopConfig.Default]** - Recommended for most applications:
             * - Uses Android Keystore for secure key storage
             * - Keys backed by hardware security when available
             * - Algorithm negotiated automatically with the server
             * - No user authentication required
             *
             * **[DPopConfig.Custom]** - For advanced use cases:
             * - Custom secure area (e.g., cloud HSM, custom keystore)
             * - Custom key creation settings per algorithm
             * - Optional user authentication (biometric/PIN)
             * - Full control over key lifecycle
             *
             * **[DPopConfig.Disabled]** - Not recommended for production:
             * - No cryptographic binding of tokens
             * - More vulnerable to token theft
             * - Use only for testing or when server doesn't support DPoP
             *
             * ## Examples
             *
             * **Default configuration (recommended):**
             * ```kotlin
             * withDPopConfig(DPopConfig.Default)
             * ```
             *
             * **Custom configuration with user authentication:**
             * ```kotlin
             * val customConfig = DPopConfig.Custom(
             *     secureArea = AndroidKeystoreSecureArea.create(storage),
             *     createKeySettingsBuilder = { algorithm ->
             *         AndroidKeystoreCreateKeySettings.Builder(challenge)
             *             .setAlgorithm(algorithm)
             *             .setUserAuthenticationRequired(true, 30_000, setOf(
             *                 UserAuthenticationType.BIOMETRIC
             *             ))
             *             .setUseStrongBox(true)
             *             .build()
             *     },
             *     unlockKey = { keyAlias, secureArea ->
             *         // Prompt for biometric authentication
             *         biometricPrompt.authenticate()
             *         keyUnlockData
             *     }
             * )
             * withDPopConfig(customConfig)
             * ```
             *
             * **Disable DPoP:**
             * ```kotlin
             * withDPopConfig(DPopConfig.Disabled)
             * ```
             *
             * @param dpopConfig The DPoP configuration to use. Defaults to [DPopConfig.Default]
             *        if not specified.
             * @return This builder instance for method chaining
             * @see DPopConfig for detailed configuration options
             * @see DPopConfig.Default for default configuration details
             * @see DPopConfig.Custom for custom configuration options
             */
            fun withDPopConfig(dpopConfig: DPopConfig) = apply {
                this.dpopConfig = dpopConfig
            }

            /**
             * Set the PAR usage
             * @param parUsage the PAR usage
             * @return this builder
             */
            fun withParUsage(@ParUsage parUsage: Int) = apply {
                this.parUsage = parUsage
            }

            /**
             * Sets the storage for issuance metadata.
             *
             * When configured, the library will automatically store metadata after successful
             * credential issuance, enabling credentials to be re-issued later without requiring
             * the user to go through the full authorization flow again.
             *
             * The metadata includes:
             * - Access token and refresh token, stored encrypted with a key in the Android Keystore
             * - Token endpoint and credential endpoint URLs
             * - Key aliases used for proof-of-possession
             * - DPoP key alias (if DPoP was used)
             * - Client attestation information (if attestation-based auth was used)
             *
             * If not set, a default [org.multipaz.storage.android.AndroidStorage] will be used
             * with a separate database file for issuance metadata.
             *
             * @param storage The [Storage] implementation for issuance metadata, or null to use default
             * @return This builder instance for method chaining
             * @see Storage
             * @see eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.IssuanceMetadata
             */
            fun withIssuanceMetadataStorage(storage: Storage?) = apply {
                this.issuanceMetadataStorage = storage
            }

            /**
             * Sets the credential response encryption configuration.
             *
             * Controls whether and how credential responses from the issuer are encrypted.
             * The configuration includes the encryption policy, EC key curve, and RSA key size.
             *
             * **Default:** [CredentialResponseEncryptionPolicy.REQUIRED] with EC P-256 and RSA 2048
             *
             * @param responseEncryptionConfig The [EncryptionSupportConfig] to use
             * @return This builder instance for method chaining
             * @see EncryptionSupportConfig
             * @see CredentialResponseEncryptionPolicy
             */
            fun withResponseEncryptionConfig(responseEncryptionConfig: EncryptionSupportConfig) = apply {
                this.responseEncryptionConfig = responseEncryptionConfig
            }

            /**
             * Sets the credential reuse policies supported by this wallet.
             *
             * When configured, the wallet will validate the issuer's `credential_reuse_policy`
             * metadata against these supported policies during issuance, per ETSI TS 119 472-3.
             *
             * @param policies The [CredentialReusePolicies] supported by this wallet.
             *        Use [CredentialReusePolicies.Supported] to declare supported policies,
             *        or [CredentialReusePolicies.Required] to require at least one matching policy.
             * @return This builder instance for method chaining
             * @see CredentialReusePolicies
             */
            fun withSupportedCredentialReusePolicies(policies: CredentialReusePolicies) = apply {
                this.supportedCredentialReusePolicies = policies
            }

            /**
             * Sets the supported proof types and their signing algorithms.
             *
             * @param proofTypes The supported proof types configuration
             * @return This builder instance for method chaining
             */
            @Deprecated(
                message = "Use withIssuanceProofProfile instead",
                replaceWith = ReplaceWith("withIssuanceProofProfile(proofTypes.toIssuanceProofProfile())"),
            )
            fun withSupportedProofTypes(proofTypes: SupportedProofTypes) = apply {
                @Suppress("DEPRECATION")
                this.proofTypes = proofTypes
            }

            /**
             * Sets the issuance proof profile that determines how the wallet negotiates
             * proof types with issuers.
             *
             * @param profile The proof negotiation profile
             * @return This builder instance for method chaining
             * @see IssuanceProofProfile
             */
            fun withIssuanceProofProfile(profile: IssuanceProofProfile) = apply {
                this.issuanceProofProfile = profile
            }

            /**
             * Sets how the `iss` parameter of the authorization response
             * ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)) is checked against the
             * authorization server's issuer identifier, to prevent mix-up attacks.
             *
             * **Default:** [AuthorizationResponseIssChecking.IfSupported], which checks it whenever
             * it is present, and requires it when the authorization server advertises
             * `authorization_response_iss_parameter_supported`.
             * HAIP wallets can use [AuthorizationResponseIssChecking.Required] to also refuse
             * authorization servers that do not support it.
             *
             * @param authResponseIssChecking the checking policy
             * @return This builder instance for method chaining
             * @see AuthorizationResponseIssChecking
             */
            fun withAuthResponseIssChecking(authResponseIssChecking: AuthorizationResponseIssChecking) = apply {
                this.authResponseIssChecking = authResponseIssChecking
            }

            /**
             * Build the [Config]
             * @return the [Config]
             */
            fun build(): Config {
                val clientAuthenticationType =
                    checkNotNull(clientAuthenticationType) { "client authentication is required" }
                val authFlowRedirectionURI =
                    checkNotNull(authFlowRedirectionURI) { "authFlowRedirectionURI is required" }

                @Suppress("DEPRECATION")
                val resolvedProfile = issuanceProofProfile
                    ?: proofTypes?.toIssuanceProofProfile()
                    ?: IssuanceProofProfile.Etsi

                return Config(
                    authorizationHandler = authorizationHandler,
                    clientAuthenticationType = clientAuthenticationType,
                    authFlowRedirectionURI = authFlowRedirectionURI,
                    dpopConfig = dpopConfig,
                    parUsage = parUsage,
                    issuanceMetadataStorage = issuanceMetadataStorage,
                    responseEncryptionConfig = responseEncryptionConfig,
                    supportedCredentialReusePolicies = supportedCredentialReusePolicies,
                    issuanceProofProfile = resolvedProfile,
                    authResponseIssChecking = authResponseIssChecking,
                )
            }
        }
    }
}