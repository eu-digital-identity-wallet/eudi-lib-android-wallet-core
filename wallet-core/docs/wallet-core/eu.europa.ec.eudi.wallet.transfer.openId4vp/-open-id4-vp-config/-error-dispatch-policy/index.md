//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[ErrorDispatchPolicy](index.md)

# ErrorDispatchPolicy

[release]\
enum [ErrorDispatchPolicy](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[OpenId4VpConfig.ErrorDispatchPolicy](index.md)&gt; 

Policy deciding to which verifiers the wallet sends a protocol-level error response (OpenID4VP section 8.5) when it rejects an authorization request.

## Entries

| | |
|---|---|
| [AllClients](-all-clients/index.md) | [release]<br>[AllClients](-all-clients/index.md)<br>Errors are sent to every verifier, including verifiers that failed authentication. Useful to help relying parties debug their access certificate setup in non-production environments. |
| [OnlyAuthenticatedClients](-only-authenticated-clients/index.md) | [release]<br>[OnlyAuthenticatedClients](-only-authenticated-clients/index.md)<br>Errors are sent only to verifiers that were successfully authenticated. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[OpenId4VpConfig.ErrorDispatchPolicy](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [OpenId4VpConfig.ErrorDispatchPolicy](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[OpenId4VpConfig.ErrorDispatchPolicy](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |