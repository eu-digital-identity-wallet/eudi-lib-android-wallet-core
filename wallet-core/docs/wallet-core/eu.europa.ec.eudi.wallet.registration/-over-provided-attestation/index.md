//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[OverProvidedAttestation](index.md)

# OverProvidedAttestation

[release]\
data class [OverProvidedAttestation](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../-credential-meta/index.md)? = null)

An attestation type a credential issuer offers to issue but is not registered to provide, from its `provides_attestations` (ETSI TS 119 472-3). Unlike [OverAskedClaim](../-over-asked-claim/index.md) this is attestation-level: `provides_attestations` declares only the types an issuer may issue, without claims.

## Constructors

| | |
|---|---|
| [OverProvidedAttestation](-over-provided-attestation.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../-credential-meta/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the format of the over-provided attestation |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../-credential-meta/index.md)?<br>the properties that identify the over-provided attestation type |