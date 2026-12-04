//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../../index.md)/[ClaimPathElement](../index.md)/[AllArrayElements](index.md)

# AllArrayElements

[release]\
data object [AllArrayElements](index.md) : [ClaimPathElement](../index.md)

Selects every element of an array.

## Functions

| Name | Summary |
|---|---|
| [covers](../covers.md) | [release]<br>open fun [covers](../covers.md)(that: [ClaimPathElement](../index.md)): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether this element selects everything [that](../covers.md) selects. An element selects what an equal element selects, and [AllArrayElements](index.md) also selects what any [ArrayElement](../-array-element/index.md) selects. It does not select what a [Claim](../-claim/index.md) selects: the wildcard applies to arrays only, and OpenID4VP clause 7.1.1 makes it an error against anything else. |
| [toString](to-string.md) | [release]<br>open override fun [toString](to-string.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |