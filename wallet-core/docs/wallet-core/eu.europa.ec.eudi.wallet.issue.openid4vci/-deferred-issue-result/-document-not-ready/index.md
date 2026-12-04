//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[DeferredIssueResult](../index.md)/[DocumentNotReady](index.md)

# DocumentNotReady

[release]\
data class [DocumentNotReady](index.md)(val document: DeferredDocument, val interval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [DeferredIssueResult](../index.md), DocumentDetails

Document issuance deferred.

## Constructors

| | |
|---|---|
| [DocumentNotReady](-document-not-ready.md) | [release]<br>constructor(document: DeferredDocument, interval: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [docType](../doc-type.md) | [release]<br>open override val [docType](../doc-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the document type |
| [document](document.md) | [release]<br>open override val [document](document.md): DeferredDocument |
| [documentId](../document-id.md) | [release]<br>open override val [documentId](../document-id.md): DocumentId<br>the id of the document |
| [interval](interval.md) | [release]<br>val [interval](interval.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)?<br>how long the issuer asked the wallet to wait before querying again, if known |
| [name](../name.md) | [release]<br>open override val [name](../name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the name of the document |