//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[StatusListTrustConfigBuilder](index.md)/[trustSource](trust-source.md)

# trustSource

[release]\
fun [trustSource](trust-source.md)(source: IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)

Sets the trust source from a pre-built IsChainTrustedForAttestation.

When using this overload, [classifications](classifications.md) is not required (the attestation already encapsulates the classification logic).

#### Parameters

release

| | |
|---|---|
| source | the pre-built attestation trust source |

[release]\
fun [trustSource](trust-source.md)(source: ComposeChainTrust&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, VerificationContext, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)

Sets the trust source from a ComposeChainTrust instance.

When using this overload, [classifications](classifications.md) must be provided before calling build.

#### Parameters

release

| | |
|---|---|
| source | the composed chain trust source |

[release]\
fun [trustSource](trust-source.md)(source: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;)

Sets the trust source from an IsChainTrustedForEUDIW instance.

When using this overload, [classifications](classifications.md) must be provided before calling build.

#### Parameters

release

| | |
|---|---|
| source | the EUDIW trust source |