//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[TransactionDataKeyBinding](index.md)/[keyBindingClaims](key-binding-claims.md)

# keyBindingClaims

[release]\
abstract fun [keyBindingClaims](key-binding-claims.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), JsonElement&gt;

Calculates the Key Binding JWT claims that bind a presentation to [transactionData](key-binding-claims.md).

#### Return

the claims to add to the Key Binding JWT

#### Parameters

release

| | |
|---|---|
| transactionData | the transaction data of this type that a single presentation authorizes, in the order in which the request carried them; never empty |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when the transaction data cannot be bound |