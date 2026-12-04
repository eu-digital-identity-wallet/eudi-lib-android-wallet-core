//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [DcqlRequestProcessor](-dcql-request-processor/index.md) | [release]<br>class [DcqlRequestProcessor](-dcql-request-processor/index.md)(documentManager: DocumentManager, readerTrustStore: ReaderTrustStore?, readerAuthPolicy: ReaderAuthPolicy, logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, transactionDataTypes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../eu.europa.ec.eudi.wallet.transfer.openId4vp/-transaction-data-type/index.md)&gt; = emptyList()) : RequestProcessor<br>Processes OpenID4VP requests that use DCQL (Digital Credentials Query Language). |
| [ProcessedDcqlRequest](-processed-dcql-request/index.md) | [release]<br>class [ProcessedDcqlRequest](-processed-dcql-request/index.md)(val resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, val msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, multipleByQueryId: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)&gt; = emptyMap(), wrpRegistration: [RegistrationCertificateResult](../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null) : RequestProcessor.ProcessedRequest.Success<br>Implementation of RequestProcessor.ProcessedRequest.Success for DCQL OpenID4VP flows. |