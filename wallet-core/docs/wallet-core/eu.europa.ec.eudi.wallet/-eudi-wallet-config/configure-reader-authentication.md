//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureReaderAuthentication](configure-reader-authentication.md)

# configureReaderAuthentication

[release]\
fun [configureReaderAuthentication](configure-reader-authentication.md)(block: [ReaderAuthenticationConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-authentication-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)

Configure reader authentication using the unified DSL.

This replaces the scattered `configureReaderTrustStore` overloads and `configureReaderAuthPolicy` with a single entry point that bundles trust material and enforcement intent together.

The block is stored at configuration time and executed at [EudiWallet.Builder.build()](../-eudi-wallet/index.md) time so that deferred trust sources (e.g. from [configureEtsiTrust](configure-etsi-trust.md)) are available.

The default enforcement is `enforceIfPresent()`. When enforcement is set to `enforceIfPresent()` or `alwaysRequire()` but no trust material is configured (and no central ETSI trust source is available), an [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) is thrown at build time. Call `doNotEnforce()` to explicitly opt out.

Example with static certificates:

```kotlin
configureReaderAuthentication {
    trustedCertificates(cert1, cert2)
    revocationPolicy(RevocationPolicy.SoftFail)
    enforceIfPresent()
}
```

Example with ETSI trust (from [configureEtsiTrust](configure-etsi-trust.md)):

```kotlin
configureEtsiTrust { ... }
configureReaderAuthentication {
    alwaysRequire()
}
```

Example opting out of enforcement:

```kotlin
configureReaderAuthentication {
    trustedCertificates(cert1)
    doNotEnforce()
}
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to [ReaderAuthenticationConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-authentication-config-builder/index.md) |

#### See also

| |
|---|
| [ReaderAuthenticationConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-authentication-config-builder/index.md) |
| ReaderAuthPolicy |