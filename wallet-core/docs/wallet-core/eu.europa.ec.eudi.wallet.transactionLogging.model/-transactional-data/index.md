//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[TransactionalData](index.md)

# TransactionalData

[release]\
@Serializable

@[JvmInline](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-inline/index.html)

value class [TransactionalData](index.md)(val content: JsonArray)

Data of an external transaction the user authorized, such as a signature activation, carried in a presentation request (TS10 §3.19.12).

Its attributes are the ones the specification or rulebook of the attestation type defines, so they are recorded without being read into the payload of any type. OpenID4VP carries them in the `transaction_data` parameter, a non-empty array of base64url-encoded objects, so content is an array of the objects they encode, even when the request carried only one.

## Constructors

| | |
|---|---|
| [TransactionalData](-transactional-data.md) | [release]<br>constructor(content: JsonArray) |

## Properties

| Name | Summary |
|---|---|
| [content](content.md) | [release]<br>val [content](content.md): JsonArray<br>the objects the request carried, as the JSON they encode |

## Functions

| Name | Summary |
|---|---|
| [payloads](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData/payloads.md) | [release]<br>fun [TransactionalData](index.md).[payloads](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData/payloads.md)(types: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-transaction-data-type/index.md)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)&gt;<br>Reads the transaction data a presentation recorded in the transaction log, with the parser of the type that declared it, and returns one payload per recorded entry, in the order they were recorded. |