//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiReaderTrustStore](index.md)/[EtsiReaderTrustStore](-etsi-reader-trust-store.md)

# EtsiReaderTrustStore

[release]\
constructor(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, verificationContext: VerificationContext = VerificationContext.WalletRelyingPartyAccessCertificate, coroutineContext: [CoroutineContext](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.coroutines/-coroutine-context/index.html) = Dispatchers.IO, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| isChainTrusted | the ETSI chain trust validator (supports LoTE, or combined sources) |
| verificationContext | the EUDI verification context for reader authentication         (defaults to VerificationContext.WalletRelyingPartyAccessCertificate) |
| coroutineContext | the coroutine context for the sync/async bridge         (defaults to Dispatchers.IO) |
| logger | optional [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md) for diagnostic output |