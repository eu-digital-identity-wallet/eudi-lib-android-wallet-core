//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[Presentation](index.md)

# Presentation

[release]\
@Serializable

@SerialName(value = &quot;Presentation&quot;)

data class [Presentation](index.md)(val transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), val transactionResult: [TransactionResult](../../-transaction-result/index.md), val listOfClaimsRequested: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, val listOfClaimsPresented: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, val transactionalData: [TransactionalData](../../-transactional-data/index.md)? = null, val interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = INTERACTING_PARTY_TYPE, val interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val isIntermediary: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? = null, val intermediaryIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val intermediaryName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val intermediaryContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val registrarURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val purpose: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[MultiLangString](../../-multi-lang-string/index.md)&gt;? = null, val privacyPolicy: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Policy](../../-policy/index.md)&gt;? = null, val dpaName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val dpaCountry: [MultiLangString](../../-multi-lang-string/index.md)? = null, val dpaContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) : [TransactionEntry](../index.md)

A presentation transaction (TS10 §3.2).

Records which claims were involved (via [ClaimInfo](../../-claim-info/index.md)), never their values.

## Constructors

| | |
|---|---|
| [Presentation](-presentation.md) | [release]<br>constructor(transactionIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), time: [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html), transactionResult: [TransactionResult](../../-transaction-result/index.md), listOfClaimsRequested: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, listOfClaimsPresented: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt;, transactionalData: [TransactionalData](../../-transactional-data/index.md)? = null, interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = INTERACTING_PARTY_TYPE, interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, isIntermediary: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? = null, intermediaryIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, intermediaryName: [MultiLangString](../../-multi-lang-string/index.md)? = null, intermediaryContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, registrarURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, purpose: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[MultiLangString](../../-multi-lang-string/index.md)&gt;? = null, privacyPolicy: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Policy](../../-policy/index.md)&gt;? = null, dpaName: [MultiLangString](../../-multi-lang-string/index.md)? = null, dpaCountry: [MultiLangString](../../-multi-lang-string/index.md)? = null, dpaContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [dpaContact](dpa-contact.md) | [release]<br>val [dpaContact](dpa-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [dpaCountry](dpa-country.md) | [release]<br>val [dpaCountry](dpa-country.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [dpaName](dpa-name.md) | [release]<br>val [dpaName](dpa-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [interactingPartyContact](interacting-party-contact.md) | [release]<br>val [interactingPartyContact](interacting-party-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [interactingPartyIdentifier](interacting-party-identifier.md) | [release]<br>val [interactingPartyIdentifier](interacting-party-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [interactingPartyName](interacting-party-name.md) | [release]<br>val [interactingPartyName](interacting-party-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [interactingPartyType](interacting-party-type.md) | [release]<br>val [interactingPartyType](interacting-party-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [intermediaryContact](intermediary-contact.md) | [release]<br>val [intermediaryContact](intermediary-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [intermediaryIdentifier](intermediary-identifier.md) | [release]<br>val [intermediaryIdentifier](intermediary-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [intermediaryName](intermediary-name.md) | [release]<br>val [intermediaryName](intermediary-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [isIntermediary](is-intermediary.md) | [release]<br>val [isIntermediary](is-intermediary.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? |
| [listOfClaimsPresented](list-of-claims-presented.md) | [release]<br>val [listOfClaimsPresented](list-of-claims-presented.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt; |
| [listOfClaimsRequested](list-of-claims-requested.md) | [release]<br>val [listOfClaimsRequested](list-of-claims-requested.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../../-claim-info/index.md)&gt; |
| [privacyPolicy](privacy-policy.md) | [release]<br>val [privacyPolicy](privacy-policy.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Policy](../../-policy/index.md)&gt;? |
| [purpose](purpose.md) | [release]<br>val [purpose](purpose.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[MultiLangString](../../-multi-lang-string/index.md)&gt;? |
| [registrarURL](registrar-u-r-l.md) | [release]<br>val [registrarURL](registrar-u-r-l.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [time](time.md) | [release]<br>@Serializable(with = InstantIso8601Serializer::class)<br>open override val [time](time.md): [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html)<br>Date and time of the transaction (TS10 §3.1 `time`; serialized as ISO 8601). |
| [transactionalData](transactional-data.md) | [release]<br>val [transactionalData](transactional-data.md): [TransactionalData](../../-transactional-data/index.md)? |
| [transactionIdentifier](transaction-identifier.md) | [release]<br>open override val [transactionIdentifier](transaction-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Unique identifier of the transaction (TS10 §3.1 `transactionIdentifier`). |
| [transactionResult](transaction-result.md) | [release]<br>open override val [transactionResult](transaction-result.md): [TransactionResult](../../-transaction-result/index.md)<br>The transaction result (TS10 §3.1 `transactionResult`). |
| [transactionType](transaction-type.md) | [release]<br>open override val [transactionType](transaction-type.md): [TransactionType](../../-transaction-type/index.md)<br>The transaction type discriminator (TS10 §3.1 `transactionType`). |

## Functions

| Name | Summary |
|---|---|
| [toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md) | [release]<br>fun [TransactionEntry](../index.md).[toJson](../../../eu.europa.ec.eudi.wallet.transactionLogging/to-json.md)(): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>Converts this [TransactionEntry](../index.md) to its storage JSON string. |