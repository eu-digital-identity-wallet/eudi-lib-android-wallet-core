//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureReaderTrustStore](configure-reader-trust-store.md)

# configureReaderTrustStore

[release]\

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(readerTrustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { trustedCertificates(...) } instead.

#### Replace with

```kotlin
configureReaderAuthentication { trustedCertificates(readerTrustedCertificates) }
```
---

Configure the built-in ReaderTrustStore with a list of trusted certificates.

The [revocationPolicy](configure-reader-trust-store.md) controls certificate revocation checking (CRL/OCSP) during trust path validation. The default is RevocationPolicy.HardFail. For ETSI/LoTE-based trust, use [configureEtsiTrust](configure-etsi-trust.md) with `pkixRevocationPolicy(...)` instead.

Example:

```kotlin
configureReaderTrustStore(
    listOf(certificate1, certificate2),
    revocationPolicy = RevocationPolicy.SoftFail
)
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| readerTrustedCertificates | the reader trusted certificates |
| revocationPolicy | the certificate revocation checking policy (default RevocationPolicy.HardFail) |

#### See also

| |
|---|
| RevocationPolicy |

[release]\
fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(vararg readerTrustedCertificates: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { trustedCertificates(...) } instead.

#### Replace with

```kotlin
configureReaderAuthentication { trustedCertificates(*readerTrustedCertificates) }
```
---

Configure the built-in ReaderTrustStore with trusted certificates.

The [revocationPolicy](configure-reader-trust-store.md) controls certificate revocation checking (CRL/OCSP) during trust path validation. The default is RevocationPolicy.HardFail. For ETSI/LoTE-based trust, use [configureEtsiTrust](configure-etsi-trust.md) with `pkixRevocationPolicy(...)` instead.

Example:

```kotlin
configureReaderTrustStore(
    certificate1, certificate2,
    revocationPolicy = RevocationPolicy.SoftFail
)
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| readerTrustedCertificates | the reader trusted certificates |
| revocationPolicy | the certificate revocation checking policy (default RevocationPolicy.HardFail) |

#### See also

| |
|---|
| RevocationPolicy |

[release]\
fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), @[RawRes](https://developer.android.com/reference/kotlin/androidx/annotation/RawRes.html)vararg certificateRes: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { trustedCertificates(context, ...) } instead.

#### Replace with

```kotlin
configureReaderAuthentication { trustedCertificates(context, *certificateRes) }
```
---

Configure the built-in ReaderTrustStore with certificates loaded from raw resources.

The [revocationPolicy](configure-reader-trust-store.md) controls certificate revocation checking (CRL/OCSP) during trust path validation. The default is RevocationPolicy.HardFail. For ETSI/LoTE-based trust, use [configureEtsiTrust](configure-etsi-trust.md) with `pkixRevocationPolicy(...)` instead.

Example:

```kotlin
configureReaderTrustStore(
    context,
    R.raw.reader_cert_1, R.raw.reader_cert_2,
    revocationPolicy = RevocationPolicy.SoftFail
)
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| context | the context |
| certificateRes | the reader trusted certificates raw resources |
| revocationPolicy | the certificate revocation checking policy (default RevocationPolicy.HardFail) |

#### See also

| |
|---|
| RevocationPolicy |

[release]\
fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(readerTrustStore: ReaderTrustStore): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { trustStore(readerTrustStore) } instead.

#### Replace with

```kotlin
configureReaderAuthentication { trustStore(readerTrustStore) }
```
---

Configure the ReaderTrustStore with a custom implementation.

Use this to provide any custom ReaderTrustStore implementation. This takes priority over certificate-based configuration set via the other [configureReaderTrustStore](configure-reader-trust-store.md) overloads.

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| readerTrustStore | the custom reader trust store implementation |

[release]\
fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { trustStore(isChainTrusted) } instead.

#### Replace with

```kotlin
configureReaderAuthentication { trustStore(isChainTrusted) }
```
---

Configure the ReaderTrustStore with an ETSI-backed trust source.

Creates an [eu.europa.ec.eudi.wallet.trust.EtsiReaderTrustStore](../../eu.europa.ec.eudi.wallet.trust/-etsi-reader-trust-store/index.md) that delegates reader certificate chain validation to the given IsChainTrustedForEUDIW, using the VerificationContext.WalletRelyingPartyAccessCertificate verification context. This takes priority over certificate-based configuration.

Example:

```kotlin
val composeChainTrust: IsChainTrustedForEUDIW<...> = // from ETSI library
configureReaderTrustStore(composeChainTrust)
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| isChainTrusted | the ETSI chain trust validator |

[release]\
fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(block: [ReaderTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureReaderAuthentication { ... } instead.

#### Replace with

```kotlin
configureReaderAuthentication { alwaysRequire() }
```
---

Configure the ReaderTrustStore using the ETSI trust source from [configureEtsiTrust](configure-etsi-trust.md).

Creates an [eu.europa.ec.eudi.wallet.trust.EtsiReaderTrustStore](../../eu.europa.ec.eudi.wallet.trust/-etsi-reader-trust-store/index.md) that delegates reader certificate chain validation to the centrally configured ETSI trust source. Requires [configureEtsiTrust](configure-etsi-trust.md) to be called.

Example with default policy (ReaderAuthPolicy.EnforceIfPresent):

```kotlin
configureReaderTrustStore { }
```

Example requiring reader authentication for all presentations:

```kotlin
configureReaderTrustStore {
    readerAuthPolicy(ReaderAuthPolicy.AlwaysRequire)
}
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to the [ReaderTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-trust-config-builder/index.md) |

#### See also

| |
|---|
| [configureEtsiTrust](configure-etsi-trust.md) |
| [ReaderTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-trust-config-builder/index.md) |
| ReaderAuthPolicy |