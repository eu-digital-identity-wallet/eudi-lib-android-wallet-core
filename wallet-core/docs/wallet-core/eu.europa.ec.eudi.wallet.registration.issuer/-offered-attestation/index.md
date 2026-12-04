//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.issuer](../index.md)/[OfferedAttestation](index.md)

# OfferedAttestation

[release]\
data class [OfferedAttestation](index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null)

An attestation type a credential issuer offers to issue, used to check an issuance against the registration certificate's registered `provides_attestations` scope.

## Constructors

| | |
|---|---|
| [OfferedAttestation](-offered-attestation.md) | [release]<br>constructor(format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), meta: [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [format](format.md) | [release]<br>val [format](format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the attestation format, for example `dc+sd-jwt` or `mso_mdoc` |
| [meta](meta.md) | [release]<br>val [meta](meta.md): [CredentialMeta](../../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)?<br>the properties that identify the attestation type |