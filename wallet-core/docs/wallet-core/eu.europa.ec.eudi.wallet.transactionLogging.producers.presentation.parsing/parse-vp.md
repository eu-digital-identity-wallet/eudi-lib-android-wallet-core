//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation.parsing](index.md)/[parseVp](parse-vp.md)

# parseVp

[release]\
fun [parseVp](parse-vp.md)(rawResponse: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md)&gt;

Parses an OpenID4VP VP token into one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per presented credential. Only claim paths are recorded, never values. Handles SD-JWT VC and mdoc presentations; other formats are skipped.

#### Return

one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per presentation (paths only).

#### Parameters

release

| | |
|---|---|
| rawResponse | the raw VP token JSON bytes. |