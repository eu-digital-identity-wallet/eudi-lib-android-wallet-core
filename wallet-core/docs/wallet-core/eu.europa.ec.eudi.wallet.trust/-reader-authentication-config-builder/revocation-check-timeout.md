//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[ReaderAuthenticationConfigBuilder](index.md)/[revocationCheckTimeout](revocation-check-timeout.md)

# revocationCheckTimeout

[release]\
fun [revocationCheckTimeout](revocation-check-timeout.md)(timeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)?)

The upper bound for each validation of a reader's certificate chain against [trustedCertificates](trusted-certificates.md), or `null` (the default) for no bound. When it is exceeded, the validation fails, except under RevocationPolicy.SoftFail without a CRL source ([configureCrlSource](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-crl-source.md)), where a chain that is valid without revocation checking is accepted. It does not apply to [trustSource](trust-source.md) or to the trust source of [configureEtsiTrust](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-etsi-trust.md).

#### Parameters

release

| | |
|---|---|
| timeout | the upper bound, or `null` for no bound |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when [timeout](revocation-check-timeout.md) is not positive |