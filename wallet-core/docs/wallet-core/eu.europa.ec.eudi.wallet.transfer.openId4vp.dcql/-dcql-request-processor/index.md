//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[DcqlRequestProcessor](index.md)

# DcqlRequestProcessor

[release]\
class [DcqlRequestProcessor](index.md)(documentManager: DocumentManager, readerTrustStore: ReaderTrustStore?, readerAuthPolicy: ReaderAuthPolicy, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, transactionDataTypes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-transaction-data-type/index.md)&gt; = emptyList()) : RequestProcessor

Processes OpenID4VP requests that use DCQL (Digital Credentials Query Language).

For each CredentialQuery the processor:

- 
   finds candidate IssuedDocuments matching the requested format and type;
- 
   resolves the claims to disclose per the query's `claims` and `claim_sets` rules     (DCQL §6.4.1 first-match semantics over `claim_sets`);
- 
   hands the resulting matches to CredentialSetsMatcher which applies     `credential_sets` rules and produces the CredentialQueryResult tree consumed     by [ProcessedDcqlRequest](../-processed-dcql-request/index.md) for the presentation step.

## Constructors

| | |
|---|---|
| [DcqlRequestProcessor](-dcql-request-processor.md) | [release]<br>constructor(documentManager: DocumentManager, readerTrustStore: ReaderTrustStore?, readerAuthPolicy: ReaderAuthPolicy, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, transactionDataTypes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-transaction-data-type/index.md)&gt; = emptyList()) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [process](process.md) | [release]<br>open suspend override fun [process](process.md)(request: Request): RequestProcessor.ProcessedRequest |