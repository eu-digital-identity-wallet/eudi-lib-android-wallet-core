//[document-manager](../../../index.md)/[eu.europa.ec.eudi.wallet.document.format](../index.md)/[DocumentClaim](index.md)

# DocumentClaim

sealed class [DocumentClaim](index.md)

Represents a claim of a document.

Format-specific identification is held by the subclasses:

- 
   [MsoMdocClaim.dataElementName](../-mso-mdoc-claim/data-element-name.md) (with [MsoMdocClaim.nameSpace](../-mso-mdoc-claim/name-space.md)) for ISO mdoc
- 
   [SdJwtVcClaim.pathElement](../-sd-jwt-vc-claim/path-element.md) for SD-JWT VC, typed per OpenID4VP §7.1 (object key,     array index, or wildcard)

#### Inheritors

| |
|---|
| [MsoMdocClaim](../-mso-mdoc-claim/index.md) |
| [SdJwtVcClaim](../-sd-jwt-vc-claim/index.md) |

## Properties

| Name | Summary |
|---|---|
| [issuerMetadata](issuer-metadata.md) | [release]<br>open val [issuerMetadata](issuer-metadata.md): [IssuerMetadata.Claim](../../eu.europa.ec.eudi.wallet.document.metadata/-issuer-metadata/-claim/index.md)?<br>The metadata of the claim provided by the issuer. |
| [rawValue](raw-value.md) | [release]<br>open val [rawValue](raw-value.md): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?<br>The raw value of the claim. |
| [value](value.md) | [release]<br>open val [value](value.md): [Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)?<br>The value of the claim. |