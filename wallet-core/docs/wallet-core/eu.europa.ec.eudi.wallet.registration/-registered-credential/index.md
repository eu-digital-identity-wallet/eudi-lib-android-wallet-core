//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[RegisteredCredential](index.md)

# RegisteredCredential

[release]\
data class [RegisteredCredential](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../-credential-meta/index.md)? = null, val claims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RegisteredClaim](../-registered-claim/index.md)&gt; = emptyList())

An attestation type the relying party is registered to request, together with the claims it may request from it. Corresponds to an entry of the WRPRC `credentials` claim.

## Constructors

| | |
|---|---|
| [RegisteredCredential](-registered-credential.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../-credential-meta/index.md)? = null, claims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RegisteredClaim](../-registered-claim/index.md)&gt; = emptyList()) |

## Properties

| Name | Summary |
|---|---|
| [claims](claims.md) | [release]<br>val [claims](claims.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RegisteredClaim](../-registered-claim/index.md)&gt;<br>the claims the relying party is registered to request; an empty list means all claims |
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the attestation format, for example `dc+sd-jwt` or `mso_mdoc` |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../-credential-meta/index.md)?<br>the properties that identify the attestation type |