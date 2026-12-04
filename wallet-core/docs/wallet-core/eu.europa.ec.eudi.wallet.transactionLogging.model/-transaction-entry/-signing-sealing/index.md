//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[SigningSealing](index.md)

# SigningSealing

[release]\
@Serializable

@SerialName(value = &quot;SigningSealing&quot;)

data class [SigningSealing](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = INTERACTING_PARTY_TYPE, val signingTransactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val certificateIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val dtbsr: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val fileIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val fileName: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val fileSize: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) : [TransactionEntry](../index.md)

A signature or seal creation transaction (TS10 §3.12).

## Constructors

| | |
|---|---|
| [SigningSealing](-signing-sealing.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = INTERACTING_PARTY_TYPE, signingTransactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, certificateIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, dtbsr: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, fileIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, fileName: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, fileSize: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [certificateIdentifier](certificate-identifier.md) | [release]<br>val [certificateIdentifier](certificate-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [dtbsr](dtbsr.md) | [release]<br>val [dtbsr](dtbsr.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [fileIdentifier](file-identifier.md) | [release]<br>val [fileIdentifier](file-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [fileName](file-name.md) | [release]<br>val [fileName](file-name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [fileSize](file-size.md) | [release]<br>val [fileSize](file-size.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [interactingPartyContact](interacting-party-contact.md) | [release]<br>val [interactingPartyContact](interacting-party-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [interactingPartyIdentifier](interacting-party-identifier.md) | [release]<br>val [interactingPartyIdentifier](interacting-party-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [interactingPartyName](interacting-party-name.md) | [release]<br>val [interactingPartyName](interacting-party-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [interactingPartyType](interacting-party-type.md) | [release]<br>val [interactingPartyType](interacting-party-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [signingTransactionIdentifier](signing-transaction-identifier.md) | [release]<br>val [signingTransactionIdentifier](signing-transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |