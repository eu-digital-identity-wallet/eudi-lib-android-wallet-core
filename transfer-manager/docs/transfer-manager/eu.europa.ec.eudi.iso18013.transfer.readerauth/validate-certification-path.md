//[transfer-manager](../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](index.md)/[validateCertificationPath](validate-certification-path.md)

# validateCertificationPath

[release]\
fun [CrlSource](-crl-source/index.md).[validateCertificationPath](validate-certification-path.md)(certificationPath: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, revocationPolicy: [RevocationPolicy](-revocation-policy/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)

Validates [certificationPath](validate-certification-path.md) against [trustedCertificates](validate-certification-path.md) with the platform's PKIX validator and the CRLs of this source, and returns the trusted certificate that issued the last certificate of the path.

The path is first validated without revocation checking; only a trusted path is given to the source. The platform's revocation checker then validates the path with the supplied CRLs. It downloads a CRL only when it does not accept a supplied one, for example because of its signature algorithm. A certificate without a supplied CRL is handled by [revocationPolicy](validate-certification-path.md):

- 
   [RevocationPolicy.HardFail](-revocation-policy/-hard-fail/index.md): the validation fails.
- 
   [RevocationPolicy.SoftFail](-revocation-policy/-soft-fail/index.md): the validation succeeds, and this is logged, only if the signer is the only certificate without a CRL and no supplied CRL of its issuer lists it.
- 
   [RevocationPolicy.NoCheck](-revocation-policy/-no-check/index.md): revocation is not checked and the source is not called.

#### Return

the trusted certificate that issued the last certificate of [certificationPath](validate-certification-path.md)

#### Parameters

release

| | |
|---|---|
| certificationPath | the certificates to check, starting with the signer, without a trusted certificate at the end |
| trustedCertificates | the trusted certificates |
| revocationPolicy | how a certificate without a CRL is handled |
| errorLogger | logs an exception from the source, and a signer accepted without a CRL |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when [certificationPath](validate-certification-path.md) is empty |
| [CertPathValidatorException](https://developer.android.com/reference/kotlin/java/security/cert/CertPathValidatorException.html) | when the path is not valid, a certificate is revoked, or a CRL is missing as described above |
| [NoSuchProviderException](https://developer.android.com/reference/kotlin/java/security/NoSuchProviderException.html) | when the platform's provider is not installed |
| [InterruptedException](https://developer.android.com/reference/kotlin/java/lang/InterruptedException.html) | when the source throws it |