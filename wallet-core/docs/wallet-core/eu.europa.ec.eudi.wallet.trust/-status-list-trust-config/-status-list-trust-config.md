//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[StatusListTrustConfig](index.md)/[StatusListTrustConfig](-status-list-trust-config.md)

# StatusListTrustConfig

[release]\
constructor(isChainTrustedForAttestation: IsChainTrustedForAttestation&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, classifications: AttestationClassifications?, trustPolicy: [TrustPolicy](../-trust-policy/index.md))

#### Parameters

release

| | |
|---|---|
| isChainTrustedForAttestation | the ETSI trust source for validating certificate chains |
| classifications | optional attestation classifications for mapping credentials to verification contexts |
| trustPolicy | the policy determining how to handle trust verification results |