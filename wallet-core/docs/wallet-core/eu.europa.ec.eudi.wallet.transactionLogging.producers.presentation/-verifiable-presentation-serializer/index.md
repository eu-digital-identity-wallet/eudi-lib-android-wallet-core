//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[VerifiablePresentationSerializer](index.md)

# VerifiablePresentationSerializer

[release]\
object [VerifiablePresentationSerializer](index.md) : KSerializer&lt;VerifiablePresentation&gt; 

Serializer for VerifiablePresentation. A &quot;type&quot; field tells the two kinds apart: VerifiablePresentation.Generic (a string) and VerifiablePresentation.JsonObj (a JSON object).

## Properties

| Name | Summary |
|---|---|
| [descriptor](descriptor.md) | [release]<br>open override val [descriptor](descriptor.md): SerialDescriptor<br>Two elements: &quot;type&quot; and &quot;value&quot;. |

## Functions

| Name | Summary |
|---|---|
| [deserialize](deserialize.md) | [release]<br>open override fun [deserialize](deserialize.md)(decoder: Decoder): VerifiablePresentation<br>Reads the type and value back into the matching presentation type. |
| [serialize](serialize.md) | [release]<br>open override fun [serialize](serialize.md)(encoder: Encoder, value: VerifiablePresentation)<br>Writes the type tag and the value (the JSON object is written as a string). |