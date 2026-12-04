//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../../index.md)/[ClaimPathElement](../index.md)/[Claim](index.md)

# Claim

[release]\
data class [Claim](index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [ClaimPathElement](../index.md)

Selects the member named name.

## Constructors

| | |
|---|---|
| [Claim](-claim.md) | [release]<br>constructor(name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [name](name.md) | [release]<br>val [name](name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |

## Functions

| Name | Summary |
|---|---|
| [covers](../covers.md) | [release]<br>open fun [covers](../covers.md)(that: [ClaimPathElement](../index.md)): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether this element selects everything [that](../covers.md) selects. An element selects what an equal element selects, and [AllArrayElements](../-all-array-elements/index.md) also selects what any [ArrayElement](../-array-element/index.md) selects. It does not select what a [Claim](index.md) selects: the wildcard applies to arrays only, and OpenID4VP clause 7.1.1 makes it an error against anything else. |
| [toString](to-string.md) | [release]<br>open override fun [toString](to-string.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |