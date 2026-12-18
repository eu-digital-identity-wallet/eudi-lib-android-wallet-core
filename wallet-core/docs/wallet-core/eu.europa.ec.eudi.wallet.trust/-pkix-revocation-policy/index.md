//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[PkixRevocationPolicy](index.md)

# PkixRevocationPolicy

[release]\
enum [PkixRevocationPolicy](index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[PkixRevocationPolicy](index.md)&gt; 

Defines the PKIX revocation checking policy for ETSI LoTE certificate chain validation.

Each policy maps to specific [java.security.cert.PKIXRevocationChecker.Option](https://developer.android.com/reference/kotlin/java/security/cert/PKIXRevocationChecker.Option.html) flags that control how CRL and OCSP revocation data is fetched and validated during certificate chain verification.

**IMPORTANT**: The platform uses an `http://` CRL or OCSP endpoint only if the app's network security configuration permits cleartext traffic to its host; for apps that target Android 9 (API level 28) or higher, it is not permitted by default.

## Entries

| | |
|---|---|
| [Disabled](-disabled/index.md) | [release]<br>[Disabled](-disabled/index.md)<br>Disables revocation checking entirely. |
| [SoftFail](-soft-fail/index.md) | [release]<br>[SoftFail](-soft-fail/index.md)<br>Enables revocation checking with CRL only, no OCSP fallback, allowing the revocation check to succeed if the CRL cannot be obtained because of a network error. A revoked certificate is still rejected. With a CRL source ([EudiWalletConfig.configureCrlSource](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-crl-source.md)), only a missing CRL of the signer is tolerated, and a CA certificate without a CRL is rejected. |
| [CRLPriority](-c-r-l-priority/index.md) | [release]<br>[CRLPriority](-c-r-l-priority/index.md)<br>Enables revocation checking with CRL primary, OCSP fallback. **(Default)** |
| [CRLOnly](-c-r-l-only/index.md) | [release]<br>[CRLOnly](-c-r-l-only/index.md)<br>Enables revocation checking with CRL only, no OCSP fallback. |
| [OCSPPriority](-o-c-s-p-priority/index.md) | [release]<br>[OCSPPriority](-o-c-s-p-priority/index.md)<br>Enables revocation checking with OCSP primary, CRL fallback. Java's default behavior. |

## Properties

| Name | Summary |
|---|---|
| [entries](entries.md) | [release]<br>val [entries](entries.md): [EnumEntries](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.enums/-enum-entries/index.html)&lt;[PkixRevocationPolicy](index.md)&gt;<br>Returns a representation of an immutable list of all enum entries, in the order they're declared. |
| [name](../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |

## Functions

| Name | Summary |
|---|---|
| [valueOf](value-of.md) | [release]<br>fun [valueOf](value-of.md)(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [PkixRevocationPolicy](index.md)<br>Returns the enum constant of this type with the specified name. The string must match exactly an identifier used to declare an enum constant in this type. (Extraneous whitespace characters are not permitted.) |
| [values](values.md) | [release]<br>fun [values](values.md)(): [Array](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-array/index.html)&lt;[PkixRevocationPolicy](index.md)&gt;<br>Returns an array containing the constants of this enum type, in the order they're declared. |