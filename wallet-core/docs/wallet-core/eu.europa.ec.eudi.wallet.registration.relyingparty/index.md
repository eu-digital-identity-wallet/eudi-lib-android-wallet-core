//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.registration.relyingparty](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [RequestedAttestation](-requested-attestation/index.md) | [release]<br>data class [RequestedAttestation](-requested-attestation/index.md)(val format: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val meta: [CredentialMeta](../eu.europa.ec.eudi.wallet.registration/-credential-meta/index.md)? = null, val claimPaths: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPathElement](../eu.europa.ec.eudi.wallet.registration/-claim-path-element/index.md)&gt;&gt; = emptyList())<br>An attestation together with the claims a relying party requests from it in a presentation request, checked against the registered scope by a [WrpRegistrationEvaluator](-wrp-registration-evaluator/index.md). |
| [WrpRegistrationEvaluator](-wrp-registration-evaluator/index.md) | [release]<br>fun interface [WrpRegistrationEvaluator](-wrp-registration-evaluator/index.md)<br>Evaluates the registration of a relying party against a request, after the registration certificate has been authenticated, and produces a [RegistrationCertificateResult](../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md). |
| [WrpRegistrationPolicy](-wrp-registration-policy/index.md) | [release]<br>enum [WrpRegistrationPolicy](-wrp-registration-policy/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[WrpRegistrationPolicy](-wrp-registration-policy/index.md)&gt; <br>Whether the relying party's registration certificate is handled during presentation requests. |