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

package eu.europa.ec.eudi.iso18013.transfer

import android.content.Context
import android.util.Log
import androidx.annotation.VisibleForTesting
import com.android.identity.android.mdoc.deviceretrieval.DeviceRetrievalHelper
import eu.europa.ec.eudi.iso18013.transfer.engagement.DeviceRetrievalMethod
import eu.europa.ec.eudi.iso18013.transfer.engagement.NfcEngagementService
import eu.europa.ec.eudi.iso18013.transfer.internal.QrEngagement
import eu.europa.ec.eudi.iso18013.transfer.internal.TAG
import eu.europa.ec.eudi.iso18013.transfer.internal.stopPresentation
import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.iso18013.transfer.response.WrpRegistrationValidator
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.Response
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceRequest
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceRequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceResponse
import eu.europa.ec.eudi.iso18013.transfer.zkp.ZkResponsePolicy
import eu.europa.ec.eudi.wallet.document.DocumentManager
import kotlinx.coroutines.runBlocking
import org.multipaz.mdoc.zkp.ZkSystemRepository
import org.multipaz.util.Constants

/**
 * Transfer Manager class used for performing device engagement and data retrieval
 * for ISO 18013-5 standard.
 *
 * @property retrievalMethods list of device retrieval methods to be used for the transfer
 *
 * @constructor Create a Transfer Manager
 * @param context application context
 * @param requestProcessor request processor for processing the device request and generating the response
 * @param retrievalMethods list of device retrieval methods to be used for the transfer
 */
class TransferManagerImpl @JvmOverloads constructor(
    context: Context,
    override val requestProcessor: RequestProcessor,
    retrievalMethods: List<DeviceRetrievalMethod>? = null,
) : TransferManager {
    private val context = context.applicationContext

    /**
     * Device retrieval helper instance
     */
    @JvmSynthetic
    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    @Volatile
    internal var deviceRetrievalHelper: DeviceRetrievalHelper? = null

    /**
     * QR engagement instance
     */
    @JvmSynthetic
    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    internal var qrEngagement: QrEngagement? = null

    /**
     * Flag to check if the transfer has started
     */
    @JvmSynthetic
    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    internal var hasStarted = false

    /**
     * List of device retrieval methods
     */
    var retrievalMethods: List<DeviceRetrievalMethod> =
        retrievalMethods?.let { listOf(*it.toTypedArray()) } ?: emptyList()
        private set(value) {
            field = listOf(*value.toTypedArray())
        }

    /**
     * List of transfer event listeners
     */
    @JvmSynthetic
    @VisibleForTesting(otherwise = VisibleForTesting.PRIVATE)
    internal val transferEventListeners = mutableListOf<TransferEvent.Listener>()

    /**
     * Add a transfer event listener
     * @param listener a transfer event listener
     * @return instance of [TransferManager]
     */
    override fun addTransferEventListener(listener: TransferEvent.Listener) = apply {
        transferEventListeners.add(listener)
    }

    /**
     * Remove a transfer event listener
     * @param listener a transfer event listener
     * @return instance of [TransferManager]
     */
    override fun removeTransferEventListener(listener: TransferEvent.Listener) = apply {
        transferEventListeners.remove(listener)
    }

    /**
     * Remove all transfer event listeners
     * @return instance of [TransferManager]
     */
    override fun removeAllTransferEventListeners() = apply {
        transferEventListeners.clear()
    }

    /**
     * Set retrieval methods
     * @param retrievalMethods list of device retrieval methods
     * @return instance of [TransferManager]
     */
    override fun setRetrievalMethods(retrievalMethods: List<DeviceRetrievalMethod>) = apply {
        this.retrievalMethods = retrievalMethods
    }

    /**
     * Starts the QR Engagement and generates the QR code
     * Once the QR code is ready, the event [TransferEvent.QrEngagementReady] will be triggered
     * If the transfer has already started, an error event will be triggered
     * with a [QrEngagementNotStartedException] containing the message "Transfer has already started."
     * If a presentation session is active, for example one started from an NFC engagement,
     * an error event will be triggered with a [QrEngagementNotStartedException] containing the message
     * "A presentation session is active."; call [stopPresentation] to end it first.
     * In both cases the active session, if any, is not affected.
     * @see TransferEvent.QrEngagementReady
     * @see TransferEvent.Error
     */
    override fun startQrEngagement() {
        if (hasStarted) {
            Log.d(this.TAG, TRANSFER_STARTED_MSG)
            transferEventListeners.onTransferEvent(
                TransferEvent.Error(
                    QrEngagementNotStartedException(
                        TRANSFER_STARTED_MSG
                    )
                )
            )
            return
        }
        // A connection is not accepted while a session is active, so a QR engagement would be
        // unusable. The session must be stopped first.
        if (deviceRetrievalHelper != null) {
            Log.d(this.TAG, SESSION_ACTIVE_MSG)
            transferEventListeners.onTransferEvent(
                TransferEvent.Error(
                    QrEngagementNotStartedException(
                        SESSION_ACTIVE_MSG
                    )
                )
            )
            return
        }
        qrEngagement = QrEngagement(
            context = context,
            retrievalMethods = retrievalMethods,
            isPresentationActive = { deviceRetrievalHelper != null },
            onQrEngagementReady = { qrCode ->
                transferEventListeners.onTransferEvent(
                    TransferEvent.QrEngagementReady(qrCode),
                )
            },
            onConnecting = {
                transferEventListeners.onTransferEvent(TransferEvent.Connecting)
            },
            onDeviceRetrievalHelperReady = { deviceRetrievalHelper ->
                this.deviceRetrievalHelper = deviceRetrievalHelper
                transferEventListeners.onTransferEvent(TransferEvent.Connected)
            },
            onNewDeviceRequest = { deviceRetrievalHelper, deviceRequestBytes ->
                // The session transcript of the connection that received the request
                val deviceRequest = DeviceRequest(
                    deviceRequestBytes,
                    deviceRetrievalHelper.sessionTranscript
                )
                transferEventListeners.onTransferEvent(
                    TransferEvent.RequestReceived(
                        processedRequest = runBlocking {
                            requestProcessor.process(deviceRequest)
                        },
                        request = deviceRequest
                    )
                )
            },
            onDisconnected = {
                transferEventListeners.onTransferEvent(TransferEvent.Disconnected)
            },
            onSessionEnded = { deviceRetrievalHelper -> endSession(deviceRetrievalHelper) },
            onCommunicationError = ::onCommunicationError,
        ).apply { configure() }
        hasStarted = true
    }

    /**
     * Sets up NFC engagement with the provided service
     * Note: This method is only for internal use and should not be called by the app
     * @param service the NFC engagement service
     * @return instance of [TransferManager]
     */
    override fun setupNfcEngagement(service: NfcEngagementService) = apply {
        service.apply {
            retrievalMethods = this@TransferManagerImpl.retrievalMethods
            isPresentationActive = { this@TransferManagerImpl.deviceRetrievalHelper != null }
            onConnecting = {
                transferEventListeners.onTransferEvent(TransferEvent.Connecting)
            }
            onDeviceRetrievalHelperReady = { deviceRetrievalHelper ->
                this@TransferManagerImpl.deviceRetrievalHelper = deviceRetrievalHelper
                transferEventListeners.onTransferEvent(TransferEvent.Connected)
            }
            onNewDeviceRequest = { deviceRetrievalHelper, deviceRequestBytes ->
                // The session transcript of the connection that received the request
                val deviceRequest = DeviceRequest(
                    deviceRequestBytes,
                    deviceRetrievalHelper.sessionTranscript
                )
                transferEventListeners.onTransferEvent(
                    TransferEvent.RequestReceived(
                        processedRequest = runBlocking {
                            requestProcessor.process(deviceRequest)
                        },
                        request = deviceRequest
                    )
                )
            }
            onDisconnected = {
                transferEventListeners.onTransferEvent(TransferEvent.Disconnected)
            }
            onSessionEnded = { deviceRetrievalHelper ->
                this@TransferManagerImpl.endSession(deviceRetrievalHelper)
            }
            onCommunicationError = this@TransferManagerImpl::onCommunicationError
        }
    }

    private fun onCommunicationError(error: Throwable) {
        Log.d(this.TAG, "onError: ${error.message}")
        val cause = if (error.isMultipazPeerDisconnect()) PeerDisconnectedException(error) else error
        transferEventListeners.onTransferEvent(TransferEvent.Error(cause))
    }

    private fun Throwable.isMultipazPeerDisconnect(): Boolean =
        // Multipaz 0.101.0 reports this condition as a plain Error.
        javaClass == Error::class.java && message == "Peer disconnected without proper session termination"

    /**
     * Sends the response bytes to the connected mdoc verifier and terminates the session.
     *
     * **Note:** Each session supports a single request-response cycle.
     * Sending a response terminates the presentation session;
     * start a new session to perform another exchange. This is conformant
     * with ISO/IEC 18013-5:2021 §9.1.1.4, which makes additional
     * exchanges optional, not required.
     *
     * To generate the response, use the [eu.europa.ec.eudi.iso18013.transfer.response.device.ProcessedDeviceRequest.generateResponse]
     * that is provided by the [eu.europa.ec.eudi.iso18013.transfer.TransferEvent.RequestReceived] event.
     *
     * The response is sent only to the session of the request it was generated for. When there is
     * no active session, or the response was generated for another session, nothing is sent and
     * [TransferEvent.Error] is triggered with a [ResponseNotSentException]. The active session, if
     * any, is not affected.
     *
     * After the response is sent, connections from other mdoc verifiers are not accepted until the
     * mdoc verifier disconnects or [stopPresentation] is called.
     * @param response the response to send
     * @throws IllegalArgumentException if the response is not a [DeviceResponse]
     */
    override fun sendResponse(response: Response) {
        require(response is DeviceResponse) { "Response must be a DeviceResponse" }
        val helper = deviceRetrievalHelper
        if (helper == null) {
            transferEventListeners.onTransferEvent(
                TransferEvent.Error(ResponseNotSentException("No active presentation session"))
            )
            return
        }
        val sessionTranscript = runCatching { helper.sessionTranscript }.getOrNull()
        if (!sessionTranscript.contentEquals(response.sessionTranscriptBytes)) {
            transferEventListeners.onTransferEvent(
                TransferEvent.Error(
                    ResponseNotSentException("The response was generated for another presentation session")
                )
            )
            return
        }
        helper.sendDeviceResponse(
            response.deviceResponseBytes,
            Constants.SESSION_DATA_STATUS_SESSION_TERMINATION
        )
        transferEventListeners.onTransferEvent(TransferEvent.ResponseSent)
    }

    /**
     * Closes the connection and clears the data of the session
     * Also, sends a termination message if there is a connected mdoc verifier
     *
     * @param sendSessionTerminationMessage Whether to send session termination message.
     * @param useTransportSpecificSessionTermination Whether to use transport-specific session
     */
    override fun stopPresentation(
        sendSessionTerminationMessage: Boolean,
        useTransportSpecificSessionTermination: Boolean,
    ) {
        deviceRetrievalHelper?.stopPresentation(
            sendSessionTerminationMessage,
            useTransportSpecificSessionTermination,
        )
        disconnect()
    }

    /**
     * Releases the active session when [deviceRetrievalHelper] is its connection, so that a new
     * connection can be accepted. The connection of an earlier session does not release a newer one.
     */
    private fun endSession(deviceRetrievalHelper: DeviceRetrievalHelper) {
        if (this.deviceRetrievalHelper === deviceRetrievalHelper) {
            this.deviceRetrievalHelper = null
        }
    }

    /**
     * Disconnects the current session and clears the engagement objects
     */
    private fun disconnect() {
        qrEngagement?.close()
        destroy()
    }

    /**
     * Destroys the current session and clears the engagement objects
     */
    private fun destroy() {
        deviceRetrievalHelper = null
        qrEngagement = null
        hasStarted = false
    }

    /**
     * Companion object for creating a new instance of [TransferManager]
     */
    companion object {
        private const val TRANSFER_STARTED_MSG = "Transfer has already started."
        private const val SESSION_ACTIVE_MSG = "A presentation session is active."

        /**
         * Extension function to trigger transfer events for each listener in the collection
         *
         * @param event the transfer event to be triggered
         */
        private fun Collection<TransferEvent.Listener>.onTransferEvent(event: TransferEvent) {
            forEach { it.onTransferEvent(event) }
        }

        /**
         * Create a new instance of [TransferManager]
         */
        operator fun invoke(context: Context, builder: Builder.() -> Unit): TransferManagerImpl {
            val builder = Builder(context).apply(builder)
            return builder.build()
        }
    }

    /**
     * Builder class for instantiating a [TransferManager] implementation
     *
     * @property documentManager document manager instance
     * @property readerAuthPolicy reader authentication policy (carries the trust store)
     * @property retrievalMethods list of device retrieval methods
     * @property zkSystemRepository ZK system repository instance
     * @property zkResponsePolicy ZK response policy
     * @constructor
     * @param context
     */
    class Builder(context: Context) {
        private val context = context.applicationContext
        var documentManager: DocumentManager? = null
        lateinit var readerAuthPolicy: ReaderAuthPolicy
        var retrievalMethods: List<DeviceRetrievalMethod>? = null
        var zkSystemRepository: ZkSystemRepository? = null
        var zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict
        var wrpRegistrationValidator: WrpRegistrationValidator? = null

        /**
         * Document manager instance that will be used to retrieve the requested documents
         * @param documentManager
         */
        fun documentManager(documentManager: DocumentManager) = apply {
            this.documentManager = documentManager
        }

        /**
         * Policy for enforcing reader authentication results during response generation.
         * The trust store is embedded in the policy.
         * @param readerAuthPolicy the reader authentication policy
         */
        fun readerAuthPolicy(readerAuthPolicy: ReaderAuthPolicy) = apply {
            this.readerAuthPolicy = readerAuthPolicy
        }

        /**
         * Retrieval methods that will be used to retrieve the device request from the mdoc verifier
         * @param retrievalMethods
         */
        fun retrievalMethods(retrievalMethods: List<DeviceRetrievalMethod>) =
            apply { this.retrievalMethods = retrievalMethods }

        /**
         * ZK system repository that holds the zero-knowledge proof systems
         * @param zkSystemRepository
         */
        fun zkSystemRepository(zkSystemRepository: ZkSystemRepository) = apply {
            this.zkSystemRepository = zkSystemRepository
        }

        /**
         * ZK response policy that determines behavior when ZK proof generation fails.
         * Defaults to [ZkResponsePolicy.Strict] to prevent unintended full disclosure.
         * @param zkResponsePolicy
         */
        fun zkResponsePolicy(zkResponsePolicy: ZkResponsePolicy) = apply {
            this.zkResponsePolicy = zkResponsePolicy
        }

        /**
         * Validator for the relying party registration certificate carried in device requests.
         * @param wrpRegistrationValidator
         */
        fun wrpRegistrationValidator(wrpRegistrationValidator: WrpRegistrationValidator?) = apply {
            this.wrpRegistrationValidator = wrpRegistrationValidator
        }

        /**
         * Build a [eu.europa.ec.eudi.iso18013.transfer.TransferManagerImpl] instance
         * with [DeviceRequestProcessor] instance
         * @return [eu.europa.ec.eudi.iso18013.transfer.TransferManagerImpl]
         */
        fun build(): TransferManagerImpl {
            requireNotNull(documentManager) { "Document manager must be provided" }
            return TransferManagerImpl(
                context = context,
                requestProcessor = DeviceRequestProcessor(
                    documentManager = documentManager!!,
                    readerAuthPolicy = readerAuthPolicy,
                    zkSystemRepository = zkSystemRepository,
                    zkResponsePolicy = zkResponsePolicy,
                    wrpRegistrationValidator = wrpRegistrationValidator
                ),
                retrievalMethods = retrievalMethods ?: emptyList()
            )
        }
    }
}
