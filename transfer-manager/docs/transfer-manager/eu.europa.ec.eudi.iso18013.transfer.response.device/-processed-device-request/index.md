//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response.device](../index.md)/[ProcessedDeviceRequest](index.md)

# ProcessedDeviceRequest

class [ProcessedDeviceRequest](index.md)(documentManager: DocumentManager, sessionTranscript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, readerAuthPolicy: [ReaderAuthPolicy](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/index.md), readerAuthFailed: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), zkSystemRepository: ZkSystemRepository? = null, zkResponsePolicy: [ZkResponsePolicy](../../eu.europa.ec.eudi.iso18013.transfer.zkp/-zk-response-policy/index.md) = ZkResponsePolicy.Strict, wrpRegistration: [WrpRegistrationInfo](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-info/index.md)? = null) : [RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md)

Implementation of [RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md) for ISO 18013-5 device requests.

Holds the parsed request state — the CredentialQueryResult tree plus the resolved Requester and optional TrustMetadata — and produces a signed `DeviceResponse` for the user-confirmed CredentialSelection via [generateResponse](generate-response.md).

`trustMetadata != null` means that the whole request is covered by trusted reader authentication: a trusted `readerAuthAll` signature, or a trusted `readerAuth` on every DocRequest.

#### Parameters

release

| | |
|---|---|
| wrpRegistration | the resolved relying party registration information; null when no registration validator is configured. Exposed through [Success.wrpRegistration](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/wrp-registration.md). |

## Constructors

| | |
|---|---|
| [ProcessedDeviceRequest](-processed-device-request.md) | [release]<br>constructor(documentManager: DocumentManager, sessionTranscript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, readerAuthPolicy: [ReaderAuthPolicy](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/index.md), readerAuthFailed: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), zkSystemRepository: ZkSystemRepository? = null, zkResponsePolicy: [ZkResponsePolicy](../../eu.europa.ec.eudi.iso18013.transfer.zkp/-zk-response-policy/index.md) = ZkResponsePolicy.Strict, wrpRegistration: [WrpRegistrationInfo](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-info/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [presentmentData](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/presentment-data.md) | [release]<br>val [presentmentData](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/presentment-data.md): CredentialQueryResult<br>candidate credentials and claims that satisfy the request — used by the wallet UI to drive consent and selection. |
| [presentmentSelections](presentment-selections.md) | [release]<br>open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt;<br>One option containing every credential the wallet has for the request. The consent UI shows them on a single screen; the user can select which credentials to share before [generateResponse](generate-response.md) is called. |
| [requester](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/requester.md) | [release]<br>val [requester](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/requester.md): Requester<br>the entity that issued the request (cert chain, optional appId/origin). |
| [trustMetadata](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/trust-metadata.md) | [release]<br>val [trustMetadata](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/trust-metadata.md): TrustMetadata?<br>metadata about the requester when its identity was successfully validated against the configured trust store; `null` for untrusted or unverified requesters. |
| [wrpRegistration](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/wrp-registration.md) | [release]<br>val [wrpRegistration](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/wrp-registration.md): [WrpRegistrationInfo](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-info/index.md)?<br>the relying party registration information resolved for the request; `null` when no registration validator is configured. Common to every transport. |

## Functions

| Name | Summary |
|---|---|
| [generateResponse](generate-response.md) | [release]<br>open suspend override fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt; = emptyMap()): [ResponseResult](../../eu.europa.ec.eudi.iso18013.transfer.response/-response-result/index.md)<br>Generate the device response for the user-confirmed [selection](generate-response.md). |
| [getOrNull](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/get-or-null.md) | [release]<br>open fun [getOrNull](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/get-or-null.md)(): [RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md)?<br>Returns the processed request or null. |
| [getOrThrow](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/get-or-throw.md) | [release]<br>open fun [getOrThrow](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/get-or-throw.md)(): [RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md)<br>Returns the processed request or throws the error. |
| [toKotlinResult](../../eu.europa.ec.eudi.iso18013.transfer/to-kotlin-result.md) | [release]<br>fun [RequestProcessor.ProcessedRequest](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/index.md).[toKotlinResult](../../eu.europa.ec.eudi.iso18013.transfer/to-kotlin-result.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md)&gt;<br>Converts a [RequestProcessor.ProcessedRequest](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/index.md) to a [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) of [RequestProcessor.ProcessedRequest.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/index.md) |