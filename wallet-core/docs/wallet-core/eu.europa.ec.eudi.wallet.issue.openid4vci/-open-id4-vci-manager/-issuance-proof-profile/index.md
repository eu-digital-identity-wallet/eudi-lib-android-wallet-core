//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[OpenId4VciManager](../index.md)/[IssuanceProofProfile](index.md)

# IssuanceProofProfile

sealed interface [IssuanceProofProfile](index.md)

Determines the proof type negotiation strategy during credential issuance.

Each variant defines a preference order of proof types with their supported algorithms. During issuance, the wallet iterates through this order and selects the first proof type that is both supported by the issuer and can be fulfilled by the wallet.

Presence in [preferenceOrder](preference-order.md) means the proof type is supported by the wallet. Position determines priority. Each entry carries the signing algorithms the wallet can use for that proof type.

#### See also

| |
|---|
| [Config.Builder.withIssuanceProofProfile](../-config/-builder/with-issuance-proof-profile.md) |

#### Inheritors

| |
|---|
| [Etsi](-etsi/index.md) |
| [Standard](-standard/index.md) |
| [Custom](-custom/index.md) |

## Types

| Name | Summary |
|---|---|
| [Custom](-custom/index.md) | [release]<br>data class [Custom](-custom/index.md)@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)constructor(val preferenceOrder: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](-proof-type-config/index.md)&gt;, val requireNonceForKeyAttestation: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true) : [OpenId4VciManager.IssuanceProofProfile](index.md)<br>Custom negotiation order defined by the integrator. |
| [Etsi](-etsi/index.md) | [release]<br>data object [Etsi](-etsi/index.md) : [OpenId4VciManager.IssuanceProofProfile](index.md)<br>ETSI TS 119 472-3 / EUDI Wallet profile. |
| [ProofType](-proof-type/index.md) | [release]<br>enum [ProofType](-proof-type/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofType](-proof-type/index.md)&gt; <br>The proof types that can be used during credential issuance. |
| [ProofTypeConfig](-proof-type-config/index.md) | [release]<br>data class [ProofTypeConfig](-proof-type-config/index.md)(val proofType: [OpenId4VciManager.IssuanceProofProfile.ProofType](-proof-type/index.md), val algorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt; = DEFAULT_ALGORITHMS)<br>A proof type with its supported signing algorithms. |
| [Standard](-standard/index.md) | [release]<br>data object [Standard](-standard/index.md) : [OpenId4VciManager.IssuanceProofProfile](index.md)<br>Standard OpenID4VCI without ETSI profiling. |

## Properties

| Name | Summary |
|---|---|
| [preferenceOrder](preference-order.md) | [release]<br>abstract val [preferenceOrder](preference-order.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](-proof-type-config/index.md)&gt;<br>The ordered list of proof type configurations to attempt during negotiation, highest priority first. |
| [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md) | [release]<br>abstract val [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether a proof that contains a key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer. When `true` and the Credential Issuer has no Nonce Endpoint, the key attestation is not requested and the issuance fails. |