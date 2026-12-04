//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.relyingparty](../index.md)/[WrpRegistrationEvaluator](index.md)

# WrpRegistrationEvaluator

[release]\
fun interface [WrpRegistrationEvaluator](index.md)

Evaluates the registration of a relying party against a request, after the registration certificate has been authenticated, and produces a [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md).

Authentication (decoding, signature verification and signer-chain trust) is performed before this evaluation. This evaluation covers the described registration's expiry, its binding to the relying party that signed the request, its revocation status and whether the request stays within the registered scope.

It is configured through [eu.europa.ec.eudi.wallet.EudiWalletConfig.configureWrpRegistrationEvaluator](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-wrp-registration-evaluator.md).

## Functions

| Name | Summary |
|---|---|
| [evaluate](evaluate.md) | [release]<br>abstract suspend fun [evaluate](evaluate.md)(registration: [RegistrationCertificate](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate/index.md), accessCertificate: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)?, requestedAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RequestedAttestation](../-requested-attestation/index.md)&gt;): [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)<br>Evaluates an authenticated [registration](evaluate.md) against the request. |