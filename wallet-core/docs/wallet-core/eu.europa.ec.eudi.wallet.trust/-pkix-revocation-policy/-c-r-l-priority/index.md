//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[PkixRevocationPolicy](../index.md)/[CRLPriority](index.md)

# CRLPriority

[release]\
[CRLPriority](index.md)

Enables revocation checking with CRL primary, OCSP fallback. **(Default)**

Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS`

Attempts CRL first:

- 
   If CRL fetch succeeds → uses CRL
- 
   If CRL fetch fails → falls back to OCSP
- 
   If both fail → validation fails

## Properties

| Name | Summary |
|---|---|
| [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |