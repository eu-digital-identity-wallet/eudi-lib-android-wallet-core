//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[Builder](index.md)

# Builder

[release]\
class [Builder](index.md)

Builder for constructing [OpenId4VpConfig](../index.md) instances with validation and sensible defaults.

This builder implements a fluent API pattern and provides comprehensive validation to ensure the resulting configuration is valid and consistent. It enforces business rules such as allowing only one instance of certain client ID schemes and ensuring required fields are populated.

## Default Values:

- 
   **Encryption Algorithms**: [EncryptionAlgorithm.ECDH_ES](../../-encryption-algorithm/-e-c-d-h_-e-s/index.md)
- 
   **Encryption Methods**: [EncryptionMethod.A256GCM](../../-encryption-method/-a256-g-c-m/index.md), [EncryptionMethod.A128GCM](../../-encryption-method/-a128-g-c-m/index.md)
- 
   **Schemes**: &quot;mdoc-openid4vp&quot;

## Validation Rules:

- 
   Client ID schemes list cannot be empty and must be initialized
- 
   Maximum one [ClientIdScheme.Preregistered](../../-client-id-scheme/-preregistered/index.md) instance allowed
- 
   Maximum one [ClientIdScheme.X509SanDns](../../-client-id-scheme/-x509-san-dns/index.md) instance allowed
- 
   Schemes list cannot be empty
- 
   Encryption algorithms and methods lists cannot be empty
- 
   Formats list cannot be empty and cannot contain duplicate format types
- 
   SD-JWT VC formats must have non-empty algorithm lists

## Constructors

| | |
|---|---|
| [Builder](-builder.md) | [release]<br>constructor() |

## Properties

| Name | Summary |
|---|---|
| [clientIdSchemes](client-id-schemes.md) | [release]<br>lateinit var [clientIdSchemes](client-id-schemes.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClientIdScheme](../../-client-id-scheme/index.md)&gt;<br>List of supported client identifier schemes (must be initialized) |
| [encryptionAlgorithms](encryption-algorithms.md) | [release]<br>var [encryptionAlgorithms](encryption-algorithms.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionAlgorithm](../../-encryption-algorithm/index.md)&gt;<br>List of supported encryption algorithms, in order of preference |
| [encryptionMethods](encryption-methods.md) | [release]<br>var [encryptionMethods](encryption-methods.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionMethod](../../-encryption-method/index.md)&gt;<br>List of supported encryption methods, in order of preference |
| [encryptionPolicy](encryption-policy.md) | [release]<br>var [encryptionPolicy](encryption-policy.md): [OpenId4VpConfig.EncryptionPolicy](../-encryption-policy/index.md) |
| [errorDispatchPolicy](error-dispatch-policy.md) | [release]<br>var [errorDispatchPolicy](error-dispatch-policy.md): [OpenId4VpConfig.ErrorDispatchPolicy](../-error-dispatch-policy/index.md) |
| [formats](formats.md) | [release]<br>lateinit var [formats](formats.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Format](../../-format/index.md)&gt;<br>List of supported credential formats (must be initialized) |
| [schemes](schemes.md) | [release]<br>var [schemes](schemes.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>List of URI schemes for OpenID4VP (defaults to &quot;mdoc-openid4vp&quot;) |
| [transactionDataTypes](transaction-data-types.md) | [release]<br>var [transactionDataTypes](transaction-data-types.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../-transaction-data-type/index.md)&gt; |

## Functions

| Name | Summary |
|---|---|
| [build](build.md) | [release]<br>fun [build](build.md)(): [OpenId4VpConfig](../index.md)<br>Builds the [OpenId4VpConfig](../index.md). |
| [withClientIdSchemes](with-client-id-schemes.md) | [release]<br>fun [withClientIdSchemes](with-client-id-schemes.md)(clientIdSchemes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClientIdScheme](../../-client-id-scheme/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)<br>fun [withClientIdSchemes](with-client-id-schemes.md)(vararg clientIdSchemes: [ClientIdScheme](../../-client-id-scheme/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the supported client identifier schemes. |
| [withEncryptionAlgorithms](with-encryption-algorithms.md) | [release]<br>fun [withEncryptionAlgorithms](with-encryption-algorithms.md)(encryptionAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionAlgorithm](../../-encryption-algorithm/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)<br>fun [withEncryptionAlgorithms](with-encryption-algorithms.md)(vararg encryptionAlgorithms: [EncryptionAlgorithm](../../-encryption-algorithm/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the list of supported encryption algorithms, in order of preference. |
| [withEncryptionMethods](with-encryption-methods.md) | [release]<br>fun [withEncryptionMethods](with-encryption-methods.md)(encryptionMethods: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[EncryptionMethod](../../-encryption-method/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)<br>fun [withEncryptionMethods](with-encryption-methods.md)(vararg encryptionMethods: [EncryptionMethod](../../-encryption-method/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the list of supported encryption methods, in order of preference. |
| [withEncryptionPolicy](with-encryption-policy.md) | [release]<br>fun [withEncryptionPolicy](with-encryption-policy.md)(encryptionPolicy: [OpenId4VpConfig.EncryptionPolicy](../-encryption-policy/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the [EncryptionPolicy](../-encryption-policy/index.md) applied to the response mode of an incoming request. Defaults to [EncryptionPolicy.HAIP](../-encryption-policy/-companion/-h-a-i-p.md), which accepts only encrypted response modes. |
| [withErrorDispatchPolicy](with-error-dispatch-policy.md) | [release]<br>fun [withErrorDispatchPolicy](with-error-dispatch-policy.md)(errorDispatchPolicy: [OpenId4VpConfig.ErrorDispatchPolicy](../-error-dispatch-policy/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the [ErrorDispatchPolicy](../-error-dispatch-policy/index.md) that decides to which verifiers a protocol-level error response is sent when an authorization request is rejected. Defaults to [ErrorDispatchPolicy.OnlyAuthenticatedClients](../-error-dispatch-policy/-only-authenticated-clients/index.md). Use [ErrorDispatchPolicy.AllClients](../-error-dispatch-policy/-all-clients/index.md) to also report errors to verifiers that failed authentication, e.g. to help relying parties debug their access certificate setup in non-production environments. |
| [withFormats](with-formats.md) | [release]<br>fun [withFormats](with-formats.md)(formats: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Format](../../-format/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)<br>fun [withFormats](with-formats.md)(vararg formats: [Format](../../-format/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the supported credential formats for the OpenID4VP. |
| [withSchemes](with-schemes.md) | [release]<br>fun [withSchemes](with-schemes.md)(schemes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;): [OpenId4VpConfig.Builder](index.md)<br>Sets a list of schemes for OpenID4VP. By default, the scheme &quot;mdoc-openid4vp&quot; is supported.<br>[release]<br>fun [withSchemes](with-schemes.md)(vararg schemes: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [OpenId4VpConfig.Builder](index.md)<br>Sets a list of schemes for OpenID4VP. |
| [withTransactionDataTypes](with-transaction-data-types.md) | [release]<br>fun [withTransactionDataTypes](with-transaction-data-types.md)(transactionDataTypes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../-transaction-data-type/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)<br>fun [withTransactionDataTypes](with-transaction-data-types.md)(vararg transactionDataTypes: [TransactionDataType](../../-transaction-data-type/index.md)): [OpenId4VpConfig.Builder](index.md)<br>Sets the transaction data types that the wallet accepts. Defaults to an empty list, which rejects any request that contains transaction data. |