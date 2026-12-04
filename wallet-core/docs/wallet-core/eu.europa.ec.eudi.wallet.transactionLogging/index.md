//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [DefaultTransactionLogManager](-default-transaction-log-manager/index.md) | [release]<br>class [DefaultTransactionLogManager](-default-transaction-log-manager/index.md)(storage: [TransactionLogger](-transaction-logger/index.md)) : [TransactionLogManager](-transaction-log-manager/index.md)<br>Default [TransactionLogManager](-transaction-log-manager/index.md). Saves each entry via storage. |
| [TransactionEntryExportSerializer](-transaction-entry-export-serializer/index.md) | [release]<br>object [TransactionEntryExportSerializer](-transaction-entry-export-serializer/index.md) : JsonTransformingSerializer&lt;[TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)&gt; <br>A simple export of a [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) to JSON. |
| [TransactionLogExport](-transaction-log-export/index.md) | [release]<br>class [TransactionLogExport](-transaction-log-export/index.md)<br>Produces the TS10 §4.1 Transaction Log Object JSON, using [TransactionEntryExportSerializer](-transaction-entry-export-serializer/index.md) for each entry. Null fields are dropped; non-null defaults are kept. |
| [TransactionLogger](-transaction-logger/index.md) | [release]<br>fun interface [TransactionLogger](-transaction-logger/index.md)<br>Storage interface for transaction logs. The app implements this to save a [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) e.g. as database, file, etc. |
| [TransactionLogManager](-transaction-log-manager/index.md) | [release]<br>interface [TransactionLogManager](-transaction-log-manager/index.md)<br>Single entry point for recording all transaction-log entries (presentation, issuance, deletion, and host-app actions). Hands entries to the [TransactionLogger](-transaction-logger/index.md) for storage. |

## Functions

| Name | Summary |
|---|---|
| [toJson](to-json.md) | [release]<br>fun [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md).[toJson](to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) to its storage JSON string. |
| [toTransactionEntry](to-transaction-entry.md) | [release]<br>fun [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html).[toTransactionEntry](to-transaction-entry.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)&gt;<br>Reads a [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) from its storage JSON string, or the failure if it cannot be read. |
| [toTransactionEntryOrNull](to-transaction-entry-or-null.md) | [release]<br>fun [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html).[toTransactionEntryOrNull](to-transaction-entry-or-null.md)(): [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)?<br>Reads a [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) from its storage JSON string, or `null` if it cannot be read. Use [toTransactionEntry](to-transaction-entry.md) to get the failure instead. |