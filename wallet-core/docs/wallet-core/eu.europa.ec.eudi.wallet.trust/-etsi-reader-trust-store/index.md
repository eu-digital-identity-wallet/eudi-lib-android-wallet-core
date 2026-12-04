//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiReaderTrustStore](index.md)

# EtsiReaderTrustStore

class [EtsiReaderTrustStore](index.md)(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, verificationContext: VerificationContext = VerificationContext.WalletRelyingPartyAccessCertificate, coroutineContext: [CoroutineContext](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.coroutines/-coroutine-context/index.html) = Dispatchers.IO, var logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : ReaderTrustStore

ReaderTrustStore implementation backed by ETSI Trusted Lists.

Delegates reader certificate chain validation to the ETSI library's IsChainTrustedForEUDIW, enabling dynamic trust anchor resolution from LoTE (ETSI TS 119 602)

This is a drop-in replacement for eu.europa.ec.eudi.iso18013.transfer.readerauth.ReaderTrustStoreImpl — configure it via [eu.europa.ec.eudi.wallet.EudiWalletConfig.configureReaderTrustStore](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-reader-trust-store.md) or eu.europa.ec.eudi.wallet.EudiWallet.setReaderTrustStore.

#### Parameters

release

| | |
|---|---|
| isChainTrusted | the ETSI chain trust validator (supports LoTE, or combined sources) |
| verificationContext | the EUDI verification context for reader authentication         (defaults to VerificationContext.WalletRelyingPartyAccessCertificate) |
| coroutineContext | the coroutine context for the sync/async bridge         (defaults to Dispatchers.IO) |
| logger | optional [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md) for diagnostic output |

## Constructors

| | |
|---|---|
| [EtsiReaderTrustStore](-etsi-reader-trust-store.md) | [release]<br>constructor(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;, verificationContext: VerificationContext = VerificationContext.WalletRelyingPartyAccessCertificate, coroutineContext: [CoroutineContext](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.coroutines/-coroutine-context/index.html) = Dispatchers.IO, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [logger](logger.md) | [release]<br>@[JvmField](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-field/index.html)<br>var [logger](logger.md): [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? |

## Functions

| Name | Summary |
|---|---|
| [createCertificationTrustPath](create-certification-trust-path.md) | [release]<br>open override fun [createCertificationTrustPath](create-certification-trust-path.md)(chain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;?<br>Creates a certification trust path by validating the chain against ETSI trusted lists. |
| [validateCertificationTrustPath](validate-certification-trust-path.md) | [release]<br>open override fun [validateCertificationTrustPath](validate-certification-trust-path.md)(chainToDocumentSigner: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Validates that the certificate chain is trusted according to ETSI trusted lists. |