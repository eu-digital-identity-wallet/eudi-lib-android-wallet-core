//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[IssueEvent](../index.md)/[DocumentRequiresCreateSettings](index.md)

# DocumentRequiresCreateSettings

sealed interface [DocumentRequiresCreateSettings](index.md) : [IssueEvent](../index.md)

Issuing requires configuration to create the document that will be issued for the [offeredDocument](offered-document.md).

This is a sealed interface with two variants:

- 
   [MandatoryReusePolicy](-mandatory-reuse-policy/index.md): The issuer advertises a credential reuse policy (ETSI TS 119 472-3). The credential policy and number of credentials are determined by the resolved policy. The wallet only needs to provide key-related settings (secure area identifier and key settings).
- 
   [OptionalReusePolicy](-optional-reuse-policy/index.md): No issuer reuse policy. The wallet has full control over CreateDocumentSettings, including credential policy and number of credentials.

#### Inheritors

| |
|---|
| [MandatoryReusePolicy](-mandatory-reuse-policy/index.md) |
| [OptionalReusePolicy](-optional-reuse-policy/index.md) |

## Types

| Name | Summary |
|---|---|
| [MandatoryReusePolicy](-mandatory-reuse-policy/index.md) | [release]<br>data class [MandatoryReusePolicy](-mandatory-reuse-policy/index.md)(val offeredDocument: [Offer.OfferedDocument](../../-offer/-offered-document/index.md), val resolvedReusePolicy: [ResolvedReusePolicy](../../-resolved-reuse-policy/index.md), val resume: (secureAreaIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), createKeySettings: CreateKeySettings) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html), val cancel: (reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)) : [IssueEvent.DocumentRequiresCreateSettings](index.md)<br>The issuer advertises a mandatory credential reuse policy (ETSI TS 119 472-3). Only key settings are needed — the credential policy is determined by the resolvedReusePolicy. |
| [OptionalReusePolicy](-optional-reuse-policy/index.md) | [release]<br>data class [OptionalReusePolicy](-optional-reuse-policy/index.md)(val offeredDocument: [Offer.OfferedDocument](../../-offer/-offered-document/index.md), val resume: (createDocumentSettings: CreateDocumentSettings) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html), val cancel: (reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)) : [IssueEvent.DocumentRequiresCreateSettings](index.md)<br>No issuer reuse policy. The caller has full control over CreateDocumentSettings. |

## Properties

| Name | Summary |
|---|---|
| [offeredDocument](offered-document.md) | [release]<br>abstract val [offeredDocument](offered-document.md): [Offer.OfferedDocument](../../-offer/-offered-document/index.md)<br>the offered document |