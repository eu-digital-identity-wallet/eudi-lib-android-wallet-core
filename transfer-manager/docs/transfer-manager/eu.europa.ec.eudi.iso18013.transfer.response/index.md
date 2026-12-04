//[transfer-manager](../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [ReaderAuth](-reader-auth/index.md) | [release]<br>data class [ReaderAuth](-reader-auth/index.md)(val readerAuth: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), val readerSignIsValid: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), val readerCertificateChain: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, val readerCertificatedIsTrusted: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), val readerCommonName: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))<br>Reader authentication |
| [ReaderAuthPolicy](-reader-auth-policy/index.md) | [release]<br>sealed interface [ReaderAuthPolicy](-reader-auth-policy/index.md)<br>Policy for how reader authentication results are enforced during response generation. |
| [ReaderAuthPolicyException](-reader-auth-policy-exception/index.md) | [release]<br>class [ReaderAuthPolicyException](-reader-auth-policy-exception/index.md)(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [Exception](https://developer.android.com/reference/kotlin/java/lang/Exception.html)<br>Thrown when a [ReaderAuthPolicy](-reader-auth-policy/index.md) rejects a verifier request during response generation. |
| [Request](-request/index.md) | [release]<br>interface [Request](-request/index.md)<br>Interface for request |
| [RequestedDocument](-requested-document/index.md) | [release]<br>data class [RequestedDocument](-requested-document/index.md)(val docType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val nameSpaces: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;&gt; = emptyMap())<br>A document requested in a device request, used by the validator to determine whether the request asks for more than the relying party registered. |
| [RequestProcessor](-request-processor/index.md) | [release]<br>fun interface [RequestProcessor](-request-processor/index.md)<br>Interface for request processor. A request processor processes the raw request and returns a processed request. The processed request can be either a success or a failure. |
| [Response](-response/index.md) | [release]<br>interface [Response](-response/index.md)<br>Interface for response |
| [ResponseResult](-response-result/index.md) | [release]<br>sealed interface [ResponseResult](-response-result/index.md)<br>Represents the result of a response |
| [WrpRegistrationInfo](-wrp-registration-info/index.md) | [release]<br>interface [WrpRegistrationInfo](-wrp-registration-info/index.md)<br>Marker for the relying party registration information resolved for a request. |
| [WrpRegistrationValidator](-wrp-registration-validator/index.md) | [release]<br>fun interface [WrpRegistrationValidator](-wrp-registration-validator/index.md)<br>Validates a relying party registration certificate presented in a request and produces the resolved [WrpRegistrationInfo](-wrp-registration-info/index.md). |

## Properties

| Name | Summary |
|---|---|
| [EU_WRPRC_REQUEST_INFO_KEY](-e-u_-w-r-p-r-c_-r-e-q-u-e-s-t_-i-n-f-o_-k-e-y.md) | [release]<br>const val [EU_WRPRC_REQUEST_INFO_KEY](-e-u_-w-r-p-r-c_-r-e-q-u-e-s-t_-i-n-f-o_-k-e-y.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The `requestInfo` member of an ISO/IEC 18013-5 `ItemsRequest` that carries the relying party registration certificate (ETSI TS 119 472-2 clause 5.3.2). |
| [MSO_MDOC_FORMAT](-m-s-o_-m-d-o-c_-f-o-r-m-a-t.md) | [release]<br>const val [MSO_MDOC_FORMAT](-m-s-o_-m-d-o-c_-f-o-r-m-a-t.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The ISO/IEC-mdoc credential format identifier, used when reporting requested mdoc attestations. |