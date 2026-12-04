//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[VerifiablePresentationsSerializer](index.md)/[deserialize](deserialize.md)

# deserialize

[release]\
open override fun [deserialize](deserialize.md)(decoder: Decoder): VerifiablePresentations

Reads the presentations back from a JSON object, turning keys into QueryIds.

#### Throws

| | |
|---|---|
| SerializationException | if the decoder is not a JsonDecoder. |