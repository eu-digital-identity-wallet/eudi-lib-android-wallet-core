//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[TransactionDataType](../index.md)/[Companion](index.md)/[raw](raw.md)

# raw

[release]\

@[JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/index.html)

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

fun [raw](raw.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), hashAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;HashAlgorithm&gt; = setOf(HashAlgorithm.SHA_256)): [TransactionDataType](../index.md)

Declares the transaction data type [value](raw.md) without a definition of its contents. Its objects are read as plain JSON and only the members that OpenID4VP itself defines are checked.

#### Parameters

release

| | |
|---|---|
| value | the transaction data type identifier |
| hashAlgorithms | the algorithms the wallet accepts for the hashes of this type |