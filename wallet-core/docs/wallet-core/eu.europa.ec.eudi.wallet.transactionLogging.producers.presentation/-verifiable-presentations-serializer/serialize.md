//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[VerifiablePresentationsSerializer](index.md)/[serialize](serialize.md)

# serialize

[release]\
open override fun [serialize](serialize.md)(encoder: Encoder, value: VerifiablePresentations)

Writes the presentations as a JSON object: query id keys, presentation arrays.

#### Throws

| | |
|---|---|
| SerializationException | if the encoder is not a JsonEncoder. |