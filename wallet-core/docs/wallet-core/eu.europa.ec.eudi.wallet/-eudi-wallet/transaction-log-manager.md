//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWallet](index.md)/[transactionLogManager](transaction-log-manager.md)

# transactionLogManager

[release]\
abstract val [transactionLogManager](transaction-log-manager.md): [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md)?

The transaction-log funnel, if a [TransactionLogger](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-logger/index.md) was configured via the builder. Host-app-triggered transactions (e.g. signing, data-protection actions) should be recorded through this manager so they share the same write path as core-produced entries.