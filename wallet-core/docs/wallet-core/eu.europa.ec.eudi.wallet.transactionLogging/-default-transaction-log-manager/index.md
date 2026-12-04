//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[DefaultTransactionLogManager](index.md)

# DefaultTransactionLogManager

[release]\
class [DefaultTransactionLogManager](index.md)(storage: [TransactionLogger](../-transaction-logger/index.md)) : [TransactionLogManager](../-transaction-log-manager/index.md)

Default [TransactionLogManager](../-transaction-log-manager/index.md). Saves each entry via storage.

## Constructors

| | |
|---|---|
| [DefaultTransactionLogManager](-default-transaction-log-manager.md) | [release]<br>constructor(storage: [TransactionLogger](../-transaction-logger/index.md)) |

## Functions

| Name | Summary |
|---|---|
| [log](log.md) | [release]<br>open override fun [log](log.md)(entry: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md))<br>Records one transaction-log entry. |