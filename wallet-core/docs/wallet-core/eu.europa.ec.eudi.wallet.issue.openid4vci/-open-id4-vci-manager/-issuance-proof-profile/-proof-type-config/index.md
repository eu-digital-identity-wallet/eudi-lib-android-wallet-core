//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[IssuanceProofProfile](../index.md)/[ProofTypeConfig](index.md)

# ProofTypeConfig

[release]\
data class [ProofTypeConfig](index.md)(val proofType: [OpenId4VciManager.IssuanceProofProfile.ProofType](../-proof-type/index.md), val algorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt; = DEFAULT_ALGORITHMS)

A proof type with its supported signing algorithms.

## Constructors

| | |
|---|---|
| [ProofTypeConfig](-proof-type-config.md) | [release]<br>constructor(proofType: [OpenId4VciManager.IssuanceProofProfile.ProofType](../-proof-type/index.md), algorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt; = DEFAULT_ALGORITHMS) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [algorithms](algorithms.md) | [release]<br>val [algorithms](algorithms.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;<br>the signing algorithms the wallet supports for this proof type |
| [proofType](proof-type.md) | [release]<br>val [proofType](proof-type.md): [OpenId4VciManager.IssuanceProofProfile.ProofType](../-proof-type/index.md)<br>the proof type |