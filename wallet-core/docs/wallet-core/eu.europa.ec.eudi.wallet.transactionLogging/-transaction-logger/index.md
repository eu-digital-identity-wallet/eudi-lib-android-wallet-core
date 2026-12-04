//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[TransactionLogger](index.md)

# TransactionLogger

[release]\
fun interface [TransactionLogger](index.md)

Storage interface for transaction logs. The app implements this to save a [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) e.g. as database, file, etc.

## Functions

| Name | Summary |
|---|---|
| [log](log.md) | [release]<br>abstract fun [log](log.md)(transaction: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md))<br>Saves one transaction-log entry. |