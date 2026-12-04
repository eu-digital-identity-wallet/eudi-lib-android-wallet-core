//[document-manager](../../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../../index.md)/[CreateDocumentSettings](../../index.md)/[CredentialPolicy](../index.md)/[LimitedTime](index.md)

# LimitedTime

[release]\
data class [LimitedTime](index.md)(val reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](../index.md)

Method B (Limited-time / ETSI TS 119 472-3): A single credential instance is presented multiple times until its validity period expires. No batch issuance — always exactly 1 credential.

Consumption behavior: credential persists and its usage count is incremented.

When reissueTriggerLifetimeLeft is non-null, the issuer has advertised a reuse policy and reissuance should be triggered when the remaining credential lifetime is at or below this duration. When null, no issuer reuse policy is in effect and the wallet controls reissuance independently.

## Constructors

| | |
|---|---|
| [LimitedTime](-limited-time.md) | [release]<br>constructor(reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [numberOfCredentials](number-of-credentials.md) | [release]<br>open override val [numberOfCredentials](number-of-credentials.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>The number of credentials to create for this policy. Must be greater than 0. |
| [reissueTriggerLifetimeLeft](reissue-trigger-lifetime-left.md) | [release]<br>val [reissueTriggerLifetimeLeft](reissue-trigger-lifetime-left.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)?<br>reissuance threshold, or null if no issuer policy. |