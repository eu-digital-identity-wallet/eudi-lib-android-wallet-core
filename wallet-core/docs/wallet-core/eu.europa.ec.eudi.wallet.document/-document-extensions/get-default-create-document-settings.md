//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.document](../index.md)/[DocumentExtensions](index.md)/[getDefaultCreateDocumentSettings](get-default-create-document-settings.md)

# getDefaultCreateDocumentSettings

[release]\

@[JvmName](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-name/index.html)(name = &quot;getDefaultCreateDocumentSettings&quot;)

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

@[JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/index.html)

fun [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md).[getDefaultCreateDocumentSettings](get-default-create-document-settings.md)(offeredDocument: [Offer.OfferedDocument](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-offer/-offered-document/index.md), attestationChallenge: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)? = null, credentialPolicy: CreateDocumentSettings.CredentialPolicy = RotatingBatch(), configure: AndroidKeystoreCreateKeySettings.Builder.() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null): CreateDocumentSettings

Returns the default CreateDocumentSettings for the [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md) instance. The default settings are based on [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md) and the presence of an available AndroidKeystoreSecureArea implementation.

This is useful when handling IssueEvent.DocumentRequiresCreateSettings.OptionalReusePolicy, where the wallet has full control over CreateDocumentSettings.

#### Receiver

The [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md) instance.

#### Return

The default CreateDocumentSettings configured for the offered document.

#### Parameters

release

| | |
|---|---|
| offeredDocument | The [Offer.OfferedDocument](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-offer/-offered-document/index.md) for which to create the default settings. |
| attestationChallenge | The attestation challenge to use when creating the keys. If `null`, a random challenge will be generated. |
| credentialPolicy | The policy for credential usage. Defaults to RotatingBatch. |
| configure | A lambda that sets the AndroidKeystoreCreateKeySettings instead of                  [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md); settings that it does not set keep the defaults of                  AndroidKeystoreCreateKeySettings.Builder. If not provided, settings will use                  [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md). |

#### See also

| |
|---|
| AndroidKeystoreCreateKeySettings.Builder |
| AndroidKeystoreCreateKeySettings |
| AndroidKeystoreSecureArea |
| CreateDocumentSettings |

#### Throws

| | |
|---|---|
| [NoSuchElementException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-no-such-element-exception/index.html) | if no AndroidKeystoreSecureArea implementation is available. |