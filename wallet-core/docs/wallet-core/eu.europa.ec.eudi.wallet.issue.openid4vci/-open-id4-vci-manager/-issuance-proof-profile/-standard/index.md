//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[IssuanceProofProfile](../index.md)/[Standard](index.md)

# Standard

[release]\
data object [Standard](index.md) : [OpenId4VciManager.IssuanceProofProfile](../index.md)

Standard OpenID4VCI without ETSI profiling.

Accepts plain JWT proofs. Key attestation is used when available but not required. A key attestation contains a `c_nonce` when the Credential Issuer has a Nonce Endpoint (OpenID4VCI 1.0, Appendix F.1 and F.3).

## Properties

| Name | Summary |
|---|---|
| [preferenceOrder](preference-order.md) | [release]<br>open override val [preferenceOrder](preference-order.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](../-proof-type-config/index.md)&gt;<br>The ordered list of proof type configurations to attempt during negotiation, highest priority first. |
| [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md) | [release]<br>open override val [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = false<br>Whether a proof that contains a key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer. When `true` and the Credential Issuer has no Nonce Endpoint, the key attestation is not requested and the issuance fails. |