//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration.relyingparty](../index.md)/[WrpRegistrationPolicy](index.md)

# WrpRegistrationPolicy

[release]\
enum [WrpRegistrationPolicy](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[WrpRegistrationPolicy](index.md)&gt; 

Whether the relying party's registration certificate is handled during presentation requests.

## Entries

| | |
|---|---|
| [Disabled](-disabled/index.md) | [release]<br>[Disabled](-disabled/index.md)<br>The registration certificate is neither validated nor surfaced to the user. |
| [Enabled](-enabled/index.md) | [release]<br>[Enabled](-enabled/index.md)<br>The registration certificate is validated and its outcome is surfaced to the user (the default). A certificate that cannot be validated, and a request that asks for attributes outside the registered scope, are shown to the user as warnings to approve before sharing. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[WrpRegistrationPolicy](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [WrpRegistrationPolicy](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[WrpRegistrationPolicy](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |