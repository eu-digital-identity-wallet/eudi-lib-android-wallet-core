//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[TransactionResult](index.md)

# TransactionResult

@Serializable

sealed interface [TransactionResult](index.md)

The result of a transaction (TS10 §3.1). Either [Completed](-completed/index.md) or [NotCompleted](-not-completed/index.md).

Non-completed transactions are logged too (ARF DASH_02). The reason for non-completion is carried on [NotCompleted](-not-completed/index.md).

#### Inheritors

| |
|---|
| [Completed](-completed/index.md) |
| [NotCompleted](-not-completed/index.md) |

## Types

| Name | Summary |
|---|---|
| [Completed](-completed/index.md) | [release]<br>@Serializable<br>@SerialName(value = &quot;Completed&quot;)<br>data object [Completed](-completed/index.md) : [TransactionResult](index.md)<br>The transaction completed successfully. |
| [NotCompleted](-not-completed/index.md) | [release]<br>@Serializable<br>@SerialName(value = &quot;NotCompleted&quot;)<br>data class [NotCompleted](-not-completed/index.md)(val reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) : [TransactionResult](index.md)<br>The transaction did not complete. |