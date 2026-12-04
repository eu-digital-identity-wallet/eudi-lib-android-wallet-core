//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[CertificateTrust](index.md)/[isTrusted](is-trusted.md)

# isTrusted

[release]\
abstract suspend fun [isTrusted](is-trusted.md)(chain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)

Returns whether the given certificate [chain](is-trusted.md) is trusted, the leaf certificate first.