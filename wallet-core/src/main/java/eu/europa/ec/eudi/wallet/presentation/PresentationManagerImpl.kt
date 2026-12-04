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

package eu.europa.ec.eudi.wallet.presentation

import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.credentials.provider.PendingIntentHandler
import eu.europa.ec.eudi.iso18013.transfer.TransferEvent
import eu.europa.ec.eudi.iso18013.transfer.TransferManager
import eu.europa.ec.eudi.iso18013.transfer.engagement.NfcEngagementService
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.Response
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceRequest
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceResponse
import eu.europa.ec.eudi.wallet.dcapi.DCAPIManager
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRequest
import eu.europa.ec.eudi.wallet.dcapi.DCAPIResponse
import eu.europa.ec.eudi.wallet.presentation.SessionTerminationFlag.Companion.SEND_SESSION_TERMINATION_MESSAGE
import eu.europa.ec.eudi.wallet.presentation.SessionTerminationFlag.Companion.USE_TRANSPORT_SPECIFIC_SESSION_TERMINATION
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpManager
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpRequest
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.annotations.VisibleForTesting

/**
 * Implementation of the [PresentationManager] interface based on the [TransferManager],
 * [OpenId4VpManager], [DCAPIManager] implementations.
 * @property nfcEngagementServiceClass the NFC engagement service class
 */
class PresentationManagerImpl @JvmOverloads constructor(
    @VisibleForTesting internal val transferManager: TransferManager,
    @VisibleForTesting internal val openId4vpManager: OpenId4VpManager? = null,
    @VisibleForTesting internal val dcapiManager: DCAPIManager? = null,
    override val nfcEngagementServiceClass: Class<out NfcEngagementService>? = null,
) : PresentationManager {

    override fun addTransferEventListener(listener: TransferEvent.Listener) = apply {
        transferManager.addTransferEventListener(listener)
        openId4vpManager?.addTransferEventListener(listener)
        dcapiManager?.addTransferEventListener(listener)
    }

    override fun removeAllTransferEventListeners() = apply {
        transferManager.removeAllTransferEventListeners()
        openId4vpManager?.removeAllTransferEventListeners()
        dcapiManager?.removeAllTransferEventListeners()
    }

    override fun removeTransferEventListener(listener: TransferEvent.Listener) = apply {
        transferManager.removeTransferEventListener(listener)
        openId4vpManager?.removeTransferEventListener(listener)
        dcapiManager?.removeTransferEventListener(listener)
    }

    override fun startProximityPresentation() {
        transferManager.startQrEngagement()
    }

    @Deprecated("Use startRemotePresentation(uri: Uri)")
    override fun startRemotePresentation(intent: Intent) {
        val uri = intent.data ?: throw IllegalArgumentException("Intent data is missing")
        when {
            true == openId4vpManager?.config?.schemes?.contains(uri.scheme) ->
                openId4vpManager.resolveRequestUri(uri.toString())

            else -> error("Not supported scheme")
        }
    }

    override fun startRemotePresentation(uri: Uri, refererUrl: String?) {
        openId4vpManager
            ?.takeIf { it.config.schemes.contains(uri.scheme) }
            ?.resolveRequestUri(uri.toString())
            ?: error("Not supported scheme")
    }

    override fun startDCAPIPresentation(intent: Intent) {
        dcapiManager?.let {
            val request =
                PendingIntentHandler.retrieveProviderGetCredentialRequest(intent)
            if (request != null) {
                it.resolveRequest(DCAPIRequest(request))
            }
        } ?: throw IllegalStateException("DCAPIManager is not initialized, check the configuration")
    }

    override fun enableNFCEngagement(
        activity: ComponentActivity,
    ) = apply {
        NfcEngagementService.enable(activity, nfcEngagementServiceClass)
    }

    override fun disableNFCEngagement(activity: ComponentActivity) = apply {
        NfcEngagementService.disable(activity)
    }

    override fun sendResponse(response: Response) {
        when (response) {
            is DeviceResponse -> transferManager.sendResponse(response)

            is OpenId4VpResponse -> openId4vpManager?.sendResponse(response)

            is DCAPIResponse -> dcapiManager?.sendResponse(response)

            else -> error("Unable to determine the presentation mode")
        }
    }

    // The processors read the document and key stores with blocking calls.
    override suspend fun reprocessRequest(request: Request): RequestProcessor.ProcessedRequest =
        withContext(Dispatchers.IO) { reprocess(request) }

    private suspend fun reprocess(request: Request): RequestProcessor.ProcessedRequest =
        when {
            request is OpenId4VpRequest && openId4vpManager != null ->
                openId4vpManager.requestProcessor.process(request)

            request is DeviceRequest -> transferManager.requestProcessor.process(request)

            else -> RequestProcessor.ProcessedRequest.Failure(
                UnsupportedOperationException(
                    "Reprocessing ${request::class.simpleName} is not supported"
                )
            )
        }

    override fun stopProximityPresentation(@SessionTerminationFlag flags: Int) {
        transferManager.stopPresentation(
            sendSessionTerminationMessage = flags and SEND_SESSION_TERMINATION_MESSAGE != 0,
            useTransportSpecificSessionTermination = flags and USE_TRANSPORT_SPECIFIC_SESSION_TERMINATION != 0
        )
    }

    override fun stopRemotePresentation() {
        openId4vpManager?.stop()
    }

    override fun rejectRemotePresentation() {
        openId4vpManager?.reject()
    }

    companion object

}