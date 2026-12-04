//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer](../index.md)/[TransferManagerImpl](index.md)/[sendResponse](send-response.md)

# sendResponse

[release]\
open override fun [sendResponse](send-response.md)(response: [Response](../../eu.europa.ec.eudi.iso18013.transfer.response/-response/index.md))

Sends the response bytes to the connected mdoc verifier and terminates the session.

**Note:** Each session supports a single request-response cycle. Sending a response terminates the presentation session; start a new session to perform another exchange. This is conformant with ISO/IEC 18013-5:2021 §9.1.1.4, which makes additional exchanges optional, not required.

To generate the response, use the [eu.europa.ec.eudi.iso18013.transfer.response.device.ProcessedDeviceRequest.generateResponse](../../eu.europa.ec.eudi.iso18013.transfer.response.device/-processed-device-request/generate-response.md) that is provided by the [eu.europa.ec.eudi.iso18013.transfer.TransferEvent.RequestReceived](../-transfer-event/-request-received/index.md) event.

The response is sent only to the session of the request it was generated for. When there is no active session, or the response was generated for another session, nothing is sent and [TransferEvent.Error](../-transfer-event/-error/index.md) is triggered with a [ResponseNotSentException](../-response-not-sent-exception/index.md). The active session, if any, is not affected.

After the response is sent, connections from other mdoc verifiers are not accepted until the mdoc verifier disconnects or [stopPresentation](stop-presentation.md) is called.

#### Parameters

release

| | |
|---|---|
| response | the response to send |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if the response is not a [DeviceResponse](../../eu.europa.ec.eudi.iso18013.transfer.response.device/-device-response/index.md) |