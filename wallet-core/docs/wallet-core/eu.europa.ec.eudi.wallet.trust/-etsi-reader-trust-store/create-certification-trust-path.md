//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiReaderTrustStore](index.md)/[createCertificationTrustPath](create-certification-trust-path.md)

# createCertificationTrustPath

[release]\
open override fun [createCertificationTrustPath](create-certification-trust-path.md)(chain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;?

Creates a certification trust path by validating the chain against ETSI trusted lists.

#### Return

the chain plus the trust anchor certificate if trusted, null otherwise

#### Parameters

release

| | |
|---|---|
| chain | the certificate chain to validate |