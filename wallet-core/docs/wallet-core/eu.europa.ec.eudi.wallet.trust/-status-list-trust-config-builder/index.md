//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[StatusListTrustConfigBuilder](index.md)

# StatusListTrustConfigBuilder

[release]\
class [StatusListTrustConfigBuilder](index.md)

DSL builder for constructing a [StatusListTrustConfig](../-status-list-trust-config/index.md).

A trust source must be provided via one of the [trustSource](trust-source.md) overloads. When using IsChainTrustedForEUDIW or ComposeChainTrust as the trust source, [classifications](classifications.md) must also be provided so the builder can construct an IsChainTrustedForAttestation instance.

Example:

```kotlin
val config = StatusListTrustConfigBuilder().apply {
    trustSource(myComposeChainTrust)
    classifications(myClassifications)
    policy {
        default(TrustPolicy.Action.ENFORCE)
        forContext(VerificationContext.PID, TrustPolicy.Action.INFORM)
    }
}.build()
```

## Constructors

| | |
|---|---|
| [StatusListTrustConfigBuilder](-status-list-trust-config-builder.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [classifications](classifications.md) | [release]<br>fun [classifications](classifications.md)(classifications: AttestationClassifications)<br>Sets the attestation classifications used to map credential types to verification contexts. |
| [policy](policy.md) | [release]<br>fun [policy](policy.md)(block: [TrustPolicy.Builder](../-trust-policy/-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html))<br>Configures the trust policy using the [TrustPolicy.Builder](../-trust-policy/-builder/index.md) DSL. |
| [trustSource](trust-source.md) | [release]<br>fun [trustSource](trust-source.md)(source: ComposeChainTrust&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, VerificationContext, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)<br>Sets the trust source from a ComposeChainTrust instance.<br>[release]<br>fun [trustSource](trust-source.md)(source: IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)<br>Sets the trust source from a pre-built IsChainTrustedForAttestation.<br>[release]<br>fun [trustSource](trust-source.md)(source: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)<br>Sets the trust source from an IsChainTrustedForEUDIW instance. |