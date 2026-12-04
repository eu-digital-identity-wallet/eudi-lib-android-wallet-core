//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../../index.md)/[RegistrationCertificateResult](../index.md)/[Failed](index.md)

# Failed

[release]\
data class [Failed](index.md)(val reason: [RegistrationFailureReason](../../-registration-failure-reason/index.md), val registration: [RegistrationCertificate](../../-registration-certificate/index.md)? = null) : [RegistrationCertificateResult](../index.md)

A certificate that could not be validated, because it was absent or a verification check failed. The entity is not to be presented as validated and the user is to be warned (WRP-VALIDATION-02).

## Constructors

| | |
|---|---|
| [Failed](-failed.md) | [release]<br>constructor(reason: [RegistrationFailureReason](../../-registration-failure-reason/index.md), registration: [RegistrationCertificate](../../-registration-certificate/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [reason](reason.md) | [release]<br>val [reason](reason.md): [RegistrationFailureReason](../../-registration-failure-reason/index.md)<br>the cause of the validation failure |
| [registration](registration.md) | [release]<br>val [registration](registration.md): [RegistrationCertificate](../../-registration-certificate/index.md)?<br>the registration described by the certificate when it was parsed before the failing check; null when the certificate was absent, malformed, unverifiable or from an untrusted provider |
| [requiresExplicitApproval](../../requires-explicit-approval.md) | [release]<br>val [RegistrationCertificateResult](../index.md).[requiresExplicitApproval](../../requires-explicit-approval.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether the user must give explicit approval before proceeding: true when the certificate could not be validated or the request goes beyond the registered scope. |