//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)

# PresentationLogBuilder

[release]\
class [PresentationLogBuilder](index.md)

Builds [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md) entries from requests and responses. It records only claim identifiers and paths, never raw bytes or attribute values.

## Constructors

| | |
|---|---|
| [PresentationLogBuilder](-presentation-log-builder.md) | [release]<br>constructor() |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [createEmptyPresentationLog](create-empty-presentation-log.md) | [release]<br>fun [createEmptyPresentationLog](create-empty-presentation-log.md)(): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Creates an empty, pending entry (not completed, no reason) with a new id and the current time. |
| [withCompleted](with-completed.md) | [release]<br>fun [withCompleted](with-completed.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Marks the entry as completed, leaving the already-recorded presented claims untouched. |
| [withError](with-error.md) | [release]<br>fun [withError](with-error.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Marks the entry as not completed, with an optional reason (TS10 §3.1). |
| [withPresentedClaims](with-presented-claims.md) | [release]<br>fun [withPresentedClaims](with-presented-claims.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), response: Response): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Adds the presented claims (paths only) without deciding the result, leaving it for a later transfer event. Used when the response is dispatched but the outcome is not yet known. |
| [withRelyingParty](with-relying-party.md) | [release]<br>fun [withRelyingParty](with-relying-party.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), processedRequest: RequestProcessor.ProcessedRequest): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Adds the relying party's identity. When the request carries a registration certificate, its registered details — identifier, name, contact, purpose, privacy policy, registrar, supervisory authority and intermediary — are recorded. Otherwise only the name is recorded, from the request's trust metadata. |
| [withRequest](with-request.md) | [release]<br>fun [withRequest](with-request.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), request: Request, processedRequest: RequestProcessor.ProcessedRequest): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Adds the requested claims (TS10 §3.2) read from the [processedRequest](with-request.md). Paths only, no values. Unsupported or unprocessable requests mark the entry as not completed. |
| [withResponse](with-response.md) | [release]<br>fun [withResponse](with-response.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), response: Response, error: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)<br>Adds the presented claims from a Response (paths only, no values) and sets the result: completed when [error](with-response.md) is null, otherwise not completed. |