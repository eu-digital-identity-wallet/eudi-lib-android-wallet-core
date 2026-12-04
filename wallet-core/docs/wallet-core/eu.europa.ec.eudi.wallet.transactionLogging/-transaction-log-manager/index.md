//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[TransactionLogManager](index.md)

# TransactionLogManager

interface [TransactionLogManager](index.md)

Single entry point for recording all transaction-log entries (presentation, issuance, deletion, and host-app actions). Hands entries to the [TransactionLogger](../-transaction-logger/index.md) for storage.

#### Inheritors

| |
|---|
| [DefaultTransactionLogManager](../-default-transaction-log-manager/index.md) |

## Functions

| Name | Summary |
|---|---|
| [log](log.md) | [release]<br>abstract fun [log](log.md)(entry: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md))<br>Records one transaction-log entry. |