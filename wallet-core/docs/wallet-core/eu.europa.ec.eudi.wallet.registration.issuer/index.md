//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.registration.issuer](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [IssuerRegistrationEvaluator](-issuer-registration-evaluator/index.md) | [release]<br>fun interface [IssuerRegistrationEvaluator](-issuer-registration-evaluator/index.md)<br>Evaluates an authenticated issuer registration certificate against an issuance: its binding to the issuer's access certificate, its expiry, its revocation status, and whether the offered attestations stay within the registered `provides_attestations` scope. |
| [IssuerRegistrationPolicy](-issuer-registration-policy/index.md) | [release]<br>enum [IssuerRegistrationPolicy](-issuer-registration-policy/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[IssuerRegistrationPolicy](-issuer-registration-policy/index.md)&gt; <br>Whether the wallet validates a credential issuer's registration certificate during OpenID4VCI issuance. |
| [OfferedAttestation](-offered-attestation/index.md) | [release]<br>data class [OfferedAttestation](-offered-attestation/index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null)<br>An attestation type a credential issuer offers to issue, used to check an issuance against the registration certificate's registered `provides_attestations` scope. |