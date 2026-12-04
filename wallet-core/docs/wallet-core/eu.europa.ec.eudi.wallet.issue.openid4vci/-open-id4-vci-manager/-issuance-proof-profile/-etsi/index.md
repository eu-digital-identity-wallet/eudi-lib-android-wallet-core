//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[IssuanceProofProfile](../index.md)/[Etsi](index.md)

# Etsi

[release]\
data object [Etsi](index.md) : [OpenId4VciManager.IssuanceProofProfile](../index.md)

ETSI TS 119 472-3 / EUDI Wallet profile.

Prefers attestation-backed proofs. Does not fall back to plain JWT proofs. Requires a [WalletAttestationsProvider](../../../../eu.europa.ec.eudi.wallet.provider/-wallet-attestations-provider/index.md) to be configured. A key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer (ETSI TS 119 472-3, CRED-REQ-4.6.1.2-02 and CRED-REQ-4.6.1.3-02).

## Properties

| Name | Summary |
|---|---|
| [preferenceOrder](preference-order.md) | [release]<br>open override val [preferenceOrder](preference-order.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](../-proof-type-config/index.md)&gt;<br>The ordered list of proof type configurations to attempt during negotiation, highest priority first. |
| [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md) | [release]<br>open override val [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true<br>Whether a proof that contains a key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer. When `true` and the Credential Issuer has no Nonce Endpoint, the key attestation is not requested and the issuance fails. |