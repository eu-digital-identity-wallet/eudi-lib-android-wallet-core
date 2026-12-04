//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[OverAskedClaim](index.md)

# OverAskedClaim

[release]\
data class [OverAskedClaim](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../-credential-meta/index.md)? = null, val path: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;)

A claim requested by the relying party that is not covered by its registration.

## Constructors

| | |
|---|---|
| [OverAskedClaim](-over-asked-claim.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../-credential-meta/index.md)? = null, path: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;) |

## Properties

| Name | Summary |
|---|---|
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the format of the attestation the claim was requested from |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../-credential-meta/index.md)?<br>the properties that identify the attestation type the claim was requested from |
| [path](path.md) | [release]<br>val [path](path.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../-claim-path-element/index.md)&gt;<br>the path pointer of the requested claim |