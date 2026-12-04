//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiReaderTrustStore](index.md)/[validateCertificationTrustPath](validate-certification-trust-path.md)

# validateCertificationTrustPath

[release]\
open override fun [validateCertificationTrustPath](validate-certification-trust-path.md)(chainToDocumentSigner: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)

Validates that the certificate chain is trusted according to ETSI trusted lists.

#### Return

true if the chain is trusted, false otherwise

#### Parameters

release

| | |
|---|---|
| chainToDocumentSigner | the certificate chain to validate |