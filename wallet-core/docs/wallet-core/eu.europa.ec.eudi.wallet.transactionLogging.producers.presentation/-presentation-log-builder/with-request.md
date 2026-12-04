//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)/[withRequest](with-request.md)

# withRequest

[release]\
fun [withRequest](with-request.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), request: Request, processedRequest: RequestProcessor.ProcessedRequest): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)

Adds the requested claims (TS10 §3.2) read from the [processedRequest](with-request.md). Paths only, no values. Unsupported or unprocessable requests mark the entry as not completed.

#### Parameters

release

| | |
|---|---|
| processedRequest | the processed request, holding the matched claims. |