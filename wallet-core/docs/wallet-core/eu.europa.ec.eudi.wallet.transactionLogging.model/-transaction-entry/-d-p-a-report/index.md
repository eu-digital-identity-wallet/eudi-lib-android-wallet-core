//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[DPAReport](index.md)

# DPAReport

[release]\
@Serializable

@SerialName(value = &quot;DPAReport&quot;)

data class [DPAReport](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val dpaName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val dpaCountry: [MultiLangString](../../-multi-lang-string/index.md)? = null) : [TransactionEntry](../index.md)

A suspicious transaction report sent to a data protection authority (TS10 §3.14).

## Constructors

| | |
|---|---|
| [DPAReport](-d-p-a-report.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), dpaName: [MultiLangString](../../-multi-lang-string/index.md)? = null, dpaCountry: [MultiLangString](../../-multi-lang-string/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [dpaCountry](dpa-country.md) | [release]<br>val [dpaCountry](dpa-country.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [dpaName](dpa-name.md) | [release]<br>val [dpaName](dpa-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |