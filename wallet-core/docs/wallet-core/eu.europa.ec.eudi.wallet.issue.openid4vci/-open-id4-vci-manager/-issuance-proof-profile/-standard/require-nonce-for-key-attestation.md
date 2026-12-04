//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[IssuanceProofProfile](../index.md)/[Standard](index.md)/[requireNonceForKeyAttestation](require-nonce-for-key-attestation.md)

# requireNonceForKeyAttestation

[release]\
open override val [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = false

Whether a proof that contains a key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer. When `true` and the Credential Issuer has no Nonce Endpoint, the key attestation is not requested and the issuance fails.