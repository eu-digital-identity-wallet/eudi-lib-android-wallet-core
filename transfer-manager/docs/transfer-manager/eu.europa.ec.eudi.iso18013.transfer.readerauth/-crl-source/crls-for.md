//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlSource](index.md)/[crlsFor](crls-for.md)

# crlsFor

[release]\
abstract fun [crlsFor](crls-for.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustAnchor: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html)&gt;

Returns the CRLs for the certificates of [certificationPath](crls-for.md), which has already been validated against [trustAnchor](crls-for.md) without revocation checking. An [InterruptedException](https://developer.android.com/reference/kotlin/java/lang/InterruptedException.html) ends the validation; another exception is logged and handled as if no CRLs were returned.

#### Parameters

release

| | |
|---|---|
| certificationPath | the certificates to check, starting with the signer |
| trustAnchor | the trusted certificate that issued the last certificate of [certificationPath](crls-for.md) |
| trustedCertificates | the trusted certificates of the validation, [trustAnchor](crls-for.md) among them |