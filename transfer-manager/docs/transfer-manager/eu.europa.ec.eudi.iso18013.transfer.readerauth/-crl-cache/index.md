//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlCache](index.md)

# CrlCache

class [CrlCache](index.md)(store: [CrlStore](../-crl-store/index.md)? = null, refreshInterval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_REFRESH_INTERVAL, downloadTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_DOWNLOAD_TIMEOUT, errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null, clock: () -&gt; [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html) = Instant::now, fetch: ([URI](https://developer.android.com/reference/kotlin/java/net/URI.html)) -&gt; [X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html) = { download(it, downloadTimeout) }) : [CrlSource](../-crl-source/index.md)

A [CrlSource](../-crl-source/index.md) that downloads the CRLs from the certificates' HTTP(S) CRL distribution points and keeps them, so that a validation does not download them every time.

For each certificate, it serves the newest CRL that it keeps, and never a CRL older than one of the same issuer that it keeps for the certificate's distribution points, also when that one is past its `nextUpdate`. It downloads the CRL again once refreshInterval has passed since the download or the CRL's `nextUpdate` is reached; if the download fails, it serves the kept CRL as long as the platform would use it. Only CRLs that the platform's revocation checker would use for the certificate are served or kept. A certificate without an HTTP(S) distribution point, or whose CRL cannot be downloaded, gets no CRL.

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

## Constructors

| | |
|---|---|
| [CrlCache](-crl-cache.md) | [release]<br>constructor(store: [CrlStore](../-crl-store/index.md)? = null, refreshInterval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_REFRESH_INTERVAL, downloadTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_DOWNLOAD_TIMEOUT, errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null, clock: () -&gt; [Instant](https://developer.android.com/reference/kotlin/java/time/Instant.html) = Instant::now, fetch: ([URI](https://developer.android.com/reference/kotlin/java/net/URI.html)) -&gt; [X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html) = { download(it, downloadTimeout) }) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [crlsFor](crls-for.md) | [release]<br>open override fun [crlsFor](crls-for.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustAnchor: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html)&gt;<br>The CRL for each certificate of [certificationPath](crls-for.md) that has one. |
| [validateCertificationPath](../validate-certification-path.md) | [release]<br>fun [CrlSource](../-crl-source/index.md).[validateCertificationPath](../validate-certification-path.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, revocationPolicy: [RevocationPolicy](../-revocation-policy/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)<br>Validates [certificationPath](../validate-certification-path.md) against [trustedCertificates](../validate-certification-path.md) with the platform's PKIX validator and the CRLs of this source, and returns the trusted certificate that issued the last certificate of the path. |