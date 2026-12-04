//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[PkixRevocationPolicy](../index.md)/[SoftFail](index.md)

# SoftFail

[release]\
[SoftFail](index.md)

Enables revocation checking with CRL only, no OCSP fallback, allowing the revocation check to succeed if the CRL cannot be obtained because of a network error. A revoked certificate is still rejected.

Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS + NO_FALLBACK + SOFT_FAIL`

## Properties

| Name | Summary |
|---|---|
| [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |