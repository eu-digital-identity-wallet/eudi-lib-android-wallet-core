//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlCache](index.md)/[CrlCache](-crl-cache.md)

# CrlCache

[release]\
constructor(store: [CrlStore](../-crl-store/index.md)? = null, refreshInterval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_REFRESH_INTERVAL, downloadTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_DOWNLOAD_TIMEOUT, errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null, clock: () -&gt; [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html) = Instant::now, fetch: ([URI](https://developer.android.com/reference/kotlin/java/net/URI.html)) -&gt; [X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html) = { download(it, downloadTimeout) })

#### Parameters

release

| | |
|---|---|
| store | where the CRLs are kept across restarts, or `null` to keep them in memory only. A failure of the store is passed to errorLogger: the CRL is then kept in memory only. |
| refreshInterval | how long a CRL is used before it is downloaded again; must be positive. With [Duration.INFINITE](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/-companion/-i-n-f-i-n-i-t-e.html), a CRL is downloaded again only at its `nextUpdate`. A longer interval delays seeing a revocation. |
| downloadTimeout | the upper bound for one download of the default fetch, without the name resolution of the host, from 1 millisecond to `Int.MAX_VALUE` milliseconds |
| errorLogger | called for a failed download and for a failure of store, with the exception; `null` reports nothing |
| clock | the current time |
| fetch | downloads the CRL of a distribution point; by default with [java.net.HttpURLConnection](https://developer.android.com/reference/kotlin/java/net/HttpURLConnection.html) within downloadTimeout |