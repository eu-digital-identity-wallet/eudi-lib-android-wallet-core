//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.isomdoc](../index.md)/[ProcessedIsoMdocDCAPIRequest](index.md)

# ProcessedIsoMdocDCAPIRequest

class [ProcessedIsoMdocDCAPIRequest](index.md)(processedDeviceRequest: ProcessedDeviceRequest, providerGetCredentialRequest: [ProviderGetCredentialRequest](https://developer.android.com/reference/kotlin/androidx/credentials/provider/ProviderGetCredentialRequest.html), val origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), presentmentData: PresentmentData, requester: Requester, trustMetadata: TrustMetadata?, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : RequestProcessor.ProcessedRequest.Success

Generates the response for an ISO mdoc Digital Credential API request, following the `org-iso-mdoc` protocol of ISO/IEC TS 18013-7:2025 Annex C.

It delegates device-response generation to the wrapped ProcessedDeviceRequest and then encrypts the result for the verifier. The exposed presentmentData is already narrowed to the selected credential(s), so consent only covers what the user chose. In [eu.europa.ec.eudi.wallet.dcapi.SelectedDocumentMismatchException.alternatives](../../eu.europa.ec.eudi.wallet.dcapi/-selected-document-mismatch-exception/alternatives.md) it has all the matching credentials.

#### Parameters

release

| | |
|---|---|
| processedDeviceRequest | the underlying ISO 18013-5 request, which generates the signed device response. |
| providerGetCredentialRequest | the original request, used to read the verifier's encryption key and to build the response intent. |
| origin | the resolved verifier origin. |
| presentmentData | the credentials offered for consent. |
| requester | information about the verifier making the request. |
| trustMetadata | trust information about the verifier, when available. |
| logger | optional logger. |

## Constructors

| | |
|---|---|
| [ProcessedIsoMdocDCAPIRequest](-processed-iso-mdoc-d-c-a-p-i-request.md) | [release]<br>constructor(processedDeviceRequest: ProcessedDeviceRequest, providerGetCredentialRequest: [ProviderGetCredentialRequest](https://developer.android.com/reference/kotlin/androidx/credentials/provider/ProviderGetCredentialRequest.html), origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), presentmentData: PresentmentData, requester: Requester, trustMetadata: TrustMetadata?, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [origin](origin.md) | [release]<br>val [origin](origin.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [presentmentData](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1450764160%2FProperties%2F-946843593) | [release]<br>val [presentmentData](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1450764160%2FProperties%2F-946843593): PresentmentData |
| [presentmentSelections](index.md#-1980833885%2FProperties%2F-946843593) | [release]<br>open val [presentmentSelections](index.md#-1980833885%2FProperties%2F-946843593): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;PresentmentSelection&gt; |
| [requester](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1004817785%2FProperties%2F-946843593) | [release]<br>val [requester](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1004817785%2FProperties%2F-946843593): Requester |
| [trustMetadata](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1062869060%2FProperties%2F-946843593) | [release]<br>val [trustMetadata](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1062869060%2FProperties%2F-946843593): TrustMetadata? |
| [wrpRegistration](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1637206901%2FProperties%2F-946843593) | [release]<br>val [wrpRegistration](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1637206901%2FProperties%2F-946843593): WrpRegistrationInfo? |

## Functions

| Name | Summary |
|---|---|
| [generateResponse](generate-response.md) | [release]<br>open suspend override fun [generateResponse](generate-response.md)(selection: PresentmentSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;): ResponseResult |
| [getOrNull](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1268647320%2FFunctions%2F-946843593) | [release]<br>open fun [getOrNull](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1268647320%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success? |
| [getOrThrow](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-927339947%2FFunctions%2F-946843593) | [release]<br>open fun [getOrThrow](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-927339947%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success |