//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[CertificateIssuance](index.md)

# CertificateIssuance

[release]\
@Serializable

@SerialName(value = &quot;CertificateIssuance&quot;)

data class [CertificateIssuance](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val certificateIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) : [TransactionEntry](../index.md)

A certificate or key pair issuance for signing/sealing (TS10 §3.10).

## Constructors

| | |
|---|---|
| [CertificateIssuance](-certificate-issuance.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, certificateIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) |

## Properties

| Name | Summary |
|---|---|
| [certificateIdentifier](certificate-identifier.md) | [release]<br>val [certificateIdentifier](certificate-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [interactingPartyContact](interacting-party-contact.md) | [release]<br>val [interactingPartyContact](interacting-party-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [interactingPartyIdentifier](interacting-party-identifier.md) | [release]<br>val [interactingPartyIdentifier](interacting-party-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [interactingPartyName](interacting-party-name.md) | [release]<br>val [interactingPartyName](interacting-party-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [interactingPartyType](interacting-party-type.md) | [release]<br>val [interactingPartyType](interacting-party-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |