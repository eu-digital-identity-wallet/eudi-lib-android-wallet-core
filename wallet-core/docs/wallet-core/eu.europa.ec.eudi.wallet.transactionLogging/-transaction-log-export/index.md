//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[TransactionLogExport](index.md)

# TransactionLogExport

[release]\
class [TransactionLogExport](index.md)

Produces the TS10 §4.1 Transaction Log Object JSON, using [TransactionEntryExportSerializer](../-transaction-entry-export-serializer/index.md) for each entry. Null fields are dropped; non-null defaults are kept.

## Constructors

| | |
|---|---|
| [TransactionLogExport](-transaction-log-export.md) | [release]<br>constructor() |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [encode](encode.md) | [release]<br>fun [encode](encode.md)(entries: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)&gt;): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Serializes a list of entries to the TS10 §4.1 Transaction Log Object: `{"TransactionLog": [ <entry>, ... ]}`. |
| [encodeEntry](encode-entry.md) | [release]<br>fun [encodeEntry](encode-entry.md)(entry: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Serializes a single [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) to its TS10 §4.1 wire-shape JSON object string. |
| [encodeEntryToJsonObject](encode-entry-to-json-object.md) | [release]<br>fun [encodeEntryToJsonObject](encode-entry-to-json-object.md)(entry: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)): JsonObject<br>Serializes a single [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) to its TS10 §4.1 wire-shape JsonObject. |