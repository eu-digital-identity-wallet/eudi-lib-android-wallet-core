//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../../index.md)/[RegistrationCertificateResult](../index.md)/[Verified](index.md)

# Verified

[release]\
data class [Verified](index.md)(val registration: [RegistrationCertificate](../../-registration-certificate/index.md), val overAskedClaims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverAskedClaim](../../-over-asked-claim/index.md)&gt; = emptyList(), val overProvidedAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverProvidedAttestation](../../-over-provided-attestation/index.md)&gt; = emptyList()) : [RegistrationCertificateResult](../index.md)

A registration described by a validated certificate: its signature, trust chain, revocation status and binding to the entity's access certificate were all verified.

## Constructors

| | |
|---|---|
| [Verified](-verified.md) | [release]<br>constructor(registration: [RegistrationCertificate](../../-registration-certificate/index.md), overAskedClaims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverAskedClaim](../../-over-asked-claim/index.md)&gt; = emptyList(), overProvidedAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverProvidedAttestation](../../-over-provided-attestation/index.md)&gt; = emptyList()) |

## Properties

| Name | Summary |
|---|---|
| [overAskedClaims](over-asked-claims.md) | [release]<br>val [overAskedClaims](over-asked-claims.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverAskedClaim](../../-over-asked-claim/index.md)&gt;<br>the requested claims not covered by the registration, on the presentation (relying-party) path; the user is to be warned about these before sharing (WRP-OVERASKING-02) |
| [overProvidedAttestations](over-provided-attestations.md) | [release]<br>val [overProvidedAttestations](over-provided-attestations.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OverProvidedAttestation](../../-over-provided-attestation/index.md)&gt;<br>the offered attestation types outside the issuer's registered scope, on the issuance path; the user is to be warned about these, and the issuance stops (ARF RPRC_23). Attestation-level, since `provides_attestations` has no claims (ETSI TS 119 472-3) |
| [registration](registration.md) | [release]<br>val [registration](registration.md): [RegistrationCertificate](../../-registration-certificate/index.md)<br>the registration described by the certificate |
| [requiresExplicitApproval](../../requires-explicit-approval.md) | [release]<br>val [RegistrationCertificateResult](../index.md).[requiresExplicitApproval](../../requires-explicit-approval.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether the user must give explicit approval before proceeding: true when the certificate could not be validated or the request goes beyond the registered scope. |