//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[DocumentStatusResolverConfigBuilder](index.md)

# DocumentStatusResolverConfigBuilder

[release]\
class [DocumentStatusResolverConfigBuilder](index.md)

DSL builder for configuring the document status resolver.

Allows configuring both the clock skew and optional ETSI trust verification for status list token signers.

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

## Constructors

| | |
|---|---|
| [DocumentStatusResolverConfigBuilder](-document-status-resolver-config-builder.md) | [release]<br>constructor() |

## Properties

| Name | Summary |
|---|---|
| [clockSkew](clock-skew.md) | [release]<br>var [clockSkew](clock-skew.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) |

## Functions

| Name | Summary |
|---|---|
| [clockSkew](clock-skew.md) | [release]<br>fun [clockSkew](clock-skew.md)(minutes: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html))<br>Sets the allowed clock skew in minutes for status list token verification. |
| [configureTrust](configure-trust.md) | [release]<br>fun [configureTrust](configure-trust.md)(block: [StatusListTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html))<br>Configures ETSI trust verification for status list token signers. |