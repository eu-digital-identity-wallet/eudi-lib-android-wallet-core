//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[RegisteredClaim](index.md)

# RegisteredClaim

[release]\
data class [RegisteredClaim](index.md)(val path: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;, val values: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null)

A claim the relying party is registered to request, identified by its path. Corresponds to an entry of the WRPRC `claim` array.

## Constructors

| | |
|---|---|
| [RegisteredClaim](-registered-claim.md) | [release]<br>constructor(path: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;, values: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) |

## Properties

| Name | Summary |
|---|---|
| [path](path.md) | [release]<br>val [path](path.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;<br>the path to the claim, following the OpenID4VP DCQL claims path syntax |
| [values](values.md) | [release]<br>val [values](values.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;?<br>the expected values of the claim, when registered |