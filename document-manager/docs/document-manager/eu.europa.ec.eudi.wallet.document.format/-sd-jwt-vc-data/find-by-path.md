//[document-manager](../../../index.md)/[eu.europa.ec.eudi.wallet.document.format](../index.md)/[SdJwtVcData](index.md)/[findByPath](find-by-path.md)

# findByPath

[release]\
fun [findByPath](find-by-path.md)(path: ClaimPath): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SdJwtVcClaim](../-sd-jwt-vc-claim/index.md)&gt;

Resolve a ClaimPath against the stored claim tree.

Path elements are matched against [SdJwtVcClaim.pathElement](../-sd-jwt-vc-claim/path-element.md) at each level:

- 
   ClaimPathElement.Claim matches the same object key by name.
- 
   ClaimPathElement.ArrayElement matches the same array index.
- 
   ClaimPathElement.AllArrayElements expands to every array-element child     at that level (one match per index).

Examples — for a credential carrying `nationalities = ["GR", "SE"]` and `addresses = [{ city = "Athens" }, { city = "Berlin" }]`:

- 
   `ClaimPath(Claim("given_name"))` → 1 leaf claim with the user's first name.
- 
   `ClaimPath(Claim("nationalities"), ArrayElement(0))` → 1 leaf (`"GR"`).
- 
   `ClaimPath(Claim("nationalities"), AllArrayElements)` → 2 leaves (`"GR"`, `"SE"`).
- 
   `ClaimPath(Claim("addresses"), AllArrayElements, Claim("city"))` → 2 leaves     (`"Athens"`, `"Berlin"`).

Returns an empty list when no path element matches. The returned nodes carry the full [SdJwtVcClaim](../-sd-jwt-vc-claim/index.md) (value, issuer metadata, children, selectively- disclosable flag) so the caller can render them directly.