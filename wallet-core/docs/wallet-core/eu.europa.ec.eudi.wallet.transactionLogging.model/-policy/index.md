//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[Policy](index.md)

# Policy

[release]\
@Serializable

data class [Policy](index.md)(val type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val policyURI: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

A reference to a policy document (TS02 §2.8.6).

## Constructors

| | |
|---|---|
| [Policy](-policy.md) | [release]<br>constructor(type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), policyURI: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [policyURI](policy-u-r-i.md) | [release]<br>val [policyURI](policy-u-r-i.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>URL where the policy document is published. |
| [type](type.md) | [release]<br>val [type](type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>URI of the policy type (e.g. [PRIVACY_STATEMENT](-companion/-p-r-i-v-a-c-y_-s-t-a-t-e-m-e-n-t.md)). |