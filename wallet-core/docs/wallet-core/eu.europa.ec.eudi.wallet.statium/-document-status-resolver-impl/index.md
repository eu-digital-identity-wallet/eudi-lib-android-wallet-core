//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[DocumentStatusResolverImpl](index.md)

# DocumentStatusResolverImpl

class [DocumentStatusResolverImpl](index.md)(verifyJwtSignature: VerifyStatusListTokenJwtSignature, verifyCwtSignature: VerifyStatusListTokenCwtSignature, allowedClockSkew: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html), ktorHttpClientFactory: () -&gt; HttpClient, extractor: [StatusReferenceExtractor](../-status-reference-extractor/index.md) = DefaultStatusReferenceExtractor, statusListTrustConfig: [StatusListTrustConfig](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md)? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO) : [DocumentStatusResolver](../-document-status-resolver/index.md)

Default implementation of [DocumentStatusResolver](../-document-status-resolver/index.md)

Selects JWT or CWT token format based on the document format:

- 
   SdJwtVcFormat documents use JWT status list tokens
- 
   MsoMdocFormat documents use CWT status list tokens

When a [StatusListTrustConfig](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md) is provided, the signature verifiers are wrapped with trust-evaluating decorators that validate the signer's certificate chain against ETSI trusted lists.

#### Parameters

release

| | |
|---|---|
| verifyJwtSignature | a function to verify the JWT status list token signature |
| verifyCwtSignature | a function to verify the CWT status list token signature |
| allowedClockSkew | the allowed clock skew for the verification |
| ktorHttpClientFactory | a factory function to create an HttpClient |
| extractor | an instance of [StatusReferenceExtractor](../-status-reference-extractor/index.md) to extract the status reference from the document |
| statusListTrustConfig | optional ETSI trust configuration for status list token signers |

## Constructors

| | |
|---|---|
| [DocumentStatusResolverImpl](-document-status-resolver-impl.md) | [release]<br>constructor(verifyJwtSignature: VerifyStatusListTokenJwtSignature, verifyCwtSignature: VerifyStatusListTokenCwtSignature, allowedClockSkew: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html), ktorHttpClientFactory: () -&gt; HttpClient, extractor: [StatusReferenceExtractor](../-status-reference-extractor/index.md) = DefaultStatusReferenceExtractor, statusListTrustConfig: [StatusListTrustConfig](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md)? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [resolveStatus](resolve-status.md) | [release]<br>open suspend override fun [resolveStatus](resolve-status.md)(document: IssuedDocument): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;Status&gt;<br>Resolves the status of the given document |