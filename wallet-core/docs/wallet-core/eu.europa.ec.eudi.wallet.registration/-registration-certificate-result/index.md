//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[RegistrationCertificateResult](index.md)

# RegistrationCertificateResult

sealed interface [RegistrationCertificateResult](index.md) : WrpRegistrationInfo

The outcome of validating a registration certificate: the relying party's on the presentation path and the credential issuer's on the issuance path. It resolves either to a [Verified](-verified/index.md) registration, described by a certificate whose validation succeeded, or to a [Failed](-failed/index.md) validation carrying the reason the certificate could not be validated.

#### Inheritors

| |
|---|
| [Verified](-verified/index.md) |
| [Failed](-failed/index.md) |

## Types

| Name | Summary |
|---|---|
| [Failed](-failed/index.md) | [release]<br>data class [Failed](-failed/index.md)(val reason: [RegistrationFailureReason](../-registration-failure-reason/index.md), val registration: [RegistrationCertificate](../-registration-certificate/index.md)? = null) : [RegistrationCertificateResult](index.md)<br>A certificate that could not be validated, because it was absent or a verification check failed. The entity is not to be presented as validated and the user is to be warned (WRP-VALIDATION-02). |
| [Verified](-verified/index.md) | [release]<br>data class [Verified](-verified/index.md)(val registration: [RegistrationCertificate](../-registration-certificate/index.md), val overAskedClaims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverAskedClaim](../-over-asked-claim/index.md)&gt; = emptyList(), val overProvidedAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverProvidedAttestation](../-over-provided-attestation/index.md)&gt; = emptyList()) : [RegistrationCertificateResult](index.md)<br>A registration described by a validated certificate: its signature, trust chain, revocation status and binding to the entity's access certificate were all verified. |

## Properties

| Name | Summary |
|---|---|
| [requiresExplicitApproval](../requires-explicit-approval.md) | [release]<br>val [RegistrationCertificateResult](index.md).[requiresExplicitApproval](../requires-explicit-approval.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether the user must give explicit approval before proceeding: true when the certificate could not be validated or the request goes beyond the registered scope. |