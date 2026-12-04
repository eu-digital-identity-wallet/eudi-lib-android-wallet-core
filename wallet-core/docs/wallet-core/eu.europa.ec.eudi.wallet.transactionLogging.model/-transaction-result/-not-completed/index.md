//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionResult](../index.md)/[NotCompleted](index.md)

# NotCompleted

[release]\
@Serializable

@SerialName(value = &quot;NotCompleted&quot;)

data class [NotCompleted](index.md)(val reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) : [TransactionResult](../index.md)

The transaction did not complete.

## Constructors

| | |
|---|---|
| [NotCompleted](-not-completed.md) | [release]<br>constructor(reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [reason](reason.md) | [release]<br>val [reason](reason.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>why it did not complete, if known (TS10 `reasonOfNoncompletion`). |