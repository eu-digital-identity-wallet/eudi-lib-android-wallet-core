//[document-manager](../../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../../index.md)/[CreateDocumentSettings](../../index.md)/[CredentialPolicy](../index.md)/[RotatingBatch](index.md)

# RotatingBatch

data class [RotatingBatch](index.md)(val numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, val reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](../index.md)

Method C (Rotating-batch / ETSI TS 119 472-3): Credentials are issued in a batch and presented in random order per relying party. After all credentials in the batch have been presented once, they are reshuffled.

Consumption behavior: credential usage count is incremented. Full random selection and reshuffle semantics are planned for a future release.

When reissueTriggerLifetimeLeft is non-null, the issuer has advertised a reuse policy and reissuance should be triggered when the remaining credential lifetime is at or below this duration. When null, no issuer reuse policy is in effect and the wallet controls reissuance independently.

#### See also

| | |
|---|---|
| [OnceOnly](../-once-only/index.md) | for a stricter policy that deletes credentials after use |

## Constructors

| | |
|---|---|
| [RotatingBatch](-rotating-batch.md) | [release]<br>constructor(numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [numberOfCredentials](number-of-credentials.md) | [release]<br>open override val [numberOfCredentials](number-of-credentials.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>The number of credentials to issue. Defaults to 1. |
| [reissueTriggerLifetimeLeft](reissue-trigger-lifetime-left.md) | [release]<br>val [reissueTriggerLifetimeLeft](reissue-trigger-lifetime-left.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)?<br>reissuance threshold, or null if no issuer policy. |