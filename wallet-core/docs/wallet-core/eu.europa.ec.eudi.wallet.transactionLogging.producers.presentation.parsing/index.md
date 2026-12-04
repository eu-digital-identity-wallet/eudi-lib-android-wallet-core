//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation.parsing](index.md)

# Package-level declarations

## Properties

| Name | Summary |
|---|---|
| [claims](claims.md) | [release]<br>val SdJwt&lt;JwtAndClaims&gt;.[claims](claims.md): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, JsonElement?&gt;<br>The SD-JWT claims as a map of path to value. |
| [valueWithoutKeyBinding](value-without-key-binding.md) | [release]<br>val VerifiablePresentation.Generic.[valueWithoutKeyBinding](value-without-key-binding.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The SD-JWT VP without its key-binding segment. |

## Functions

| Name | Summary |
|---|---|
| [getSdJwt](get-sd-jwt.md) | [release]<br>fun [getSdJwt](get-sd-jwt.md)(sdJwt: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): SdJwt&lt;JwtAndClaims&gt;? |
| [parseMsoMdoc](parse-mso-mdoc.md) | [release]<br>fun [parseMsoMdoc](parse-mso-mdoc.md)(rawResponse: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), sessionTranscript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)?): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md)&gt;<br>Parses an mdoc response into one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per document, with its `docType` and `[namespace, elementIdentifier]` claim paths. Only paths are read, never values. |
| [parseVp](parse-vp.md) | [release]<br>fun [parseVp](parse-vp.md)(rawResponse: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md)&gt;<br>Parses an OpenID4VP VP token into one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per presented credential. Only claim paths are recorded, never values. Handles SD-JWT VC and mdoc presentations; other formats are skipped. |