//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [PresentationLogBuilder](-presentation-log-builder/index.md) | [release]<br>class [PresentationLogBuilder](-presentation-log-builder/index.md)<br>Builds [TransactionEntry.Presentation](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md) entries from requests and responses. It records only claim identifiers and paths, never raw bytes or attribute values. |
| [PresentationLogger](-presentation-logger/index.md) | [release]<br>class [PresentationLogger](-presentation-logger/index.md)(delegate: [PresentationManager](../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md), transactionLogManager: [TransactionLogManager](../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : [PresentationManager](../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md)<br>Wraps a [PresentationManager](../eu.europa.ec.eudi.wallet.presentation/-presentation-manager/index.md) and logs presentation transactions. It intercepts sending responses and stopping presentations, recording the details through a [PresentationLogListener](-presentation-log-listener/index.md). |
| [PresentationLogListener](-presentation-log-listener/index.md) | [release]<br>class [PresentationLogListener](-presentation-log-listener/index.md)(transactionLogManager: [TransactionLogManager](../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : TransferEvent.Listener<br>Listens to transfer events and records [TransactionEntry.Presentation](../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-presentation/index.md) entries through the [TransactionLogManager](../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md). It stores only claim identifiers and paths, never raw bytes or values. |
| [VerifiablePresentationSerializer](-verifiable-presentation-serializer/index.md) | [release]<br>object [VerifiablePresentationSerializer](-verifiable-presentation-serializer/index.md) : KSerializer&lt;VerifiablePresentation&gt; <br>Serializer for VerifiablePresentation. A &quot;type&quot; field tells the two kinds apart: VerifiablePresentation.Generic (a string) and VerifiablePresentation.JsonObj (a JSON object). |
| [VerifiablePresentationsSerializer](-verifiable-presentations-serializer/index.md) | [release]<br>object [VerifiablePresentationsSerializer](-verifiable-presentations-serializer/index.md) : KSerializer&lt;VerifiablePresentations&gt; <br>Serializer for VerifiablePresentations, a map of query id to a list of presentations, to and from a JSON object. JSON only; throws SerializationException with any other format. |
| [VPTokenConsensusSerializer](-v-p-token-consensus-serializer/index.md) | [release]<br>object [VPTokenConsensusSerializer](-v-p-token-consensus-serializer/index.md) : KSerializer&lt;Consensus.PositiveConsensus&gt; <br>Serializer for Consensus.PositiveConsensus. Delegates the presentations to [VerifiablePresentationsSerializer](-verifiable-presentations-serializer/index.md). |

## Properties

| Name | Summary |
|---|---|
| [module](module.md) | [release]<br>val [module](module.md): SerializersModule |
| [VPTokenConsensusJson](-v-p-token-consensus-json.md) | [release]<br>val [VPTokenConsensusJson](-v-p-token-consensus-json.md): Json |