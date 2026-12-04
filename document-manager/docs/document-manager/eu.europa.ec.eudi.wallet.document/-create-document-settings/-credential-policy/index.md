//[document-manager](../../../../index.md)/[eu.europa.ec.eudi.wallet.document](../../index.md)/[CreateDocumentSettings](../index.md)/[CredentialPolicy](index.md)

# CredentialPolicy

sealed interface [CredentialPolicy](index.md)

#### Inheritors

| |
|---|
| [OnceOnly](-once-only/index.md) |
| [LimitedTime](-limited-time/index.md) |
| [RotatingBatch](-rotating-batch/index.md) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |
| [LimitedTime](-limited-time/index.md) | [release]<br>data class [LimitedTime](-limited-time/index.md)(val reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](index.md)<br>Method B (Limited-time / ETSI TS 119 472-3): A single credential instance is presented multiple times until its validity period expires. No batch issuance — always exactly 1 credential. |
| [OnceOnly](-once-only/index.md) | [release]<br>data class [OnceOnly](-once-only/index.md)(val numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, val reissueTriggerUnused: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](index.md)<br>Method A (Once-only / ETSI TS 119 472-3): Each credential instance is used exactly once, then deleted. Credentials are typically issued in batches. |
| [RotatingBatch](-rotating-batch/index.md) | [release]<br>data class [RotatingBatch](-rotating-batch/index.md)(val numberOfCredentials: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = 1, val reissueTriggerLifetimeLeft: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)? = null) : [CreateDocumentSettings.CredentialPolicy](index.md)<br>Method C (Rotating-batch / ETSI TS 119 472-3): Credentials are issued in a batch and presented in random order per relying party. After all credentials in the batch have been presented once, they are reshuffled. |

## Properties

| Name | Summary |
|---|---|
| [numberOfCredentials](number-of-credentials.md) | [release]<br>abstract val [numberOfCredentials](number-of-credentials.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>The number of credentials to create for this policy. Must be greater than 0. |