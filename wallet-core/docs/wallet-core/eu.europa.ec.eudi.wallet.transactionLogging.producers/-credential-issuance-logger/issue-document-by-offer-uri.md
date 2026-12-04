//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers](../index.md)/[CredentialIssuanceLogger](index.md)/[issueDocumentByOfferUri](issue-document-by-offer-uri.md)

# issueDocumentByOfferUri

[release]\
open override fun [issueDocumentByOfferUri](issue-document-by-offer-uri.md)(offerUri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), txCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, executor: [Executor](https://developer.android.com/reference/kotlin/java/util/concurrent/Executor.html)? = null, onIssueEvent: [OpenId4VciManager.OnIssueEvent](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-on-issue-event/index.md))

Issue a document using an offer URI

#### Parameters

release

| | |
|---|---|
| offerUri | the offer URI |
| txCode | the transaction code to use for pre-authorized issuing |
| executor | the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread |
| onIssueEvent | the callback to be called when the document is issued. This callback may be called multiple times, each for every document in the offer |

#### See also

| | |
|---|---|
| [IssueEvent](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-issue-event/index.md) | on how to handle the result |