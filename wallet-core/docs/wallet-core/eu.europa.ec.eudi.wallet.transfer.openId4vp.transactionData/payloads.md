//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](index.md)/[payloads](payloads.md)

# payloads

[release]\
fun [TransactionalData](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transactional-data/index.md).[payloads](payloads.md)(types: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../eu.europa.ec.eudi.wallet.transfer.openId4vp/-transaction-data-type/index.md)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Any](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-any/index.html)&gt;

Reads the transaction data a presentation recorded in the transaction log, with the parser of the type that declared it, and returns one payload per recorded entry, in the order they were recorded.

The transaction log keeps transaction data as it was received, without its type, because the log is not specific to any type. [types](payloads.md) resolves it again — pass the types the wallet is configured with, so a consumer that declared its own type reads back its own payload, exactly as it received it at presentation time.

An entry is returned as the JsonObject it was recorded as when no given type claims it, or when it no longer conforms to the type that does, for example after that type's definition changed. A transaction log is read to be displayed, so an entry that cannot be read is returned unread rather than failing the whole log.

#### Return

the payload of each recorded entry, or the entry itself when it cannot be read

#### Parameters

release

| | |
|---|---|
| types | the transaction data types to read with |