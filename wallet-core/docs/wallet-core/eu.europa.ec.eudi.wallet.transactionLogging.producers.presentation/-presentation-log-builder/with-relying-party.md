//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogBuilder](index.md)/[withRelyingParty](with-relying-party.md)

# withRelyingParty

[release]\
fun [withRelyingParty](with-relying-party.md)(log: [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md), processedRequest: RequestProcessor.ProcessedRequest): [TransactionEntry.Presentation](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md)

Adds the relying party's identity. When the request carries a registration certificate, its registered details — identifier, name, contact, purpose, privacy policy, registrar, supervisory authority and intermediary — are recorded. Otherwise only the name is recorded, from the request's trust metadata.