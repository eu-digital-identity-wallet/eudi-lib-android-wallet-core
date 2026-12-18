//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[CrlSource](index.md)

# CrlSource

fun interface [CrlSource](index.md)

Supplies the CRLs for the revocation checking of a certification path, for example from a cache, so that they are not downloaded from the distribution points for every validation.

The platform's revocation checker verifies each supplied CRL. See [validateCertificationPath](../validate-certification-path.md) for what happens when a certificate has no supplied CRL.

A supplied CRL replaces a download, so a certificate revoked after that CRL was issued is accepted until a newer CRL is supplied or that CRL is past its `nextUpdate`. When two supplied CRLs cover the same certificate, the platform may use either, so supply only the newest.

The source is called for every validation that checks revocation, possibly concurrently, so an implementation must be thread safe and bound its own downloads.

Kept CRLs show which certificate issuers the wallet met and when, so an implementation should not keep them readable by other parties.

#### Inheritors

| |
|---|
| [CrlCache](../-crl-cache/index.md) |

## Functions

| Name | Summary |
|---|---|
| [crlsFor](crls-for.md) | [release]<br>abstract fun [crlsFor](crls-for.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustAnchor: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509CRL](https://developer.android.com/reference/kotlin/java/security/cert/X509CRL.html)&gt;<br>Returns the CRLs for the certificates of [certificationPath](crls-for.md), which has already been validated against [trustAnchor](crls-for.md) without revocation checking. An [InterruptedException](https://developer.android.com/reference/kotlin/java/lang/InterruptedException.html) ends the validation; another exception is logged and handled as if no CRLs were returned. |
| [validateCertificationPath](../validate-certification-path.md) | [release]<br>fun [CrlSource](index.md).[validateCertificationPath](../validate-certification-path.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, revocationPolicy: [RevocationPolicy](../-revocation-policy/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)<br>Validates [certificationPath](../validate-certification-path.md) against [trustedCertificates](../validate-certification-path.md) with the platform's PKIX validator and the CRLs of this source, and returns the trusted certificate that issued the last certificate of the path. |