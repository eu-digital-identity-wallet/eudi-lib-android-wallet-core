//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../../index.md)/[ClaimPathElement](../index.md)/[ArrayElement](index.md)

# ArrayElement

[release]\
data class [ArrayElement](index.md)(val index: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)) : [ClaimPathElement](../index.md)

Selects the element at index of an array.

## Constructors

| | |
|---|---|
| [ArrayElement](-array-element.md) | [release]<br>constructor(index: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [index](--index--.md) | [release]<br>val [index](--index--.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [covers](../covers.md) | [release]<br>open fun [covers](../covers.md)(that: [ClaimPathElement](../index.md)): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether this element selects everything [that](../covers.md) selects. An element selects what an equal element selects, and [AllArrayElements](../-all-array-elements/index.md) also selects what any [ArrayElement](index.md) selects. It does not select what a [Claim](../-claim/index.md) selects: the wildcard applies to arrays only, and OpenID4VP clause 7.1.1 makes it an error against anything else. |
| [toString](to-string.md) | [release]<br>open override fun [toString](to-string.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |