//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)/[withPresentedClaims](with-presented-claims.md)

# withPresentedClaims

[release]\
fun [withPresentedClaims](with-presented-claims.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), response: Response): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)

Adds the presented claims (paths only) without deciding the result, leaving it for a later transfer event. Used when the response is dispatched but the outcome is not yet known.