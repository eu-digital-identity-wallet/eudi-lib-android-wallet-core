//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogger](index.md)/[removeAllTransferEventListeners](remove-all-transfer-event-listeners.md)

# removeAllTransferEventListeners

[release]\
open override fun [removeAllTransferEventListeners](remove-all-transfer-event-listeners.md)(): [PresentationLogger](index.md)

Removes all transfer event listeners and re-adds the internal transactionListener, so it stays active even when other listeners are cleared.

#### Return

this [PresentationLogger](index.md).