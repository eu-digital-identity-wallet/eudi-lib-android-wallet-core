//[transfer-manager](../../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../../index.md)/[RequestProcessor](../../index.md)/[ProcessedRequest](../index.md)/[Success](index.md)/[generateResponse](generate-response.md)

# generateResponse

[release]\
abstract suspend fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt; = emptyMap()): [ResponseResult](../../../-response-result/index.md)

Generates the response for the user-confirmed selection.

#### Return

the response result containing the wire response or an error.

#### Parameters

release

| | |
|---|---|
| selection | the user's CredentialSelection of credentials/claims to disclose. The selection's matches must originate from this [Success](index.md)'s presentmentData tree. |
| keyUnlockData | per-credential unlock data, keyed by the `Credential.identifier`. Empty by default. |