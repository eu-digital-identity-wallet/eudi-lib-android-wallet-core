//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.relyingparty](../index.md)/[WrpRegistrationEvaluator](index.md)/[evaluate](evaluate.md)

# evaluate

[release]\
abstract suspend fun [evaluate](evaluate.md)(registration: [RegistrationCertificate](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate/index.md), accessCertificate: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)?, requestedAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RequestedAttestation](../-requested-attestation/index.md)&gt;): [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)

Evaluates an authenticated [registration](evaluate.md) against the request.

#### Return

the registration result, verified when every check passes and validation-failed with a RegistrationFailureReason otherwise

#### Parameters

release

| | |
|---|---|
| registration | the registration described by the authenticated certificate |
| accessCertificate | the leaf access certificate of the trusted reader that signed the whole request; null when there is none |
| requestedAttestations | the attestations and claims requested |