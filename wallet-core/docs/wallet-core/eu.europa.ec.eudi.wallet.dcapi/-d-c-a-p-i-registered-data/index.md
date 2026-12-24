//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIRegisteredData](index.md)

# DCAPIRegisteredData

[release]\
enum [DCAPIRegisteredData](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[DCAPIRegisteredData](index.md)&gt; 

The data of each document that the wallet registers with Android Credential Manager, which uses it to decide which documents the credential picker offers for a request.

In both cases the registration has the document type (`docType` or `vct`), the document name, the issuer logo, the protocols and the signature algorithms of the credentials.

## Entries

| | |
|---|---|
| [TYPES_ONLY](-t-y-p-e-s_-o-n-l-y/index.md) | [release]<br>[TYPES_ONLY](-t-y-p-e-s_-o-n-l-y/index.md)<br>No claims of the document and no values. The picker offers every document of the requested type, also when the document does not have a requested claim, and shows the requested claims without values. The registration also has the claim names that the issuer declares for the document type, whether the document has them or not. |
| [TYPES_AND_ATTRIBUTES](-t-y-p-e-s_-a-n-d_-a-t-t-r-i-b-u-t-e-s/index.md) | [release]<br>[TYPES_AND_ATTRIBUTES](-t-y-p-e-s_-a-n-d_-a-t-t-r-i-b-u-t-e-s/index.md)<br>Every claim of the document with its value. The picker offers only the documents that have the requested claims and match the requested values, and shows the claims with their values. For an `org-iso-mdoc` request of version 1.0, a document with at least one requested element is offered. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[DCAPIRegisteredData](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [DCAPIRegisteredData](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[DCAPIRegisteredData](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |