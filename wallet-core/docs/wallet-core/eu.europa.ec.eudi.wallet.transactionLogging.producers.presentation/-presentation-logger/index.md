//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogger](index.md)

# PresentationLogger

class [PresentationLogger](index.md)(delegate: [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md), transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md)

Wraps a [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md) and logs presentation transactions. It intercepts sending responses and stopping presentations, recording the details through a [PresentationLogListener](../-presentation-log-listener/index.md).

#### Parameters

release

| | |
|---|---|
| transactionLogManager | records transaction logs. |
| logger | optional logger for internal errors. |

## Constructors

| | |
|---|---|
| [PresentationLogger](-presentation-logger.md) | [release]<br>constructor(delegate: [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md), transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [nfcEngagementServiceClass](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/nfc-engagement-service-class.md) | [release]<br>open override val [nfcEngagementServiceClass](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/nfc-engagement-service-class.md): [Class](https://developer.android.com/reference/kotlin/java/lang/Class.html)&lt;out NfcEngagementService&gt;? |

## Functions

| Name | Summary |
|---|---|
| [addTransferEventListener](index.md#-1321081126%2FFunctions%2F-946843593) | [release]<br>open override fun [addTransferEventListener](index.md#-1321081126%2FFunctions%2F-946843593)(listener: TransferEvent.Listener): TransferEvent.Listenable |
| [disableNFCEngagement](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/disable-n-f-c-engagement.md) | [release]<br>open override fun [disableNFCEngagement](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/disable-n-f-c-engagement.md)(activity: [ComponentActivity](https://developer.android.com/reference/kotlin/androidx/activity/ComponentActivity.html)): [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md)<br>Disable the NFC device engagement for the wallet. This method should be called in the activity's [ComponentActivity.onPause](https://developer.android.com/reference/kotlin/android/app/Activity.html#onpause) method. |
| [enableNFCEngagement](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/enable-n-f-c-engagement.md) | [release]<br>open override fun [enableNFCEngagement](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/enable-n-f-c-engagement.md)(activity: [ComponentActivity](https://developer.android.com/reference/kotlin/androidx/activity/ComponentActivity.html)): [PresentationManager](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md)<br>Enable the NFC device engagement for the wallet. This method should be called in the activity's [ComponentActivity.onResume](https://developer.android.com/reference/kotlin/android/app/Activity.html#onresume) method. |
| [rejectRemotePresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/reject-remote-presentation.md) | [release]<br>open override fun [rejectRemotePresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/reject-remote-presentation.md)()<br>Rejects the current remote presentation request. |
| [removeAllTransferEventListeners](remove-all-transfer-event-listeners.md) | [release]<br>open override fun [removeAllTransferEventListeners](remove-all-transfer-event-listeners.md)(): [PresentationLogger](index.md)<br>Removes all transfer event listeners and re-adds the internal transactionListener, so it stays active even when other listeners are cleared. |
| [removeTransferEventListener](index.md#1314902509%2FFunctions%2F-946843593) | [release]<br>open override fun [removeTransferEventListener](index.md#1314902509%2FFunctions%2F-946843593)(listener: TransferEvent.Listener): TransferEvent.Listenable |
| [sendResponse](send-response.md) | [release]<br>open override fun [sendResponse](send-response.md)(response: Response)<br>Sends a response and logs the outcome. On a send failure it logs the failure and re-throws. |
| [startDCAPIPresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-d-c-a-p-i-presentation.md) | [release]<br>open override fun [startDCAPIPresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-d-c-a-p-i-presentation.md)(intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html))<br>Starts the DCAPI presentation. This method is used to start the DCAPI presentation flow. |
| [startProximityPresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-proximity-presentation.md) | [release]<br>open override fun [startProximityPresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-proximity-presentation.md)()<br>Starts the proximity presentation. The QR code is available through the TransferEvent.QrEngagementReady event which is triggered almost immediately after calling this method. The wallet should display the QR code to the verifier in order to start the proximity presentation. |
| [startRemotePresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-remote-presentation.md) | [release]<br>open override fun [~~startRemotePresentation~~](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-remote-presentation.md)(intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html))<br>Start a remote presentation with the given intent The intent.data could either contain the URI of<br>[release]<br>open override fun [startRemotePresentation](../../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/start-remote-presentation.md)(uri: [Uri](https://developer.android.com/reference/kotlin/android/net/Uri.html), refererUrl: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)<br>Start a remote presentation with the given URI The URI could be either |
| [stopProximityPresentation](stop-proximity-presentation.md) | [release]<br>open override fun [stopProximityPresentation](stop-proximity-presentation.md)(flags: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = SEND_SESSION_TERMINATION_MESSAGE)<br>Stops the proximity presentation and finalizes logging via [PresentationLogListener.logStopped](../-presentation-log-listener/log-stopped.md). |
| [stopRemotePresentation](stop-remote-presentation.md) | [release]<br>open override fun [stopRemotePresentation](stop-remote-presentation.md)()<br>Stops the remote presentation and finalizes logging via [PresentationLogListener.logStopped](../-presentation-log-listener/log-stopped.md). |