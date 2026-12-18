//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlCache](index.md)/[crlsFor](crls-for.md)

# crlsFor

[release]\
open override fun [crlsFor](crls-for.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustAnchor: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html)&gt;

The CRL for each certificate of [certificationPath](crls-for.md) that has one.

#### Throws

| | |
|---|---|
| [InterruptedException](https://developer.android.com/reference/kotlin/java/lang/InterruptedException.html) | when the thread is interrupted |