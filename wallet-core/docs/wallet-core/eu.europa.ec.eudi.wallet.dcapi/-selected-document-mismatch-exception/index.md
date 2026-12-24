//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[SelectedDocumentMismatchException](index.md)

# SelectedDocumentMismatchException

class [SelectedDocumentMismatchException](index.md)(alternatives: RequestProcessor.ProcessedRequest.Success) : [DCAPIException](../-d-c-a-p-i-exception/index.md)

The documents selected in the credential picker do not satisfy the request, but the documents in the wallet do.

The app can show the error, as for any [DCAPIException](../-d-c-a-p-i-exception/index.md), or ask the user whether to continue with alternatives and then show them on its consent screen like any processed request.

#### Parameters

release

| | |
|---|---|
| alternatives | the request processed with all the documents in the wallet that match it. |

## Constructors

| | |
|---|---|
| [SelectedDocumentMismatchException](-selected-document-mismatch-exception.md) | [release]<br>constructor(alternatives: RequestProcessor.ProcessedRequest.Success) |

## Properties

| Name | Summary |
|---|---|
| [alternatives](alternatives.md) | [release]<br>@[Transient](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-transient/index.html)<br>val [alternatives](alternatives.md): RequestProcessor.ProcessedRequest.Success?<br>The request processed with all the documents in the wallet that match it, or `null` after Java serialization, for example in a `Bundle`. |
| [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |

## Functions

| Name | Summary |
|---|---|
| [toIntent](../-d-c-a-p-i-exception/to-intent.md) | [release]<br>fun [toIntent](../-d-c-a-p-i-exception/to-intent.md)(): [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html) |