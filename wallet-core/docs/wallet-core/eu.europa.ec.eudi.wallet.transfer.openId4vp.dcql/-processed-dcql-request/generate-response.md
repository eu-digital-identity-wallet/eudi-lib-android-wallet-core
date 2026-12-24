//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[generateResponse](generate-response.md)

# generateResponse

[release]\
open suspend override fun [generateResponse](generate-response.md)(selection: PresentmentSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;): ResponseResult

Generates an [OpenId4VpResponse](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/index.md) with one VerifiablePresentation per selected match.

Matches are grouped by their originating credential query's id (projected to a QueryId for [OpenId4VpResponse.respondedDocuments](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/responded-documents.md)). Format selection (`mso_mdoc` vs `dc+sd-jwt`) is driven by the source query's format, so a single selection can mix formats across queries.

Per-credential [keyUnlockData](generate-response.md) is keyed by `match.credential.identifier`.

[release]\
suspend fun [generateResponse](generate-response.md)(selection: PresentmentSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;, sessionTranscriptProvider: (ResolvedRequestObject) -&gt; [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), sdJwtAudience: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?): ResponseResult

Core response builder, parameterized so the DC API channel can inject the `OpenID4VPDCAPIHandover`-based session transcript (via [sessionTranscriptProvider](generate-response.md), which receives resolvedRequestObject) and the SD-JWT VC `aud` ([sdJwtAudience](generate-response.md), `origin:<origin>` for DC API). The default 2-arg override reproduces the HTTP behaviour.