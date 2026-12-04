//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[ReaderTrustConfigBuilder](index.md)

# ReaderTrustConfigBuilder

[release]\
class [~~ReaderTrustConfigBuilder~~](index.md)---

### Deprecated

Use configureReaderAuthentication { ... } instead.

#### Replace with

```kotlin
ReaderAuthenticationConfigBuilder
```
---

DSL builder for configuring reader trust and authentication policy when using the centralized ETSI trust source from [configureEtsiTrust](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-etsi-trust.md).

Example:

```kotlin
configureReaderTrustStore {
    readerAuthPolicy(ReaderAuthPolicy.AlwaysRequire)
}
```

## Constructors

| | |
|---|---|
| [ReaderTrustConfigBuilder](-reader-trust-config-builder.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [readerAuthPolicy](reader-auth-policy.md) | [release]<br>fun [readerAuthPolicy](reader-auth-policy.md)(policy: ReaderAuthPolicy)<br>Sets the reader authentication enforcement policy. |