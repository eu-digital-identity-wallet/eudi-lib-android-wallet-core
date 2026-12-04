//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogListener](index.md)

# PresentationLogListener

[release]\
class [PresentationLogListener](index.md)(transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : TransferEvent.Listener

Listens to transfer events and records [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md) entries through the [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md). It stores only claim identifiers and paths, never raw bytes or values.

## Constructors

| | |
|---|---|
| [PresentationLogListener](-presentation-log-listener.md) | [release]<br>constructor(transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [logResponse](log-response.md) | [release]<br>fun [logResponse](log-response.md)(response: Response, error: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null)<br>Records the response after it is sent to the relying party. |
| [logStopped](log-stopped.md) | [release]<br>fun [logStopped](log-stopped.md)()<br>Records the current transaction as not completed if it has not already been recorded. |
| [onTransferEvent](on-transfer-event.md) | [release]<br>open override fun [onTransferEvent](on-transfer-event.md)(event: TransferEvent)<br>Handles transfer events to build/record the transaction entry. |
| [recordResponse](record-response.md) | [release]<br>fun [recordResponse](record-response.md)(response: Response)<br>Records the presented claims of a dispatched response without deciding the result. A later transfer event marks the entry completed or not completed, so the entry is not finalized here. |