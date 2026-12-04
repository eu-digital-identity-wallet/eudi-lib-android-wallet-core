//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer](../index.md)/[QrEngagementNotStartedException](index.md)

# QrEngagementNotStartedException

class [QrEngagementNotStartedException](index.md)(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [IllegalStateException](https://developer.android.com/reference/kotlin/java/lang/IllegalStateException.html)

The error of the [TransferEvent.Error](../-transfer-event/-error/index.md) triggered when [TransferManager.startQrEngagement](../-transfer-manager/start-qr-engagement.md) does not start a QR engagement, because a transfer has already started or a presentation session is active. The active session, if any, is not affected.

#### Parameters

release

| | |
|---|---|
| message | the reason the QR engagement was not started |

## Constructors

| | |
|---|---|
| [QrEngagementNotStartedException](-qr-engagement-not-started-exception.md) | [release]<br>constructor(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [cause](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy-exception/index.md#-654012527%2FProperties%2F1715836493) | [release]<br>open val [cause](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy-exception/index.md#-654012527%2FProperties%2F1715836493): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy-exception/index.md#1824300659%2FProperties%2F1715836493) | [release]<br>open val [message](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy-exception/index.md#1824300659%2FProperties%2F1715836493): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |