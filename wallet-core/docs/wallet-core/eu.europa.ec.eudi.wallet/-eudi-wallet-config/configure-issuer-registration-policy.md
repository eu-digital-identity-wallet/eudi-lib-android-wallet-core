//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureIssuerRegistrationPolicy](configure-issuer-registration-policy.md)

# configureIssuerRegistrationPolicy

[release]\
fun [configureIssuerRegistrationPolicy](configure-issuer-registration-policy.md)(policy: [IssuerRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/index.md)): [EudiWalletConfig](index.md)

Configure whether the wallet validates a credential issuer's registration certificate during issuance. Enabled by default; call with [IssuerRegistrationPolicy.Disabled](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/-disabled/index.md) to opt out.

The registration certificate is carried in the signed issuer metadata, so validation only runs when signed metadata is required ([configureIssuerTrust](configure-issuer-trust.md), whose default is `requireSignedMetadata()`); otherwise it is skipped. When it runs, the OpenID4VCI library stops the issuance if the issuer metadata carries no registration certificate, more than one, or one that is not a string. The issuance also stops when the certificate fails validation or the offered attestations are outside its registered scope; nothing is then requested from the issuer.

With the policy enabled and signed metadata required, trust for the registration certificate signer must be configured ([configureIssuerRegistrationTrust](configure-issuer-registration-trust.md) or [configureEtsiTrust](configure-etsi-trust.md)); otherwise building the wallet fails with an [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html).

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| policy | the issuer registration policy |

#### See also

| |
|---|
| [IssuerRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/index.md) |