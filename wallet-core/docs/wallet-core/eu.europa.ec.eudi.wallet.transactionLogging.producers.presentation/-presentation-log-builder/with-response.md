//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)/[withResponse](with-response.md)

# withResponse

[release]\
fun [withResponse](with-response.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), response: Response, error: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)

Adds the presented claims from a Response (paths only, no values) and sets the result: completed when [error](with-response.md) is null, otherwise not completed.

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if the response type is unsupported. |