//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[DocumentStatusResolverImpl](index.md)/[DocumentStatusResolverImpl](-document-status-resolver-impl.md)

# DocumentStatusResolverImpl

[release]\
constructor(verifyJwtSignature: VerifyStatusListTokenJwtSignature, verifyCwtSignature: VerifyStatusListTokenCwtSignature, allowedClockSkew: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html), ktorHttpClientFactory: () -&gt; HttpClient, extractor: [StatusReferenceExtractor](../-status-reference-extractor/index.md) = DefaultStatusReferenceExtractor, statusListTrustConfig: [StatusListTrustConfig](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md)? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO)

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