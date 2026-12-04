//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../index.md)/[WrpRegistrationValidator](index.md)

# WrpRegistrationValidator

[release]\
fun interface [WrpRegistrationValidator](index.md)

Validates a relying party registration certificate presented in a request and produces the resolved [WrpRegistrationInfo](../-wrp-registration-info/index.md).

## Functions

| Name | Summary |
|---|---|
| [validate](validate.md) | [release]<br>abstract suspend fun [validate](validate.md)(registrationCertificate: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)?, readerAccessChain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, requestedDocuments: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[RequestedDocument](../-requested-document/index.md)&gt;): [WrpRegistrationInfo](../-wrp-registration-info/index.md) |