//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[RegistrationFailureReason](index.md)

# RegistrationFailureReason

[release]\
enum [RegistrationFailureReason](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[RegistrationFailureReason](index.md)&gt; 

The reason a registration certificate, of a relying party or a credential issuer, could not be validated.

## Entries

| | |
|---|---|
| [CERTIFICATE_ABSENT](-c-e-r-t-i-f-i-c-a-t-e_-a-b-s-e-n-t/index.md) | [release]<br>[CERTIFICATE_ABSENT](-c-e-r-t-i-f-i-c-a-t-e_-a-b-s-e-n-t/index.md)<br>No registration certificate was carried: the request carried none, or for a credential issuer the issuer metadata carries none. |
| [MALFORMED](-m-a-l-f-o-r-m-e-d/index.md) | [release]<br>[MALFORMED](-m-a-l-f-o-r-m-e-d/index.md)<br>The certificate is malformed and could not be parsed. |
| [STATUS_MISSING](-s-t-a-t-u-s_-m-i-s-s-i-n-g/index.md) | [release]<br>[STATUS_MISSING](-s-t-a-t-u-s_-m-i-s-s-i-n-g/index.md)<br>The certificate does not carry the required status list reference. |
| [SIGNATURE_INVALID](-s-i-g-n-a-t-u-r-e_-i-n-v-a-l-i-d/index.md) | [release]<br>[SIGNATURE_INVALID](-s-i-g-n-a-t-u-r-e_-i-n-v-a-l-i-d/index.md)<br>The certificate signature could not be cryptographically verified. |
| [UNTRUSTED_PROVIDER](-u-n-t-r-u-s-t-e-d_-p-r-o-v-i-d-e-r/index.md) | [release]<br>[UNTRUSTED_PROVIDER](-u-n-t-r-u-s-t-e-d_-p-r-o-v-i-d-e-r/index.md)<br>The certificate was not issued by a valid trusted provider of registration certificates. |
| [EXPIRED](-e-x-p-i-r-e-d/index.md) | [release]<br>[EXPIRED](-e-x-p-i-r-e-d/index.md)<br>The certificate had expired. |
| [REVOKED](-r-e-v-o-k-e-d/index.md) | [release]<br>[REVOKED](-r-e-v-o-k-e-d/index.md)<br>The certificate had been revoked. |
| [REVOCATION_STATUS_UNKNOWN](-r-e-v-o-c-a-t-i-o-n_-s-t-a-t-u-s_-u-n-k-n-o-w-n/index.md) | [release]<br>[REVOCATION_STATUS_UNKNOWN](-r-e-v-o-c-a-t-i-o-n_-s-t-a-t-u-s_-u-n-k-n-o-w-n/index.md)<br>The certificate's revocation status could not be determined. |
| [NOT_BOUND_TO_REQUESTER](-n-o-t_-b-o-u-n-d_-t-o_-r-e-q-u-e-s-t-e-r/index.md) | [release]<br>[NOT_BOUND_TO_REQUESTER](-n-o-t_-b-o-u-n-d_-t-o_-r-e-q-u-e-s-t-e-r/index.md)<br>The certificate is not bound to the entity's access certificate: the one that signed the request, or on issuance the one that signed the issuer metadata. |
| [ENTITLEMENT_MISSING](-e-n-t-i-t-l-e-m-e-n-t_-m-i-s-s-i-n-g/index.md) | [release]<br>[ENTITLEMENT_MISSING](-e-n-t-i-t-l-e-m-e-n-t_-m-i-s-s-i-n-g/index.md)<br>The certificate does not confirm that the provider is registered for the operation at hand: on the issuance path, its `entitlements` do not cover issuing the offered attestations (ARF ISSU_24a for a PID, ISSU_34a for any other attestation). |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[RegistrationFailureReason](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [RegistrationFailureReason](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[RegistrationFailureReason](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |