//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers](../index.md)/[CredentialDeletionLogger](index.md)

# CredentialDeletionLogger

[release]\
class [CredentialDeletionLogger](index.md)(delegate: DocumentManager, transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registeredIssuerResolver: (DocumentId) -&gt; [RegisteredIssuer](../-registered-issuer/index.md)? = { null }) : DocumentManager

Wraps a DocumentManager and logs a [TransactionEntry.CredentialDeletion](../../eu.europa.ec.eudi.wallet.transactionLogging.model/-transaction-entry/-credential-deletion/index.md) entry each time a document is deleted (TS10 §3.6).

Only deletions of credentials the user actually holds (IssuedDocument) are logged; in-progress documents are skipped. Both successful and failed deletions are logged. The credential identifier and issuer name are read before the deletion, since the issuer metadata is removed with the document.

## Constructors

| | |
|---|---|
| [CredentialDeletionLogger](-credential-deletion-logger.md) | [release]<br>constructor(delegate: DocumentManager, transactionLogManager: [TransactionLogManager](../../eu.europa.ec.eudi.wallet.transactionLogging/-transaction-log-manager/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registeredIssuerResolver: (DocumentId) -&gt; [RegisteredIssuer](../-registered-issuer/index.md)? = { null }) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [identifier](index.md#208632125%2FProperties%2F-946843593) | [release]<br>open override val [identifier](index.md#208632125%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [secureAreaRepository](index.md#2086712120%2FProperties%2F-946843593) | [release]<br>open override val [secureAreaRepository](index.md#2086712120%2FProperties%2F-946843593): SecureAreaRepository |
| [storage](index.md#2025247801%2FProperties%2F-946843593) | [release]<br>open override val [storage](index.md#2025247801%2FProperties%2F-946843593): Storage |

## Functions

| Name | Summary |
|---|---|
| [createDocument](index.md#1782107205%2FFunctions%2F-946843593) | [release]<br>open override fun [createDocument](index.md#1782107205%2FFunctions%2F-946843593)(format: DocumentFormat, createSettings: CreateDocumentSettings, issuerMetadata: IssuerMetadata?): Outcome&lt;UnsignedDocument&gt; |
| [deleteDocumentById](delete-document-by-id.md) | [release]<br>open override fun [deleteDocumentById](delete-document-by-id.md)(documentId: DocumentId): Outcome&lt;ProofOfDeletion?&gt; |
| [getDocumentById](index.md#-233386509%2FFunctions%2F-946843593) | [release]<br>open override fun [getDocumentById](index.md#-233386509%2FFunctions%2F-946843593)(documentId: DocumentId): Document? |
| [getDocuments](index.md#-1741352450%2FFunctions%2F-946843593) | [release]<br>open override fun [getDocuments](index.md#-1741352450%2FFunctions%2F-946843593)(predicate: (Document) -&gt; [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)?): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;Document&gt; |
| [storeDeferredDocument](index.md#144040139%2FFunctions%2F-946843593) | [release]<br>open override fun [storeDeferredDocument](index.md#144040139%2FFunctions%2F-946843593)(unsignedDocument: UnsignedDocument, relatedData: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)): Outcome&lt;DeferredDocument&gt; |
| [storeIssuedDocument](index.md#1586495512%2FFunctions%2F-946843593) | [release]<br>open override fun [storeIssuedDocument](index.md#1586495512%2FFunctions%2F-946843593)(unsignedDocument: UnsignedDocument, issuerProvidedData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;IssuerProvidedCredential&gt;): Outcome&lt;IssuedDocument&gt; |