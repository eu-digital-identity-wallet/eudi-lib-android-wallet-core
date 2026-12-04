//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[PkixRevocationPolicy](../index.md)/[CRLOnly](index.md)

# CRLOnly

[release]\
[CRLOnly](index.md)

Enables revocation checking with CRL only, no OCSP fallback.

Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS + NO_FALLBACK`

Only uses CRL:

- 
   If CRL fetch succeeds → uses CRL
- 
   If CRL fetch fails → validation fails (no OCSP fallback)

## Properties

| Name | Summary |
|---|---|
| [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |