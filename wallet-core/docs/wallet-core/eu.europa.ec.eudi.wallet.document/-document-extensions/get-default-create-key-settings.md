//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.document](../index.md)/[DocumentExtensions](index.md)/[getDefaultCreateKeySettings](get-default-create-key-settings.md)

# getDefaultCreateKeySettings

[release]\

@[JvmName](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-name/index.html)(name = &quot;getDefaultCreateKeySettings&quot;)

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

@[JvmStatic](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-static/index.html)

fun [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md).[getDefaultCreateKeySettings](get-default-create-key-settings.md)(attestationChallenge: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)? = null, configure: AndroidKeystoreCreateKeySettings.Builder.() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null): [Pair](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-pair/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), CreateKeySettings&gt;

Returns the default secure area identifier and CreateKeySettings for the [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md) instance. The key settings are based on [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md) and the user authentication timeout in [EudiWalletConfig](../../eu.europa.ec.eudi.wallet/-eudi-wallet-config/index.md), and use the AndroidKeystoreSecureArea.

This is useful when handling IssueEvent.DocumentRequiresCreateSettings.MandatoryReusePolicy, where only key-related settings are needed and the credential policy is determined by the issuer's reuse policy.

The [attestationChallenge](get-default-create-key-settings.md) is generated using a [SecureRandom](https://developer.android.com/reference/kotlin/java/security/SecureRandom.html) instance if not provided. With a [configure](get-default-create-key-settings.md) lambda, the lambda sets the key settings instead: [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md) and the user authentication timeout are not applied.

#### Receiver

The [EudiWallet](../../eu.europa.ec.eudi.wallet/-eudi-wallet/index.md) instance.

#### Return

A [Pair](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-pair/index.html) of the secure area identifier and CreateKeySettings.

#### Parameters

release

| | |
|---|---|
| attestationChallenge | The attestation challenge to use when creating the keys. If `null`, a random challenge will be generated. |
| configure | A lambda that sets the AndroidKeystoreCreateKeySettings instead of                  [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md); settings that it does not set keep the defaults of                  AndroidKeystoreCreateKeySettings.Builder. If not provided, settings will use                  [EudiWallet.keyProtectionState](../../eu.europa.ec.eudi.wallet/-eudi-wallet/key-protection-state.md). |

#### See also

| |
|---|
| AndroidKeystoreCreateKeySettings.Builder |
| AndroidKeystoreSecureArea |