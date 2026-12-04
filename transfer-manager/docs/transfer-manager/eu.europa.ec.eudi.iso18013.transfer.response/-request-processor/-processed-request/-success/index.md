//[transfer-manager](../../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../../index.md)/[RequestProcessor](../../index.md)/[ProcessedRequest](../index.md)/[Success](index.md)

# Success

abstract class [Success](index.md)(val presentmentData: CredentialQueryResult, val requester: Requester, val trustMetadata: TrustMetadata?, val wrpRegistration: [WrpRegistrationInfo](../../../-wrp-registration-info/index.md)? = null) : [RequestProcessor.ProcessedRequest](../index.md)

The request processing was successful.

#### Inheritors

| |
|---|
| [ProcessedDeviceRequest](../../../../eu.europa.ec.eudi.iso18013.transfer.response.device/-processed-device-request/index.md) |

## Constructors

| | |
|---|---|
| [Success](-success.md) | [release]<br>constructor(presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, wrpRegistration: [WrpRegistrationInfo](../../../-wrp-registration-info/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [presentmentData](presentment-data.md) | [release]<br>val [presentmentData](presentment-data.md): CredentialQueryResult<br>candidate credentials and claims that satisfy the request — used by the wallet UI to drive consent and selection. |
| [presentmentSelections](presentment-selections.md) | [release]<br>open val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt;<br>The list of options the user can choose from in the consent UI. Each entry groups the credentials that would be shared if the user picks it; pass the chosen one to [generateResponse](generate-response.md). |
| [requester](requester.md) | [release]<br>val [requester](requester.md): Requester<br>the entity that issued the request (cert chain, optional appId/origin). |
| [trustMetadata](trust-metadata.md) | [release]<br>val [trustMetadata](trust-metadata.md): TrustMetadata?<br>metadata about the requester when its identity was successfully validated against the configured trust store; `null` for untrusted or unverified requesters. |
| [wrpRegistration](wrp-registration.md) | [release]<br>val [wrpRegistration](wrp-registration.md): [WrpRegistrationInfo](../../../-wrp-registration-info/index.md)?<br>the relying party registration information resolved for the request; `null` when no registration validator is configured. Common to every transport. |

## Functions

| Name | Summary |
|---|---|
| [generateResponse](generate-response.md) | [release]<br>abstract suspend fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt; = emptyMap()): [ResponseResult](../../../-response-result/index.md)<br>Generates the response for the user-confirmed selection. |
| [getOrNull](../get-or-null.md) | [release]<br>open fun [getOrNull](../get-or-null.md)(): [RequestProcessor.ProcessedRequest.Success](index.md)?<br>Returns the processed request or null. |
| [getOrThrow](../get-or-throw.md) | [release]<br>open fun [getOrThrow](../get-or-throw.md)(): [RequestProcessor.ProcessedRequest.Success](index.md)<br>Returns the processed request or throws the error. |
| [toKotlinResult](../../../../eu.europa.ec.eudi.iso18013.transfer/to-kotlin-result.md) | [release]<br>fun [RequestProcessor.ProcessedRequest](../index.md).[toKotlinResult](../../../../eu.europa.ec.eudi.iso18013.transfer/to-kotlin-result.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[RequestProcessor.ProcessedRequest.Success](index.md)&gt;<br>Converts a [RequestProcessor.ProcessedRequest](../index.md) to a [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) of [RequestProcessor.ProcessedRequest.Success](index.md) |