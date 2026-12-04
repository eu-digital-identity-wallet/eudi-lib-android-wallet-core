//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers](../index.md)/[CredentialIssuanceLogger](index.md)/[reissueDocument](reissue-document.md)

# reissueDocument

[release]\
open override fun [reissueDocument](reissue-document.md)(documentId: DocumentId, allowAuthorizationFallback: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, executor: [Executor](https://developer.android.com/reference/kotlin/java/util/concurrent/Executor.html)? = null, onIssueEvent: [OpenId4VciManager.OnIssueEvent](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-on-issue-event/index.md))

Re-issue a previously issued document using stored authorization context.

This method allows re-issuing a credential without requiring the user to go through the full authorization flow again. It uses the stored refresh token to obtain a new access token if needed, and issues a new credential bound to new keys.

**Prerequisites:**

- 
   The document must have been issued successfully with a refresh token
- 
   Re-issuance metadata must have been stored during the original issuance
- 
   The refresh token must still be valid (not expired)

**Use Cases:**

- 
   Credential renewal/refresh before expiration
- 
   Updating credential data
- 
   Re-issuing after credential revocation

The document and its keys are deleted once the new document is stored. It is kept when the credential configuration no longer has the format of the document, for example another docType or vct: a [eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceFormatMismatchException](../../eu.europa.ec.eudi.wallet.issue.openid4vci.reissue/-reissuance-format-mismatch-exception/index.md) is then delivered via [IssueEvent.Failure](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-issue-event/-failure/index.md), and no token and no credential is requested. It is also kept when the new credential is rejected, for example under [eu.europa.ec.eudi.wallet.trust.TrustPolicy.Action.ENFORCE](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-e-n-f-o-r-c-e/index.md) when its issuer is not trusted. Under [eu.europa.ec.eudi.wallet.trust.TrustPolicy.Action.INFORM](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-i-n-f-o-r-m/index.md), the new document replaces the document whatever the trust result.

#### Parameters

release

| | |
|---|---|
| documentId | the ID of the document to re-issue |
| allowAuthorizationFallback | if `true` (default), falls back to a full OAuth authorization flow when stored tokens are expired. Set to `false` for background re-issuance (e.g. WorkManager) where opening a browser is not possible; in this case, a [eu.europa.ec.eudi.wallet.issue.openid4vci.reissue.ReissuanceAuthorizationException](../../eu.europa.ec.eudi.wallet.issue.openid4vci.reissue/-reissuance-authorization-exception/index.md) is delivered via [IssueEvent.Failure](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-issue-event/-failure/index.md) instead. |
| executor | the executor defines the thread on which the callback will be called. If null, the callback will be called on the main thread |
| onIssueEvent | the callback to be called during the re-issuance process |

#### See also

| | |
|---|---|
| [OnIssueEvent](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-on-issue-event/index.md) | for the possible events during re-issuance |
| [ReissuanceAuthorizationException](../../eu.europa.ec.eudi.wallet.issue.openid4vci.reissue/-reissuance-authorization-exception/index.md) |