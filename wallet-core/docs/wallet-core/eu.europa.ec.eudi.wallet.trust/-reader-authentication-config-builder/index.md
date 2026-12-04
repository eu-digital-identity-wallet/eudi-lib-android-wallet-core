//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[ReaderAuthenticationConfigBuilder](index.md)

# ReaderAuthenticationConfigBuilder

class [ReaderAuthenticationConfigBuilder](index.md)

DSL builder for unified reader authentication configuration.

Replaces the scattered `configureReaderTrustStore` overloads and `configureReaderAuthPolicy` with a single entry point that bundles trust material and enforcement intent together.

The builder is stored at configuration time and executed at [EudiWallet.Builder.build()](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md) time, so that deferred trust sources (e.g. ETSI) are available.

Example:

```kotlin
configureReaderAuthentication {
    trustedCertificates(cert1, cert2)
    revocationPolicy(RevocationPolicy.SoftFail)
    enforceIfPresent()
}
```

#### See also

| |
|---|
| [EudiWalletConfig.configureReaderAuthentication](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-reader-authentication.md) |

## Constructors

| | |
|---|---|
| [ReaderAuthenticationConfigBuilder](-reader-authentication-config-builder.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [alwaysRequire](always-require.md) | [release]<br>fun [alwaysRequire](always-require.md)() |
| [doNotEnforce](do-not-enforce.md) | [release]<br>fun [doNotEnforce](do-not-enforce.md)() |
| [enforceIfPresent](enforce-if-present.md) | [release]<br>fun [enforceIfPresent](enforce-if-present.md)() |
| [revocationPolicy](revocation-policy.md) | [release]<br>fun [revocationPolicy](revocation-policy.md)(policy: RevocationPolicy) |
| [trustedCertificates](trusted-certificates.md) | [release]<br>fun [trustedCertificates](trusted-certificates.md)(certificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;)<br>fun [trustedCertificates](trusted-certificates.md)(vararg certificates: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html))<br>fun [trustedCertificates](trusted-certificates.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), @[RawRes](https://developer.android.com/reference/kotlin/androidx/annotation/RawRes.html)vararg certificateRes: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)) |
| [trustSource](trust-source.md) | [release]<br>fun [trustSource](trust-source.md)(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)<br>fun [trustSource](trust-source.md)(readerTrustStore: ReaderTrustStore) |