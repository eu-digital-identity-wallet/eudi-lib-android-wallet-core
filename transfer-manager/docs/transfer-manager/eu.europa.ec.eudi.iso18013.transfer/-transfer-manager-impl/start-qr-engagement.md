//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer](../index.md)/[TransferManagerImpl](index.md)/[startQrEngagement](start-qr-engagement.md)

# startQrEngagement

[release]\
open override fun [startQrEngagement](start-qr-engagement.md)()

Starts the QR Engagement and generates the QR code Once the QR code is ready, the event [TransferEvent.QrEngagementReady](../-transfer-event/-qr-engagement-ready/index.md) will be triggered If the transfer has already started, an error event will be triggered with a [QrEngagementNotStartedException](../-qr-engagement-not-started-exception/index.md) containing the message &quot;Transfer has already started.&quot; If a presentation session is active, for example one started from an NFC engagement, an error event will be triggered with a [QrEngagementNotStartedException](../-qr-engagement-not-started-exception/index.md) containing the message &quot;A presentation session is active.&quot;; call [stopPresentation](stop-presentation.md) to end it first. In both cases the active session, if any, is not affected.

#### See also

| |
|---|
| [TransferEvent.QrEngagementReady](../-transfer-event/-qr-engagement-ready/index.md) |
| [TransferEvent.Error](../-transfer-event/-error/index.md) |