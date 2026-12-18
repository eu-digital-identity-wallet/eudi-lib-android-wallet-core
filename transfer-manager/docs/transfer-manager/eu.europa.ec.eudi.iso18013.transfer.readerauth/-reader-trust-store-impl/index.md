//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../index.md)/[ReaderTrustStoreImpl](index.md)

# ReaderTrustStoreImpl

class [ReaderTrustStoreImpl](index.md)(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, profileValidation: [ProfileValidation](../../eu.europa.ec.eudi.iso18013.transfer.readerauth.profile/-profile-validation/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html) = DEFAULT_ERROR_LOGGER, revocationPolicy: [RevocationPolicy](../-revocation-policy/index.md) = RevocationPolicy.HardFail, crlSource: [CrlSource](../-crl-source/index.md)?, revocationCheckTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [ReaderTrustStore](../-reader-trust-store/index.md)

#### Parameters

release

| | |
|---|---|
| crlSource | supplies the CRLs for the revocation checking, or `null` to let the platform download every CRL from its distribution point; see [CrlSource](../-crl-source/index.md) |
| revocationCheckTimeout | the upper bound for the validation of a trust path against the trusted certificates, with its revocation checking, or `null` (the default) for no bound; must be positive. The profile validation that follows is not bounded. With a bound, the validation runs on a worker thread, which also calls crlSource and may call errorLogger; errorLogger is also called on the calling thread. At most four such validations run at once, across all trust stores; the others wait within their bound. When the bound is exceeded, the validation fails, except under [RevocationPolicy.SoftFail](../-revocation-policy/-soft-fail/index.md) without a crlSource, where a path that is valid without revocation checking is accepted. A CRL download of the platform does not stop when the bound is exceeded, and keeps its worker busy until it ends; while four workers are busy, the validations of every trust store wait until their bound is exceeded. |

## Constructors

| | |
|---|---|
| [ReaderTrustStoreImpl](-reader-trust-store-impl.md) | [release]<br>constructor(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, profileValidation: [ProfileValidation](../../eu.europa.ec.eudi.iso18013.transfer.readerauth.profile/-profile-validation/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html) = DEFAULT_ERROR_LOGGER, revocationPolicy: [RevocationPolicy](../-revocation-policy/index.md) = RevocationPolicy.HardFail, crlSource: [CrlSource](../-crl-source/index.md)?, revocationCheckTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null)constructor(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, profileValidation: [ProfileValidation](../../eu.europa.ec.eudi.iso18013.transfer.readerauth.profile/-profile-validation/index.md), errorLogger: (tag: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html) = DEFAULT_ERROR_LOGGER, revocationPolicy: [RevocationPolicy](../-revocation-policy/index.md) = RevocationPolicy.HardFail)<br>Creates a trust store without a [CrlSource](../-crl-source/index.md) and without a revocation check timeout. |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [createCertificationTrustPath](create-certification-trust-path.md) | [release]<br>open override fun [createCertificationTrustPath](create-certification-trust-path.md)(chain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;?<br>This method creates a certification trust path by finding a certificate in the trust store that is the issuer of a certificate in the certificate chain. It returns `null` if no trusted certificate can be found. |
| [validateCertificationTrustPath](validate-certification-trust-path.md) | [release]<br>open override fun [validateCertificationTrustPath](validate-certification-trust-path.md)(chainToDocumentSigner: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Validates the certification trust path of a document signer. |