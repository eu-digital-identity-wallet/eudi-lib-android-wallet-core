//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[TransactionDataDeviceSigned](index.md)/[deviceSignedElements](device-signed-elements.md)

# deviceSignedElements

[release]\
abstract fun [deviceSignedElements](device-signed-elements.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), DataItem&gt;

Calculates the `DeviceSigned` data elements that bind a presentation to [transactionData](device-signed-elements.md).

#### Return

the elements to add to [nameSpace](name-space.md), by data element identifier

#### Parameters

release

| | |
|---|---|
| transactionData | the transaction data of this type that a single presentation authorizes, in the order in which the request carried them; never empty |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when the transaction data cannot be bound |