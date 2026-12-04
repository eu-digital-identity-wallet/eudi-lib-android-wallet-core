//[document-manager](../../../index.md)/[eu.europa.ec.eudi.wallet.document.format](../index.md)/[SdJwtVcClaim](index.md)

# SdJwtVcClaim

[release]\
data class [SdJwtVcClaim](index.md)(val pathElement: ClaimPathElement, val value: [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?, val rawValue: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val issuerMetadata: [IssuerMetadata.Claim](../../eu.europa.ec.eudi.wallet.document.metadata/-issuer-metadata/-claim/index.md)?, val selectivelyDisclosable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), val children: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SdJwtVcClaim](index.md)&gt;) : [DocumentClaim](../-document-claim/index.md)

Represents a claim of a document in the SdJwtVc format.

The claim is identified by its pathElement — a typed ClaimPathElement per the SD-JWT VC claims path pointer (cross-referenced from OpenID4VP §7.1). Three element kinds are possible:

- 
   ClaimPathElement.Claim — an object key (e.g. `"family_name"`)
- 
   ClaimPathElement.ArrayElement — an array index (e.g. `0`)
- 
   ClaimPathElement.AllArrayElements — the wildcard `null` (rare in stored     issuance claims; primarily relevant in verifier requests)

## Constructors

| | |
|---|---|
| [SdJwtVcClaim](-sd-jwt-vc-claim.md) | [release]<br>constructor(pathElement: ClaimPathElement, value: [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?, rawValue: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), issuerMetadata: [IssuerMetadata.Claim](../../eu.europa.ec.eudi.wallet.document.metadata/-issuer-metadata/-claim/index.md)?, selectivelyDisclosable: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), children: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SdJwtVcClaim](index.md)&gt;) |

## Properties

| Name | Summary |
|---|---|
| [arrayIndex](array-index.md) | [release]<br>val [arrayIndex](array-index.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)?<br>Array index of this node when pathElement is a ClaimPathElement.ArrayElement; `null` for object keys and the wildcard. Use for indexed array look-ups (e.g. `children.find { it.arrayIndex == 0 }`). |
| [children](children.md) | [release]<br>val [children](children.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SdJwtVcClaim](index.md)&gt;<br>The children of the claim. |
| [claimName](claim-name.md) | [release]<br>val [claimName](claim-name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>Object-key name of this node when pathElement is a ClaimPathElement.Claim; `null` for array indices and the wildcard. Use for plain by-name look-ups (e.g. `claims.find { it.claimName == "family_name" }`). |
| [issuerMetadata](issuer-metadata.md) | [release]<br>open override val [issuerMetadata](issuer-metadata.md): [IssuerMetadata.Claim](../../eu.europa.ec.eudi.wallet.document.metadata/-issuer-metadata/-claim/index.md)?<br>The metadata of the claim provided by the issuer. |
| [pathElement](path-element.md) | [release]<br>val [pathElement](path-element.md): ClaimPathElement<br>The typed path element identifying this node. |
| [rawValue](raw-value.md) | [release]<br>open override val [rawValue](raw-value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The raw value of the claim. |
| [selectivelyDisclosable](selectively-disclosable.md) | [release]<br>val [selectivelyDisclosable](selectively-disclosable.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether the claim is selectively disclosable. |
| [value](value.md) | [release]<br>open override val [value](value.md): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?<br>The value of the claim. |