//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[StatusListTrustConfig](index.md)

# StatusListTrustConfig

data class [StatusListTrustConfig](index.md)(val isChainTrustedForAttestation: IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, val classifications: AttestationClassifications?, val trustPolicy: [TrustPolicy](../-trust-policy/index.md))

Configuration for status list token trust verification.

Holds the trust source, optional attestation classifications, and the trust policy for verifying the signer of status list tokens (JWT or CWT) used in document revocation checks.

#### Parameters

release

| | |
|---|---|
| isChainTrustedForAttestation | the ETSI trust source for validating certificate chains |
| classifications | optional attestation classifications for mapping credentials to verification contexts |
| trustPolicy | the policy determining how to handle trust verification results |

## Constructors

| | |
|---|---|
| [StatusListTrustConfig](-status-list-trust-config.md) | [release]<br>constructor(isChainTrustedForAttestation: IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, classifications: AttestationClassifications?, trustPolicy: [TrustPolicy](../-trust-policy/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [classifications](classifications.md) | [release]<br>val [classifications](classifications.md): AttestationClassifications? |
| [isChainTrustedForAttestation](is-chain-trusted-for-attestation.md) | [release]<br>val [isChainTrustedForAttestation](is-chain-trusted-for-attestation.md): IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt; |
| [trustPolicy](trust-policy.md) | [release]<br>val [trustPolicy](trust-policy.md): [TrustPolicy](../-trust-policy/index.md) |