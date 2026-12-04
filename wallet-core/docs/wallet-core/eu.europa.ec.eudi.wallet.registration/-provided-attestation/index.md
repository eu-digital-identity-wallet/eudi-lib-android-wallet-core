//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[ProvidedAttestation](index.md)

# ProvidedAttestation

[release]\
data class [ProvidedAttestation](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../-credential-meta/index.md)? = null)

An attestation type the relying party is registered to issue. Corresponds to an entry of the WRPRC `provides_attestations` claim.

## Constructors

| | |
|---|---|
| [ProvidedAttestation](-provided-attestation.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../-credential-meta/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the attestation format, for example `dc+sd-jwt` or `mso_mdoc` |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../-credential-meta/index.md)?<br>the properties that identify the attestation type |