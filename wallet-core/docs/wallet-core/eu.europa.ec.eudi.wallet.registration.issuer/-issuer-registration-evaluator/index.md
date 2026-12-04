//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.issuer](../index.md)/[IssuerRegistrationEvaluator](index.md)

# IssuerRegistrationEvaluator

[release]\
fun interface [IssuerRegistrationEvaluator](index.md)

Evaluates an authenticated issuer registration certificate against an issuance: its binding to the issuer's access certificate, its expiry, its revocation status, and whether the offered attestations stay within the registered `provides_attestations` scope.

The certificate is parsed, its signature verified and its signer chain trusted before this runs, so a custom evaluator governs the identity and scope policy only.

## Functions

| Name | Summary |
|---|---|
| [evaluate](evaluate.md) | [release]<br>abstract suspend fun [evaluate](evaluate.md)(registration: [RegistrationCertificate](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate/index.md), accessCertificate: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)?, offeredAttestations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OfferedAttestation](../-offered-attestation/index.md)&gt;): [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md) |