//[document-manager](../../../index.md)/[eu.europa.ec.eudi.wallet.document.format](../index.md)/[SdJwtVcClaim](index.md)/[arrayIndex](array-index.md)

# arrayIndex

[release]\
val [arrayIndex](array-index.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)?

Array index of this node when pathElement is a ClaimPathElement.ArrayElement; `null` for object keys and the wildcard. Use for indexed array look-ups (e.g. `children.find { it.arrayIndex == 0 }`).