//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[VPTokenConsensusSerializer](index.md)

# VPTokenConsensusSerializer

[release]\
object [VPTokenConsensusSerializer](index.md) : KSerializer&lt;Consensus.PositiveConsensus&gt; 

Serializer for Consensus.PositiveConsensus. Delegates the presentations to [VerifiablePresentationsSerializer](../-verifiable-presentations-serializer/index.md).

## Properties

| Name | Summary |
|---|---|
| [descriptor](descriptor.md) | [release]<br>open override val [descriptor](descriptor.md): SerialDescriptor<br>One element: &quot;verifiablePresentations&quot;. |

## Functions

| Name | Summary |
|---|---|
| [deserialize](deserialize.md) | [release]<br>open override fun [deserialize](deserialize.md)(decoder: Decoder): Consensus.PositiveConsensus<br>Reads a Consensus.PositiveConsensus. |
| [serialize](serialize.md) | [release]<br>open override fun [serialize](serialize.md)(encoder: Encoder, value: Consensus.PositiveConsensus)<br>Writes the consensus's verifiable presentations. |