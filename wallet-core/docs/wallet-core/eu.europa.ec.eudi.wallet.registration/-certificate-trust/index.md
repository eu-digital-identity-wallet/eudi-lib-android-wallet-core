//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[CertificateTrust](index.md)

# CertificateTrust

[release]\
fun interface [CertificateTrust](index.md)

Establishes whether a certificate chain is trusted.

## Functions

| Name | Summary |
|---|---|
| [isTrusted](is-trusted.md) | [release]<br>abstract suspend fun [isTrusted](is-trusted.md)(chain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Returns whether the given certificate [chain](is-trusted.md) is trusted, the leaf certificate first. |