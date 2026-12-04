//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging](../index.md)/[TransactionEntryExportSerializer](index.md)

# TransactionEntryExportSerializer

[release]\
object [TransactionEntryExportSerializer](index.md) : JsonTransformingSerializer&lt;[TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)&gt; 

A simple export of a [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) to JSON.

## Properties

| Name | Summary |
|---|---|
| [descriptor](index.md#-329534623%2FProperties%2F-946843593) | [release]<br>open override val [descriptor](index.md#-329534623%2FProperties%2F-946843593): SerialDescriptor |

## Functions

| Name | Summary |
|---|---|
| [deserialize](index.md#42222605%2FFunctions%2F-946843593) | [release]<br>override fun [deserialize](index.md#42222605%2FFunctions%2F-946843593)(decoder: Decoder): [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md) |
| [serialize](index.md#-174816365%2FFunctions%2F-946843593) | [release]<br>override fun [serialize](index.md#-174816365%2FFunctions%2F-946843593)(encoder: Encoder, value: [TransactionEntry](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/index.md)) |