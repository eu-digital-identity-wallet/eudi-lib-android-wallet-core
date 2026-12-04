//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[IssueEvent](../../index.md)/[DocumentRequiresCreateSettings](../index.md)/[MandatoryReusePolicy](index.md)

# MandatoryReusePolicy

[release]\
data class [MandatoryReusePolicy](index.md)(val offeredDocument: [Offer.OfferedDocument](../../../-offer/-offered-document/index.md), val resolvedReusePolicy: [ResolvedReusePolicy](../../../-resolved-reuse-policy/index.md), val resume: (secureAreaIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), createKeySettings: CreateKeySettings) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html), val cancel: (reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)) : [IssueEvent.DocumentRequiresCreateSettings](../index.md)

The issuer advertises a mandatory credential reuse policy (ETSI TS 119 472-3). Only key settings are needed — the credential policy is determined by the resolvedReusePolicy.

## Constructors

| | |
|---|---|
| [MandatoryReusePolicy](-mandatory-reuse-policy.md) | [release]<br>constructor(offeredDocument: [Offer.OfferedDocument](../../../-offer/-offered-document/index.md), resolvedReusePolicy: [ResolvedReusePolicy](../../../-resolved-reuse-policy/index.md), resume: (secureAreaIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), createKeySettings: CreateKeySettings) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html), cancel: (reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [cancel](cancel.md) | [release]<br>val [cancel](cancel.md): (reason: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)<br>the callback to cancel the issuance with an optional reason |
| [offeredDocument](offered-document.md) | [release]<br>open override val [offeredDocument](offered-document.md): [Offer.OfferedDocument](../../../-offer/-offered-document/index.md)<br>the offered document |
| [resolvedReusePolicy](resolved-reuse-policy.md) | [release]<br>val [resolvedReusePolicy](resolved-reuse-policy.md): [ResolvedReusePolicy](../../../-resolved-reuse-policy/index.md)<br>the resolved reuse policy from issuer metadata |
| [resume](resume.md) | [release]<br>val [resume](resume.md): (secureAreaIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), createKeySettings: CreateKeySettings) -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)<br>the callback to resume the issuance with the secure area identifier and key creation settings |