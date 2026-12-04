//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureDocumentKeyCreation](configure-document-key-creation.md)

# configureDocumentKeyCreation

[release]\
fun [configureDocumentKeyCreation](configure-document-key-creation.md)(userAuthentication: [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md), strongBox: [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md), userAuthenticationTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = 0.milliseconds): [EudiWalletConfig](index.md)

Configure the protection of the keys created with [eu.europa.ec.eudi.wallet.document.DocumentExtensions.getDefaultCreateKeySettings](../../eu.europa.ec.eudi.wallet.document/-document-extensions/get-default-create-key-settings.md) and [eu.europa.ec.eudi.wallet.document.DocumentExtensions.getDefaultCreateDocumentSettings](../../eu.europa.ec.eudi.wallet.document/-document-extensions/get-default-create-document-settings.md). These methods create the keys in org.multipaz.securearea.AndroidKeystoreSecureArea. Keys in other secure areas, or created with a `configure` block, use the settings given by the app.

The device support is checked once, when the wallet is built, for the whole wallet. With [KeyProtectionPolicy.Required](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-required/index.md), building the wallet fails with [eu.europa.ec.eudi.wallet.document.KeyProtectionUnsupportedException](../../eu.europa.ec.eudi.wallet.document/-key-protection-unsupported-exception/index.md) if the device does not support the protection. With [KeyProtectionPolicy.IfSupported](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-if-supported/index.md), the keys are created without it. The protections that apply are in [EudiWallet.keyProtectionState](../-eudi-wallet/key-protection-state.md).

Without this call, user authentication is [KeyProtectionPolicy.Required](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-required/index.md) with a timeout of 0, and StrongBox is [KeyProtectionPolicy.IfSupported](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-if-supported/index.md).

#### Parameters

release

| | |
|---|---|
| userAuthentication | whether the keys require user authentication; the device must be secured with a PIN, pattern or password |
| strongBox | whether the keys are created in StrongBox |
| userAuthenticationTimeout | if 0, user authentication is required for every use of the key, otherwise it is required within the given duration |

[release]\
fun [~~configureDocumentKeyCreation~~](configure-document-key-creation.md)(userAuthenticationRequired: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, userAuthenticationTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = 0.milliseconds, useStrongBoxForKeys: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true): [EudiWalletConfig](index.md)

---

### Deprecated

Use configureDocumentKeyCreation with KeyProtectionPolicy values. userAuthenticationRequired = true maps to KeyProtectionPolicy.Required, useStrongBoxForKeys = true to KeyProtectionPolicy.IfSupported, and false to KeyProtectionPolicy.Disabled.

---

Configure the document key creation. `userAuthenticationRequired = true` maps to [KeyProtectionPolicy.Required](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-required/index.md), `useStrongBoxForKeys = true` to [KeyProtectionPolicy.IfSupported](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-if-supported/index.md), and `false` to [KeyProtectionPolicy.Disabled](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-disabled/index.md).

Use the overload that takes [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md) values instead.

#### Parameters

release

| | |
|---|---|
| userAuthenticationRequired | whether user authentication is required |
| userAuthenticationTimeout | If 0, user authentication is required for every use of the key, otherwise it's required within the given amount of milliseconds |
| useStrongBoxForKeys | whether to use the strong box for keys |