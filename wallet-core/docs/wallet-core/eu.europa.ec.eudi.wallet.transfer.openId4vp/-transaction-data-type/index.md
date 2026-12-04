//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../index.md)/[TransactionDataType](index.md)

# TransactionDataType

[release]\
data class [TransactionDataType](index.md)@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)constructor(val parser: TransactionType&lt;*&gt;, val hashAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;HashAlgorithm&gt; = setOf(HashAlgorithm.SHA_256))

A transaction data type that the wallet accepts in an OpenID4VP request.

parser reads the `transaction_data` objects of this type and rejects the ones that do not conform to it, which the wallet reports to the verifier as `invalid_transaction_data`. Declaring a type therefore also provides the means to read it. [QES_APPROVAL](-companion/-q-e-s_-a-p-p-r-o-v-a-l.md) and [QES](-companion/-q-e-s.md) are the types defined for QES signing in ETSI TS 119 432 and CSC Data Model Bindings; [raw](-companion/raw.md) declares a type whose objects are read as plain JSON, without a definition to check them against.

## Constructors

| | |
|---|---|
| [TransactionDataType](-transaction-data-type.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>constructor(parser: TransactionType&lt;*&gt;, hashAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;HashAlgorithm&gt; = setOf(HashAlgorithm.SHA_256)) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [hashAlgorithms](hash-algorithms.md) | [release]<br>val [hashAlgorithms](hash-algorithms.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;HashAlgorithm&gt;<br>the algorithms the wallet accepts for the hashes of this type; `sha-256` is required by OpenID4VP and cannot be left out |
| [parser](parser.md) | [release]<br>val [parser](parser.md): TransactionType&lt;*&gt;<br>reads the transaction data of this type |
| [value](value.md) | [release]<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the transaction data type identifier, that is the `type` member of a `transaction_data` object |

## Functions

| Name | Summary |
|---|---|
| [toString](to-string.md) | [release]<br>open override fun [toString](to-string.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |