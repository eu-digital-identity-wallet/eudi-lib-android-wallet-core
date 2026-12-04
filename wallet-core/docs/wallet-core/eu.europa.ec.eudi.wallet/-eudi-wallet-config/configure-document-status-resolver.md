//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureDocumentStatusResolver](configure-document-status-resolver.md)

# configureDocumentStatusResolver

[release]\
fun [configureDocumentStatusResolver](configure-document-status-resolver.md)(clockSkewInMinutes: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html)): [EudiWalletConfig](index.md)

Configure the document status resolver clock skew. This allows to configure the clock skew for the provided document status resolver.

[release]\
fun [configureDocumentStatusResolver](configure-document-status-resolver.md)(block: [DocumentStatusResolverConfigBuilder](../../eu.europa.ec.eudi.wallet.statium/-document-status-resolver-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)

Configure the document status resolver with clock skew and optional ETSI trust verification for status list token signers.

When [configureEtsiTrust](configure-etsi-trust.md) is also called, `trustSource()` and `classifications()` inside the `configureTrust` block are optional — they default to the centrally configured ETSI trust source. Explicit calls override the defaults.

Example:

```kotlin
configureDocumentStatusResolver {
    clockSkew(5)
    configureTrust {
        trustSource(myComposeChainTrust)
        classifications(myClassifications)
        policy {
            default(TrustPolicy.Action.ENFORCE)
        }
    }
}
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to the [DocumentStatusResolverConfigBuilder](../../eu.europa.ec.eudi.wallet.statium/-document-status-resolver-config-builder/index.md) |

#### See also

| |
|---|
| [DocumentStatusResolverConfigBuilder](../../eu.europa.ec.eudi.wallet.statium/-document-status-resolver-config-builder/index.md) |
| [configureEtsiTrust](configure-etsi-trust.md) |