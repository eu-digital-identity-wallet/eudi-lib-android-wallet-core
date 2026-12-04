//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[OpenId4VpDCAPIResponse](index.md)

# OpenId4VpDCAPIResponse

[release]\
data class [OpenId4VpDCAPIResponse](index.md)(val vpToken: Consensus.PositiveConsensus, val respondedDocuments: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VpResponse.RespondedDocument](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/-responded-document/index.md)&gt;&gt;, val intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)) : [DCAPIResponse](../-d-c-a-p-i-response/index.md)

Response for the OpenID4VP protocols.

## Constructors

| | |
|---|---|
| [OpenId4VpDCAPIResponse](-open-id4-vp-d-c-a-p-i-response.md) | [release]<br>constructor(vpToken: Consensus.PositiveConsensus, respondedDocuments: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VpResponse.RespondedDocument](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/-responded-document/index.md)&gt;&gt;, intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)) |

## Properties

| Name | Summary |
|---|---|
| [intent](intent.md) | [release]<br>open override val [intent](intent.md): [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html)<br>the result intent returned to the system, carrying the assembled response (encrypted when the verifier requested an encrypted response). |
| [respondedDocuments](responded-documents.md) | [release]<br>val [respondedDocuments](responded-documents.md): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VpResponse.RespondedDocument](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/-responded-document/index.md)&gt;&gt;<br>the documents included in the response, grouped by query. |
| [vpToken](vp-token.md) | [release]<br>val [vpToken](vp-token.md): Consensus.PositiveConsensus<br>the verifiable presentation token produced for the request. |