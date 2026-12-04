//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[ProcessedDcqlRequest](-processed-dcql-request.md)

# ProcessedDcqlRequest

[release]\
constructor(resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, multipleByQueryId: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)&gt; = emptyMap(), wrpRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| wrpRegistration | the relying party's registration information resolved for this request, or null when none was available. Exposed uniformly through [RequestProcessor.ProcessedRequest.Success.wrpRegistration](index.md#1637206901%2FProperties%2F-946843593). |