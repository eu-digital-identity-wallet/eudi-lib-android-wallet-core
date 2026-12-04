//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)/[withError](with-error.md)

# withError

[release]\
fun [withError](with-error.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)

Marks the entry as not completed, with an optional reason (TS10 §3.1).

#### Parameters

release

| | |
|---|---|
| reason | a human-readable reason, or `null` if unknown. |