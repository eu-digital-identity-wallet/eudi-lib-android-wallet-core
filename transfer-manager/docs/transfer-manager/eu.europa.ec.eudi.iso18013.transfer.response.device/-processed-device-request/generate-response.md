//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response.device](../index.md)/[ProcessedDeviceRequest](index.md)/[generateResponse](generate-response.md)

# generateResponse

[release]\
open suspend override fun [generateResponse](generate-response.md)(selection: PresentmentSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt; = emptyMap()): [ResponseResult](../../eu.europa.ec.eudi.iso18013.transfer.response/-response-result/index.md)

Generate the device response for the user-confirmed [selection](generate-response.md).

Behaviour:

- 
   The configured readerAuthPolicy is evaluated first. If it dictates that the     response must be skipped (e.g. [ReaderAuthPolicy.AlwaysRequire](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/-always-require/index.md) with no verified     reader trust), an empty [DeviceResponse](../-device-response/index.md) with `STATUS_GENERAL_ERROR` is returned     and no documents are signed.
- 
   Otherwise, each match in [selection](generate-response.md) is processed:
- - 
      the source must be PresentmentCredentialMatchSourceIso18013; other sources are skipped silently;
   - 
      the `Credential` is resolved back to its IssuedDocument;
   - 
      per-credential unlock data is looked up in [keyUnlockData](generate-response.md) keyed by       `match.credential.identifier`;
   - 
      if the verifier requested a ZK proof and a compatible system spec is available,       a ZK document is added — falling back to a regular response according to       zkResponsePolicy when proof generation fails;
   - 
      if the DocRequest sets `zkRequired`, only a ZKP response satisfies it: without a       compatible system spec, or when proof generation fails, the result is a       [ResponseResult.Failure](../../eu.europa.ec.eudi.iso18013.transfer.response/-response-result/-failure/index.md), whatever the zkResponsePolicy.

#### Return

a [ResponseResult.Success](../../eu.europa.ec.eudi.iso18013.transfer.response/-response-result/-success/index.md) wrapping the signed [DeviceResponse](../-device-response/index.md), or [ResponseResult.Failure](../../eu.europa.ec.eudi.iso18013.transfer.response/-response-result/-failure/index.md) if any per-match generation throws.

#### Parameters

release

| | |
|---|---|
| selection | the user-confirmed PresentmentSelection; each match's `claims` map is expected to already reflect the user's disclosure choice. |
| keyUnlockData | per-credential unlock data, keyed by `match.credential.identifier`. Empty when no credential keys require unlocking. |