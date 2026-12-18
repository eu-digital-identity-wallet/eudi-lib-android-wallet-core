/*
 * Copyright (c) 2024-2025 European Commission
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

import eu.europa.ec.eudi.wallet.dcapi.DCAPIException
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRequest
import eu.europa.ec.eudi.wallet.dcapi.SelectedDocumentMismatchException
import eu.europa.ec.eudi.wallet.dcapi.internal.*
import androidx.credentials.ExperimentalDigitalCredentialApi
import androidx.credentials.GetDigitalCredentialOption
import androidx.credentials.provider.ProviderGetCredentialRequest
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.openid4vp.OpenId4Vp
import eu.europa.ec.eudi.openid4vp.RegistrationCertificatePolicy
import eu.europa.ec.eudi.wallet.registration.relyingparty.ResolvedWrpRegistration
import eu.europa.ec.eudi.openid4vp.Resolution
import eu.europa.ec.eudi.openid4vp.asException
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.internal.e
import eu.europa.ec.eudi.wallet.internal.makeOpenId4VPConfig
import eu.europa.ec.eudi.wallet.internal.wrappedWithContentNegotiation
import eu.europa.ec.eudi.wallet.internal.wrappedWithLogging
import eu.europa.ec.eudi.wallet.logging.Logger
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpConfig
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpRequest
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpRequestException
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpRequestReaderTrust
import eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql.DcqlRequestProcessor
import eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql.ProcessedDcqlRequest
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

/**
 * Processes OpenID4VP requests for the Digital Credential API (DCAPI), for the
 * `openid4vp-v1-unsigned` and `openid4vp-v1-signed` protocols.
 *
 * It resolves the request through the OpenID4VP library's Digital Credential API channel and reuses
 * [DcqlRequestProcessor] for credential matching, since the resolved request carries a DCQL query.
 *
 * When the user selected documents in the credential picker, only those are offered. When they do
 * not satisfy the request, the result is a [RequestProcessor.ProcessedRequest.Failure] with a
 * [SelectedDocumentMismatchException] when other documents satisfy it, otherwise with a
 * [DCAPIException].
 *
 * @param openId4VpConfig the wallet's OpenID4VP configuration.
 * @param dcqlRequestProcessor the processor that matches the DCQL query against stored documents.
 * @param privilegedAllowlist allowlist of privileged callers permitted to set the request origin.
 * @param supportedProtocols the OpenID4VP protocols this processor will accept.
 * @param logger optional logger.
 */
class OpenId4VpDCAPIRequestProcessor(
    private val openId4VpConfig: OpenId4VpConfig,
    private val dcqlRequestProcessor: DcqlRequestProcessor,
    private val privilegedAllowlist: String,
    private val supportedProtocols: List<DCAPIProtocol>,
    private var logger: Logger? = null,
    private val registrationCertificatePolicy: RegistrationCertificatePolicy? = null
) : RequestProcessor {

    /**
     * Holds the registration certificate evaluation the OpenID4VP library policy produces while a
     * request is resolved, for [dcqlRequestProcessor] to reuse.
     */
    internal var resolvedRegistration: ResolvedWrpRegistration? = null

    override suspend fun process(request: Request): RequestProcessor.ProcessedRequest {
        require(request is DCAPIRequest) { "Request must be a DCAPIRequest" }
        logger?.d(TAG, "Processing OpenID4VP DC API request")
        resolvedRegistration?.clear()

        val credRequest = request.providerGetCredentialRequest
        val origin = credRequest.resolveOrigin(privilegedAllowlist)
        val (protocol, requestData) = credRequest.toOpenId4VpRequestData()
        logger?.d(TAG, "Resolved origin=$origin, protocol=$protocol")

        val readerTrust = OpenId4VpRequestReaderTrust(dcqlRequestProcessor.readerTrustStore)
        val openId4Vp = OpenId4Vp.overDcApi(
            openId4VPConfig = makeOpenId4VPConfig(
                openId4VpConfig,
                readerTrust,
                registrationCertificatePolicy
            )
        )

        return when (val resolution = openId4Vp.resolveRequestObject(protocol, origin, requestData)) {
            is Resolution.Invalid -> {
                logger?.e(TAG, "Invalid OpenID4VP DC API request: ${resolution.error}")
                RequestProcessor.ProcessedRequest.Failure(OpenId4VpRequestException(resolution.error))
            }

            is Resolution.Success -> {
                try {
                    openId4VpConfig.encryptionPolicy
                        .enforce(resolution.requestObject.responseMode)
                } catch (e: IllegalArgumentException) {
                    logger?.e(TAG, "EncryptionPolicy rejected DC-API request", e)
                    return RequestProcessor.ProcessedRequest.Failure(e)
                }

                // Fails the request when the wallet cannot confirm which certificate chain
                // authenticated the verifier.
                val readerAuthentication = try {
                    readerTrust.authenticationOf(resolution.requestObject.client)
                } catch (e: IllegalStateException) {
                    logger?.e(TAG, "No reader trust verdict for the DC-API request", e)
                    return RequestProcessor.ProcessedRequest.Failure(e)
                }

                logger?.d(TAG, "Resolved OpenID4VP DC API request (protocol=$protocol); delegating to DCQL processor")
                // The resolved request carries a DCQL query — reuse the shared DCQL processor.
                val processed = dcqlRequestProcessor.process(
                    OpenId4VpRequest(resolution.requestObject, readerAuthentication)
                )
                val dcql = processed as? ProcessedDcqlRequest ?: return processed

                val selectedIds = credRequest.selectedDocumentIds()
                val scoped = when {
                    selectedIds.isEmpty() -> {
                        logger?.d(TAG, "No OS picker selection; using all DCQL matches")
                        dcql
                    }

                    else -> {
                        val filtered = dcql.presentmentData.filterByCredentialIds(selectedIds)
                        if (filtered.useCases.isEmpty() || !dcql.presentmentData.isSatisfiedBy(selectedIds)) {
                            logger?.e(TAG, "OS-picker selection $selectedIds does not satisfy the request")
                            val error = if (dcql.presentmentData.useCases.isEmpty()) {
                                DCAPIException("The selected document does not satisfy the request")
                            } else {
                                // The request processed as when the picker selects no document.
                                SelectedDocumentMismatchException(
                                    alternatives = ProcessedOpenId4VpDCAPIRequest(
                                        inner = dcql,
                                        openId4Vp = openId4Vp,
                                        origin = origin,
                                        protocol = protocol,
                                        logger = logger,
                                        selectedDocumentIds = emptySet(),
                                    ),
                                )
                            }
                            return RequestProcessor.ProcessedRequest.Failure(error)
                        }
                        logger?.d(TAG, "Scoped DCQL presentment to picker selection: $selectedIds")
                        dcql.withPresentmentData(filtered)
                    }
                }

                ProcessedOpenId4VpDCAPIRequest(
                    inner = scoped,
                    openId4Vp = openId4Vp,
                    origin = origin,
                    protocol = protocol,
                    logger = logger,
                    selectedDocumentIds = selectedIds,
                )
            }
        }
    }

    @OptIn(ExperimentalDigitalCredentialApi::class)
    private fun ProviderGetCredentialRequest.toOpenId4VpRequestData(): Pair<String, JsonObject> {
        val (protocol, index) = resolveDcApiRequest(supportedProtocols)
        val option = credentialOptions[0] as GetDigitalCredentialOption
        val requestJson = Json.parseToJsonElement(option.requestJson).jsonObject
        val entry = requestJson.getValue(REQUESTS).jsonArray[index].jsonObject
        val data = entry.getValue(DATA).jsonObject
        return protocol to data
    }

    companion object {
        private const val TAG = "OpenId4VpDCAPIRequestProcessor"

        private val DefaultHttpClientFactory: () -> HttpClient = {
            HttpClient {
                install(ContentNegotiation) { json() }
                expectSuccess = true
            }
        }
    }
}
