//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](index.md)/[toTransactionEntryOrNull](to-transaction-entry-or-null.md)

# toTransactionEntryOrNull

[release]\
fun [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html).[toTransactionEntryOrNull](to-transaction-entry-or-null.md)(): [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)?

Reads a [TransactionEntry](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) from its storage JSON string, or `null` if it cannot be read. Use [toTransactionEntry](to-transaction-entry.md) to get the failure instead.