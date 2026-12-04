//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[TransactionEntry](../index.md)/[CredentialIssuanceDetails](index.md)

# CredentialIssuanceDetails

[release]\
@Serializable

data class [CredentialIssuanceDetails](index.md)(val credentialNumberRequested: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val credentialNumberIssued: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val credentialIdentifier: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, val isUserTriggered: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? = null, val interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, val interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null)

Shared payload for credential issuance and re-issuance (TS10 §3.5).

Used by both [CredentialIssuance](../-credential-issuance/index.md) and [CredentialReissuance](../-credential-reissuance/index.md).

## Constructors

| | |
|---|---|
| [CredentialIssuanceDetails](-credential-issuance-details.md) | [release]<br>constructor(credentialNumberRequested: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), credentialNumberIssued: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), credentialIdentifier: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, isUserTriggered: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? = null, interactingPartyName: [MultiLangString](../../-multi-lang-string/index.md)? = null, interactingPartyIdentifier: [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, interactingPartyType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, interactingPartyContact: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null) |

## Properties

| Name | Summary |
|---|---|
| [credentialIdentifier](credential-identifier.md) | [release]<br>val [credentialIdentifier](credential-identifier.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt; |
| [credentialNumberIssued](credential-number-issued.md) | [release]<br>val [credentialNumberIssued](credential-number-issued.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| [credentialNumberRequested](credential-number-requested.md) | [release]<br>val [credentialNumberRequested](credential-number-requested.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |
| [interactingPartyContact](interacting-party-contact.md) | [release]<br>val [interactingPartyContact](interacting-party-contact.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? |
| [interactingPartyIdentifier](interacting-party-identifier.md) | [release]<br>val [interactingPartyIdentifier](interacting-party-identifier.md): [QualifiedIdentifier](../../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? |
| [interactingPartyName](interacting-party-name.md) | [release]<br>val [interactingPartyName](interacting-party-name.md): [MultiLangString](../../-multi-lang-string/index.md)? |
| [interactingPartyType](interacting-party-type.md) | [release]<br>val [interactingPartyType](interacting-party-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [isUserTriggered](is-user-triggered.md) | [release]<br>val [isUserTriggered](is-user-triggered.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)? |