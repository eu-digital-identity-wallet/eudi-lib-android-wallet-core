//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.trust](index.md)/[withEncryptedStore](with-encrypted-store.md)

# withEncryptedStore

[release]\
fun CrlCache.Companion.[withEncryptedStore](with-encrypted-store.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), refreshInterval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = CrlCache.DEFAULT_REFRESH_INTERVAL, downloadTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = CrlCache.DEFAULT_DOWNLOAD_TIMEOUT, httpClientFactory: () -&gt; HttpClient? = null, errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null): CrlCache

A CrlCache that keeps the CRLs in the app's cache directory, encrypted with a key in the Android Keystore, so that they survive a restart. Android may clear the cache directory; the CRLs are then downloaded again.

Hand it to [eu.europa.ec.eudi.wallet.EudiWalletConfig.configureCrlSource](../eu.europa.ec.eudi.wallet/-eudi-wallet-config/configure-crl-source.md).

#### Parameters

release

| | |
|---|---|
| context | the context whose cache directory keeps the CRLs |
| refreshInterval | how long a CRL is used before it is downloaded again; see CrlCache |
| downloadTimeout | the upper bound for one download; see CrlCache |
| httpClientFactory | creates the Ktor client that downloads the CRLs, or `null` to download them with [java.net.HttpURLConnection](https://developer.android.com/reference/kotlin/java/net/HttpURLConnection.html). It is called once; the client is kept for the life of the cache and is never closed. |
| errorLogger | called for a failed download and for a failure of the store; see CrlCache |