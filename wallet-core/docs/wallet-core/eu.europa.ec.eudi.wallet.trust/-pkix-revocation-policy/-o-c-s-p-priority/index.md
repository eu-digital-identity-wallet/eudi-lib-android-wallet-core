//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[PkixRevocationPolicy](../index.md)/[OCSPPriority](index.md)

# OCSPPriority

[release]\
[OCSPPriority](index.md)

Enables revocation checking with OCSP primary, CRL fallback. Java's default behavior.

Maps to: No options (Java's default PKIXRevocationChecker behavior)

Attempts OCSP first:

- 
   If OCSP fetch succeeds → uses OCSP
- 
   If OCSP fetch fails → falls back to CRL
- 
   If both fail → validation fails

## Properties

| Name | Summary |
|---|---|
| [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |