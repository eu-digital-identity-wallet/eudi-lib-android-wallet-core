//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[IsoMdocDCAPIResponse](index.md)

# IsoMdocDCAPIResponse

[release]\
data class [IsoMdocDCAPIResponse](index.md)(val deviceResponseBytes: DeviceResponseBytes, val documentIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;DocumentId&gt;, val intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)) : [DCAPIResponse](../-d-c-a-p-i-response/index.md)

Response for the ISO mdoc protocol (ISO/IEC TS 18013-7:2025 Annex C).

## Constructors

| | |
|---|---|
| [IsoMdocDCAPIResponse](-iso-mdoc-d-c-a-p-i-response.md) | [release]<br>constructor(deviceResponseBytes: DeviceResponseBytes, documentIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;DocumentId&gt;, intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)) |

## Properties

| Name | Summary |
|---|---|
| [deviceResponseBytes](device-response-bytes.md) | [release]<br>val [deviceResponseBytes](device-response-bytes.md): DeviceResponseBytes<br>the unencrypted ISO 18013-5 device response. |
| [documentIds](document-ids.md) | [release]<br>val [documentIds](document-ids.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;DocumentId&gt; |
| [intent](intent.md) | [release]<br>open override val [intent](intent.md): [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)<br>the result intent returned to the system, carrying the encrypted response. |

## Functions

| Name | Summary |
|---|---|
| [equals](equals.md) | [release]<br>open operator override fun [equals](equals.md)(other: [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [hashCode](hash-code.md) | [release]<br>open override fun [hashCode](hash-code.md)(): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |