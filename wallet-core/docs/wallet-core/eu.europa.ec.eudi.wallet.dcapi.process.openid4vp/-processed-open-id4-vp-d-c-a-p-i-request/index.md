//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.openid4vp](../index.md)/[ProcessedOpenId4VpDCAPIRequest](index.md)

# ProcessedOpenId4VpDCAPIRequest

class [ProcessedOpenId4VpDCAPIRequest](index.md)(inner: [ProcessedDcqlRequest](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md), openId4Vp: OpenId4Vp.OverDcAPI, origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), protocol: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : RequestProcessor.ProcessedRequest.Success

Generates the response for an OpenID4VP request over the Digital Credential API.

It wraps a [ProcessedDcqlRequest](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md), which builds the VP token, and then assembles the final response through the OpenID4VP library's Digital Credential API channel. For the `dc_api.jwt` response mode the library encrypts the response itself. The result is wrapped into a response intent for the system. Consent and credential selection are delegated to the wrapped request.

#### Parameters

release

| | |
|---|---|
| inner | the underlying DCQL request that builds the VP token. |
| openId4Vp | the OpenID4VP Digital Credential API channel used to assemble the response. |
| origin | the resolved verifier origin, used to bind the response to this request. |
| protocol | the resolved protocol identifier, echoed back in the response. |
| logger | optional logger. |

## Constructors

| | |
|---|---|
| [ProcessedOpenId4VpDCAPIRequest](-processed-open-id4-vp-d-c-a-p-i-request.md) | [release]<br>constructor(inner: [ProcessedDcqlRequest](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md), openId4Vp: OpenId4Vp.OverDcAPI, origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), protocol: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [presentmentData](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1450764160%2FProperties%2F-946843593) | [release]<br>val [presentmentData](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1450764160%2FProperties%2F-946843593): CredentialQueryResult |
| [presentmentSelections](presentment-selections.md) | [release]<br>open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt; |
| [requester](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1004817785%2FProperties%2F-946843593) | [release]<br>val [requester](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1004817785%2FProperties%2F-946843593): Requester |
| [trustMetadata](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1062869060%2FProperties%2F-946843593) | [release]<br>val [trustMetadata](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-1062869060%2FProperties%2F-946843593): TrustMetadata? |
| [wrpRegistration](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1637206901%2FProperties%2F-946843593) | [release]<br>val [wrpRegistration](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1637206901%2FProperties%2F-946843593): WrpRegistrationInfo? |

## Functions

| Name | Summary |
|---|---|
| [generateResponse](generate-response.md) | [release]<br>open suspend override fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;): ResponseResult |
| [getOrNull](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1268647320%2FFunctions%2F-946843593) | [release]<br>open fun [getOrNull](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#1268647320%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success? |
| [getOrThrow](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-927339947%2FFunctions%2F-946843593) | [release]<br>open fun [getOrThrow](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md#-927339947%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success |