//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[TransactionLogExport](index.md)/[encode](encode.md)

# encode

[release]\
fun [encode](encode.md)(entries: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)&gt;): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)

Serializes a list of entries to the TS10 §4.1 Transaction Log Object: `{"TransactionLog": [ <entry>, ... ]}`.