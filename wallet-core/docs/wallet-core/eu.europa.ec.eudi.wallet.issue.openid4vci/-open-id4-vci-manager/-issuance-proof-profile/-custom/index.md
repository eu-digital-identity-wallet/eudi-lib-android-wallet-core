//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[IssuanceProofProfile](../index.md)/[Custom](index.md)

# Custom

[release]\
data class [Custom](index.md)@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)constructor(val preferenceOrder: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](../-proof-type-config/index.md)&gt;, val requireNonceForKeyAttestation: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true) : [OpenId4VciManager.IssuanceProofProfile](../index.md)

Custom negotiation order defined by the integrator.

## Constructors

| | |
|---|---|
| [Custom](-custom.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>constructor(preferenceOrder: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](../-proof-type-config/index.md)&gt;, requireNonceForKeyAttestation: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true) |

## Properties

| Name | Summary |
|---|---|
| [preferenceOrder](preference-order.md) | [release]<br>open override val [preferenceOrder](preference-order.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[OpenId4VciManager.IssuanceProofProfile.ProofTypeConfig](../-proof-type-config/index.md)&gt;<br>ordered list of proof type configurations, highest priority first |
| [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md) | [release]<br>open override val [requireNonceForKeyAttestation](require-nonce-for-key-attestation.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether a key attestation is sent only with a `c_nonce` from the Nonce Endpoint of the Credential Issuer |