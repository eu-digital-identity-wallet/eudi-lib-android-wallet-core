//[document-manager](../../../index.md)/[eu.europa.ec.eudi.wallet.document.format](../index.md)/[SdJwtVcClaim](index.md)/[claimName](claim-name.md)

# claimName

[release]\
val [claimName](claim-name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?

Object-key name of this node when pathElement is a ClaimPathElement.Claim; `null` for array indices and the wildcard. Use for plain by-name look-ups (e.g. `claims.find { it.claimName == "family_name" }`).