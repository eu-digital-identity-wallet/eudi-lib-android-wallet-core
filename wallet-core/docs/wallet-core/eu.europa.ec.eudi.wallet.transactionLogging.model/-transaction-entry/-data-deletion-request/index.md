//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[DataDeletionRequest](index.md)

# DataDeletionRequest

[release]\
@Serializable

@SerialName(value = &quot;DataDeletionRequest&quot;)

data class [DataDeletionRequest](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val listOfClaims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, val interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null) : [TransactionEntry](../index.md)

A data deletion request sent to a relying party (TS10 §3.13).

## Constructors

| | |
|---|---|
| [DataDeletionRequest](-data-deletion-request.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), listOfClaims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [interactingPartyIdentifier](interacting-party-identifier.md) | [release]<br>val [interactingPartyIdentifier](interacting-party-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [interactingPartyName](interacting-party-name.md) | [release]<br>val [interactingPartyName](interacting-party-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [listOfClaims](list-of-claims.md) | [release]<br>val [listOfClaims](list-of-claims.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt; |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |