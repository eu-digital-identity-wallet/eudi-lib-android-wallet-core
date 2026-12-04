//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../index.md)/[KeyProtectionUnsupportedException](../index.md)/[Protection](index.md)

# Protection

[release]\
enum [Protection](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[KeyProtectionUnsupportedException.Protection](index.md)&gt; 

A key protection that the device may not support.

## Entries

| | |
|---|---|
| [UserAuthentication](-user-authentication/index.md) | [release]<br>[UserAuthentication](-user-authentication/index.md)<br>User authentication; the device must be secured with a PIN, pattern or password. |
| [StrongBox](-strong-box/index.md) | [release]<br>[StrongBox](-strong-box/index.md)<br>StrongBox. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[KeyProtectionUnsupportedException.Protection](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [KeyProtectionUnsupportedException.Protection](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[KeyProtectionUnsupportedException.Protection](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |