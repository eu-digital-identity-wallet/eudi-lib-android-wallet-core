//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[ClaimPathElement](index.md)

# ClaimPathElement

sealed interface [ClaimPathElement](index.md)

An element of a claim path, following the OpenID4VP claims path pointer syntax (clause 7). A path is a list of these elements and selects a claim, or a set of claims, within an attestation.

- 
   [Claim](-claim/index.md) selects the member with the given name.
- 
   [ArrayElement](-array-element/index.md) selects the given index of an array.
- 
   [AllArrayElements](-all-array-elements/index.md) selects every element of an array.

In JSON a path is an array whose elements are a string, a non-negative integer, or `null` respectively. A path into an mdoc is always two [Claim](-claim/index.md) elements, the namespace and the data element identifier (clause 7.2).

#### Inheritors

| |
|---|
| [Claim](-claim/index.md) |
| [ArrayElement](-array-element/index.md) |
| [AllArrayElements](-all-array-elements/index.md) |

## Types

| Name | Summary |
|---|---|
| [AllArrayElements](-all-array-elements/index.md) | [release]<br>data object [AllArrayElements](-all-array-elements/index.md) : [ClaimPathElement](index.md)<br>Selects every element of an array. |
| [ArrayElement](-array-element/index.md) | [release]<br>data class [ArrayElement](-array-element/index.md)(val index: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)) : [ClaimPathElement](index.md)<br>Selects the element at index of an array. |
| [Claim](-claim/index.md) | [release]<br>data class [Claim](-claim/index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [ClaimPathElement](index.md)<br>Selects the member named name. |

## Functions

| Name | Summary |
|---|---|
| [covers](covers.md) | [release]<br>open fun [covers](covers.md)(that: [ClaimPathElement](index.md)): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether this element selects everything [that](covers.md) selects. An element selects what an equal element selects, and [AllArrayElements](-all-array-elements/index.md) also selects what any [ArrayElement](-array-element/index.md) selects. It does not select what a [Claim](-claim/index.md) selects: the wildcard applies to arrays only, and OpenID4VP clause 7.1.1 makes it an error against anything else. |