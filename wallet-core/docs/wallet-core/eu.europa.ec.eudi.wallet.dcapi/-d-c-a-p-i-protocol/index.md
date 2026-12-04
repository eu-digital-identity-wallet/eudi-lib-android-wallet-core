//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIProtocol](index.md)

# DCAPIProtocol

[release]\
enum [DCAPIProtocol](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[DCAPIProtocol](index.md)&gt; 

The Digital Credential API (DCAPI) protocols the wallet can process.

Enable the protocols the wallet should accept through [DCAPIConfig.supportedProtocols](../-d-c-a-p-i-config/supported-protocols.md). Only the enabled protocols are processed; a request for any other protocol is rejected.

## Entries

| | |
|---|---|
| [ISO_MDOC](-i-s-o_-m-d-o-c/index.md) | [release]<br>[ISO_MDOC](-i-s-o_-m-d-o-c/index.md)<br>ISO mdoc presentation, as defined in ISO/IEC TS 18013-7:2025 Annex C. |
| [OPENID4VP_V1_SIGNED](-o-p-e-n-i-d4-v-p_-v1_-s-i-g-n-e-d/index.md) | [release]<br>[OPENID4VP_V1_SIGNED](-o-p-e-n-i-d4-v-p_-v1_-s-i-g-n-e-d/index.md)<br>OpenID4VP 1.0 over the Digital Credential API, using a signed request. |
| [OPENID4VP_V1_UNSIGNED](-o-p-e-n-i-d4-v-p_-v1_-u-n-s-i-g-n-e-d/index.md) | [release]<br>[OPENID4VP_V1_UNSIGNED](-o-p-e-n-i-d4-v-p_-v1_-u-n-s-i-g-n-e-d/index.md)<br>OpenID4VP 1.0 over the Digital Credential API, using an unsigned request. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[DCAPIProtocol](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [identifier](identifier.md) | [release]<br>val [identifier](identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the protocol identifier as it appears in the request. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [DCAPIProtocol](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[DCAPIProtocol](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |