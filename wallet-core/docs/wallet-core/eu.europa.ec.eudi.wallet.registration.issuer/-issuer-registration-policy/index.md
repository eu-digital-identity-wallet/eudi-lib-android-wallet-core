//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.issuer](../index.md)/[IssuerRegistrationPolicy](index.md)

# IssuerRegistrationPolicy

[release]\
enum [IssuerRegistrationPolicy](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[IssuerRegistrationPolicy](index.md)&gt; 

Whether the wallet validates a credential issuer's registration certificate during OpenID4VCI issuance.

The registration certificate is carried in the signed issuer metadata, so [Enabled](-enabled/index.md) validation only runs when signed metadata is required (`configureIssuerTrust`, whose default is `requireSignedMetadata()`); otherwise it is skipped.

## Entries

| | |
|---|---|
| [Enabled](-enabled/index.md) | [release]<br>[Enabled](-enabled/index.md)<br>The issuer registration certificate is validated and its outcome surfaced; the issuance stops when it fails validation or the offered attestations are outside its registered scope (default). |
| [Disabled](-disabled/index.md) | [release]<br>[Disabled](-disabled/index.md)<br>The issuer registration certificate is neither validated nor surfaced. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[IssuerRegistrationPolicy](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [IssuerRegistrationPolicy](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[IssuerRegistrationPolicy](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |