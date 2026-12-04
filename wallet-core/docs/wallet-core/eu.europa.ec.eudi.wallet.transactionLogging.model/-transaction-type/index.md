//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[TransactionType](index.md)

# TransactionType

[release]\
enum [TransactionType](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[TransactionType](index.md)&gt; 

The kind of a transaction (TS10 §3.1).

Each [TransactionEntry](../-transaction-entry/index.md) subtype maps to one value. `CredentialIssuance` and `CredentialReissuance` are separate values but share the same data (TS10 §3.5). Each name matches the TS10 string used on the wire.

## Entries

| | |
|---|---|
| [Presentation](-presentation/index.md) | [release]<br>[Presentation](-presentation/index.md) |
| [PseudonymPresentation](-pseudonym-presentation/index.md) | [release]<br>[PseudonymPresentation](-pseudonym-presentation/index.md) |
| [W2WPresentation](-w2-w-presentation/index.md) | [release]<br>[W2WPresentation](-w2-w-presentation/index.md) |
| [W2WPresentationRequest](-w2-w-presentation-request/index.md) | [release]<br>[W2WPresentationRequest](-w2-w-presentation-request/index.md) |
| [CredentialIssuance](-credential-issuance/index.md) | [release]<br>[CredentialIssuance](-credential-issuance/index.md) |
| [CredentialReissuance](-credential-reissuance/index.md) | [release]<br>[CredentialReissuance](-credential-reissuance/index.md) |
| [CredentialDeletion](-credential-deletion/index.md) | [release]<br>[CredentialDeletion](-credential-deletion/index.md) |
| [PseudonymGeneration](-pseudonym-generation/index.md) | [release]<br>[PseudonymGeneration](-pseudonym-generation/index.md) |
| [PseudonymDeletion](-pseudonym-deletion/index.md) | [release]<br>[PseudonymDeletion](-pseudonym-deletion/index.md) |
| [CertificateIssuance](-certificate-issuance/index.md) | [release]<br>[CertificateIssuance](-certificate-issuance/index.md) |
| [CertificateDeletion](-certificate-deletion/index.md) | [release]<br>[CertificateDeletion](-certificate-deletion/index.md) |
| [SigningSealing](-signing-sealing/index.md) | [release]<br>[SigningSealing](-signing-sealing/index.md) |
| [DataDeletionRequest](-data-deletion-request/index.md) | [release]<br>[DataDeletionRequest](-data-deletion-request/index.md) |
| [DPAReport](-d-p-a-report/index.md) | [release]<br>[DPAReport](-d-p-a-report/index.md) |
| [OtherTransaction](-other-transaction/index.md) | [release]<br>[OtherTransaction](-other-transaction/index.md) |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[TransactionType](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [TransactionType](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[TransactionType](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |