//[document-manager](../../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../../index.md)/[CreateDocumentSettings](../../index.md)/[CredentialPolicy](../index.md)/[OnceOnly](index.md)

# OnceOnly

data class [OnceOnly](index.md)(val numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, val reissueTriggerUnused: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](../index.md)

Method A (Once-only / ETSI TS 119 472-3): Each credential instance is used exactly once, then deleted. Credentials are typically issued in batches.

Consumption behavior: credential is deleted after a single use.

When reissueTriggerUnused is non-null, the issuer has advertised a reuse policy and reissuance should be triggered when the number of remaining unused credential instances is at or below this threshold. When null, no issuer reuse policy is in effect and the wallet controls reissuance independently.

#### See also

| | |
|---|---|
| [RotatingBatch](../-rotating-batch/index.md) | for a policy that allows credential reuse |

## Constructors

| | |
|---|---|
| [OnceOnly](-once-only.md) | [release]<br>constructor(numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, reissueTriggerUnused: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [numberOfCredentials](number-of-credentials.md) | [release]<br>open override val [numberOfCredentials](number-of-credentials.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>The number of credentials to issue. Defaults to 1. |
| [reissueTriggerUnused](reissue-trigger-unused.md) | [release]<br>val [reissueTriggerUnused](reissue-trigger-unused.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)?<br>reissuance threshold, or null if no issuer policy. |