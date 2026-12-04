//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[OpenId4VciManager](index.md)/[resolveIssuerRegistration](resolve-issuer-registration.md)

# resolveIssuerRegistration

[release]\
abstract suspend fun [resolveIssuerRegistration](resolve-issuer-registration.md)(issuerUrl: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), credentialConfigurationIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)&gt;

Resolves the credential issuer's registration certificate (ETSI TS 119 472-3 `issuer_info`) for the given issuer and credential configurations, without starting an issuance. Use it to obtain the outcome up front — to present it to the user or to decide whether to proceed — for flows that do not carry a resolved [Offer](../-offer/index.md), such as direct configuration-identifier issuance.

#### Return

success with the validation verdict, or `Failed(CERTIFICATE_ABSENT)` when the issuer published no registration certificate; a failure when no validation applied (issuer registration validation is disabled or the wallet does not require signed issuer metadata); or a failure carrying the underlying error when the check could not be performed

#### Parameters

release

| | |
|---|---|
| issuerUrl | the issuer URL to resolve metadata from |
| credentialConfigurationIds | the offered credential configuration identifiers |

[release]\
abstract suspend fun [resolveIssuerRegistration](resolve-issuer-registration.md)(documentId: DocumentId): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)&gt;

Resolves the credential issuer's registration certificate for the issuer and credential configuration of a previously issued [documentId](resolve-issuer-registration.md), without starting a re-issuance. Use it to obtain the outcome before re-issuing, so a decision to refuse lands before the existing document is replaced.

#### Return

success with the outcome, as for the issuer and configuration overload; a failure when no validation applied; or a failure carrying the underlying error when the check could not be performed, including when no issuance metadata is stored for [documentId](resolve-issuer-registration.md)

#### Parameters

release

| | |
|---|---|
| documentId | the identifier of the document that would be re-issued |