//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[PseudonymGeneration](index.md)

# PseudonymGeneration

[release]\
@Serializable

@SerialName(value = &quot;PseudonymGeneration&quot;)

data class [PseudonymGeneration](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val pseudonym: [Pseudonym](../../-pseudonym/index.md)) : [TransactionEntry](../index.md)

Pseudonym generation transaction (TS10 §3.7).

## Constructors

| | |
|---|---|
| [PseudonymGeneration](-pseudonym-generation.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), pseudonym: [Pseudonym](../../-pseudonym/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [pseudonym](pseudonym.md) | [release]<br>val [pseudonym](pseudonym.md): [Pseudonym](../../-pseudonym/index.md) |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |