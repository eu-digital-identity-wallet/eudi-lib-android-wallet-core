//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[PseudonymousAuthentication](index.md)/[time](time.md)

# time

[release]\

@Serializable(with = InstantIso8601Serializer::class)

open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)

Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601).