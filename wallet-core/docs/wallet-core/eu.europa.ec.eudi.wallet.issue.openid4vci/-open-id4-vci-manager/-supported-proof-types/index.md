//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[OpenId4VciManager](../index.md)/[SupportedProofTypes](index.md)

# SupportedProofTypes

[release]\
data class [~~SupportedProofTypes~~](index.md)(val isNoProofSupported: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, val jwtProofAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null, val attestationProofAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null, val jwtProofsWithoutKeyAttestationAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null)---

### Deprecated

Use IssuanceProofProfile instead, which unifies proof type capabilities and negotiation order.

#### Replace with

```kotlin
IssuanceProofProfile
```
---

Declares which proof types this wallet supports, and for each, which signing algorithms.

## Constructors

| | |
|---|---|
| [SupportedProofTypes](-supported-proof-types.md) | [release]<br>constructor(isNoProofSupported: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, jwtProofAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null, attestationProofAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null, jwtProofsWithoutKeyAttestationAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [attestationProofAlgorithms](attestation-proof-algorithms.md) | [release]<br>val [attestationProofAlgorithms](attestation-proof-algorithms.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;?<br>Supported algorithms for attestation proof type, or null to disable |
| [isNoProofSupported](is-no-proof-supported.md) | [release]<br>val [isNoProofSupported](is-no-proof-supported.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether the wallet supports issuers that require no proof |
| [jwtProofAlgorithms](jwt-proof-algorithms.md) | [release]<br>val [jwtProofAlgorithms](jwt-proof-algorithms.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;?<br>Supported algorithms for JWT proof with key attestation, or null to disable |
| [jwtProofsWithoutKeyAttestationAlgorithms](jwt-proofs-without-key-attestation-algorithms.md) | [release]<br>val [jwtProofsWithoutKeyAttestationAlgorithms](jwt-proofs-without-key-attestation-algorithms.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;Algorithm&gt;?<br>Supported algorithms for JWT proof without key attestation, or null to disable |