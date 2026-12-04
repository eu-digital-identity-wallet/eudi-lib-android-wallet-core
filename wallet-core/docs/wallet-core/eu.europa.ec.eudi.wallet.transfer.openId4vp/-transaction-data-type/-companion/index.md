//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[TransactionDataType](../index.md)/[Companion](index.md)

# Companion

[release]\
object [Companion](index.md)

## Properties

| Name | Summary |
|---|---|
| [QES](-q-e-s.md) | [release]<br>@[JvmField](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-field/index.html)<br>val [QES](-q-e-s.md): [TransactionDataType](../index.md)<br>Request for the creation of a qualified electronic signature or seal. |
| [QES_APPROVAL](-q-e-s_-a-p-p-r-o-v-a-l.md) | [release]<br>@[JvmField](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-field/index.html)<br>val [QES_APPROVAL](-q-e-s_-a-p-p-r-o-v-a-l.md): [TransactionDataType](../index.md)<br>Authorization of the creation of a qualified electronic signature or seal. |

## Functions

| Name | Summary |
|---|---|
| [raw](raw.md) | [release]<br>@[JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/index.html)<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [raw](raw.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), hashAlgorithms: [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;HashAlgorithm&gt; = setOf(HashAlgorithm.SHA_256)): [TransactionDataType](../index.md)<br>Declares the transaction data type [value](raw.md) without a definition of its contents. Its objects are read as plain JSON and only the members that OpenID4VP itself defines are checked. |