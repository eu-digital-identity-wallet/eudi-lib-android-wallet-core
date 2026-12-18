//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[PkixRevocationPolicy](../index.md)/[SoftFail](index.md)

# SoftFail

[release]\
[SoftFail](index.md)

Enables revocation checking with CRL only, no OCSP fallback, allowing the revocation check to succeed if the CRL cannot be obtained because of a network error. A revoked certificate is still rejected. With a CRL source ([EudiWalletConfig.configureCrlSource](../../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-crl-source.md)), only a missing CRL of the signer is tolerated, and a CA certificate without a CRL is rejected.

Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS + NO_FALLBACK + SOFT_FAIL`; with a CRL source, `PREFER_CRLS + NO_FALLBACK`.

## Properties

| Name | Summary |
|---|---|
| [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593) | [release]<br>val [name](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-372974862%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593) | [release]<br>val [ordinal](../../-trust-policy/-action/-i-n-f-o-r-m/index.md#-739389684%2FProperties%2F-946843593): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) |