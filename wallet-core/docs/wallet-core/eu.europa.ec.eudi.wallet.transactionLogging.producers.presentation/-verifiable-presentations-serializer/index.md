//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[VerifiablePresentationsSerializer](index.md)

# VerifiablePresentationsSerializer

[release]\
object [VerifiablePresentationsSerializer](index.md) : KSerializer&lt;VerifiablePresentations&gt; 

Serializer for VerifiablePresentations, a map of query id to a list of presentations, to and from a JSON object. JSON only; throws SerializationException with any other format.

## Properties

| Name | Summary |
|---|---|
| [descriptor](descriptor.md) | [release]<br>open override val [descriptor](descriptor.md): SerialDescriptor<br>One &quot;presentations&quot; map: query id to a list of presentations. |

## Functions

| Name | Summary |
|---|---|
| [deserialize](deserialize.md) | [release]<br>open override fun [deserialize](deserialize.md)(decoder: Decoder): VerifiablePresentations<br>Reads the presentations back from a JSON object, turning keys into QueryIds. |
| [serialize](serialize.md) | [release]<br>open override fun [serialize](serialize.md)(encoder: Encoder, value: VerifiablePresentations)<br>Writes the presentations as a JSON object: query id keys, presentation arrays. |