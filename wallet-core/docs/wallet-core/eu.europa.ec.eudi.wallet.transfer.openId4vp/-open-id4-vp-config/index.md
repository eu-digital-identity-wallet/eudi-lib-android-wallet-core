//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../index.md)/[OpenId4VpConfig](index.md)

# OpenId4VpConfig

class [OpenId4VpConfig](index.md)

Configuration for OpenID4VP (OpenID for Verifiable Presentations) transfer operations.

This class provides comprehensive configuration options for OpenID4VP protocol implementation, including support for various client identification schemes, encryption algorithms, credential formats, and protocol schemes. It follows the OpenID4VP specification for secure verifiable credential presentations.

## Example Usage:

```kotlin
val config = OpenId4VpConfig.Builder()
   .withClientIdSchemes(
         listOf(
             ClientIdScheme.Preregistered(
                 listOf(
                     PreregisteredVerifier(
                     "VerifierClientId",
                     "VerifierLegalName",
                     "http://example.com")
                 )),
             ClientIdScheme.X509SanDns,
             ClientIdScheme.X509Hash,
             ClientIdScheme.RedirectUri
         )
    )
    .withSchemes(
        listOf(
            "eudi-openid4vp",
            "mdoc-openid4vp"
        )
    )
   .withEncryptionAlgorithms(EncryptionAlgorithm.ECDH_ES) //optional; this is the default
   .withEncryptionMethods(EncryptionMethod.A256GCM, EncryptionMethod.A128GCM) //optional; this is the default
   .withFormats(Format.MsoMdoc.ES256, Format.SdJwtVc.ES256)
   .build()
```

#### Since

1.0.0

#### See also

| |
|---|
| [ClientIdScheme](../-client-id-scheme/index.md) |
| [EncryptionAlgorithm](../-encryption-algorithm/index.md) |
| [EncryptionMethod](../-encryption-method/index.md) |
| [Format](../-format/index.md) |
| [EncryptionPolicy](-encryption-policy/index.md) |
| [ErrorDispatchPolicy](-error-dispatch-policy/index.md) |

## Types

| Name | Summary |
|---|---|
| [Builder](-builder/index.md) | [release]<br>class [Builder](-builder/index.md)<br>Builder for constructing [OpenId4VpConfig](index.md) instances with validation and sensible defaults. |
| [EncryptionPolicy](-encryption-policy/index.md) | [release]<br>fun interface [EncryptionPolicy](-encryption-policy/index.md)<br>Policy enforcing constraints on the `response_mode` of an incoming request. |
| [ErrorDispatchPolicy](-error-dispatch-policy/index.md) | [release]<br>enum [ErrorDispatchPolicy](-error-dispatch-policy/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[OpenId4VpConfig.ErrorDispatchPolicy](-error-dispatch-policy/index.md)&gt; <br>Policy deciding to which verifiers the wallet sends a protocol-level error response (OpenID4VP section 8.5) when it rejects an authorization request. |

## Properties

| Name | Summary |
|---|---|
| [clientIdSchemes](client-id-schemes.md) | [release]<br>val [clientIdSchemes](client-id-schemes.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClientIdScheme](../-client-id-scheme/index.md)&gt;<br>List of supported client identifier schemes that define how verifiers authenticate themselves |
| [encryptionAlgorithms](encryption-algorithms.md) | [release]<br>val [encryptionAlgorithms](encryption-algorithms.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionAlgorithm](../-encryption-algorithm/index.md)&gt;<br>List of supported encryption algorithms for securing communication channels, in order of preference |
| [encryptionMethods](encryption-methods.md) | [release]<br>val [encryptionMethods](encryption-methods.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionMethod](../-encryption-method/index.md)&gt;<br>List of supported encryption methods for content encryption, in order of preference |
| [encryptionPolicy](encryption-policy.md) | [release]<br>val [encryptionPolicy](encryption-policy.md): [OpenId4VpConfig.EncryptionPolicy](-encryption-policy/index.md)<br>Policy enforcing `response_mode` constraints on incoming requests (default: [EncryptionPolicy.HAIP](-encryption-policy/-companion/-h-a-i-p.md), which accepts only encrypted response modes — `direct_post.jwt` for OpenID4VP and `dc_api.jwt` for DC-API). |
| [errorDispatchPolicy](error-dispatch-policy.md) | [release]<br>val [errorDispatchPolicy](error-dispatch-policy.md): [OpenId4VpConfig.ErrorDispatchPolicy](-error-dispatch-policy/index.md)<br>Policy deciding to which verifiers a protocol-level error response is sent when an authorization request is rejected. |
| [formats](formats.md) | [release]<br>val [formats](formats.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Format](../-format/index.md)&gt;<br>Supported credential formats (mDL/mDoc, SD-JWT VC, etc.) |
| [schemes](schemes.md) | [release]<br>val [schemes](schemes.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>URI schemes supported for OpenID4VP requests (default: &quot;mdoc-openid4vp&quot;) |
| [transactionDataTypes](transaction-data-types.md) | [release]<br>val [transactionDataTypes](transaction-data-types.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../-transaction-data-type/index.md)&gt;<br>The transaction data types that the wallet accepts in an OpenID4VP request. |