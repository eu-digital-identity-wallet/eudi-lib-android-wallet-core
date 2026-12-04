//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.provider](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [DefaultWalletKeyManager](-default-wallet-key-manager/index.md) | [release]<br>class [DefaultWalletKeyManager](-default-wallet-key-manager/index.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html)) : [WalletKeyManager](-wallet-key-manager/index.md)<br>The default Android implementation of [WalletKeyManager](-wallet-key-manager/index.md). |
| [SecureAreaWalletKeyManager](-secure-area-wallet-key-manager/index.md) | [release]<br>open class [SecureAreaWalletKeyManager](-secure-area-wallet-key-manager/index.md)(secureArea: SecureArea, createKeySettingsProvider: suspend (Algorithm) -&gt; CreateKeySettings, keyUnlockDataProvider: suspend ([String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), SecureArea) -&gt; KeyUnlockData? = { _, _ -&gt; null }) : [WalletKeyManager](-wallet-key-manager/index.md)<br>A generic implementation of [WalletKeyManager](-wallet-key-manager/index.md) that delegates cryptographic operations to a provided SecureArea. |
| [WalletAttestationKey](-wallet-attestation-key/index.md) | [release]<br>open class [WalletAttestationKey](-wallet-attestation-key/index.md)(val keyInfo: KeyInfo, val signFunction: suspend ([ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)) -&gt; [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)) |
| [WalletAttestationsProvider](-wallet-attestations-provider/index.md) | [release]<br>interface [WalletAttestationsProvider](-wallet-attestations-provider/index.md) : [WalletInstanceAttestationProvider](-wallet-instance-attestation-provider/index.md), [WalletKeyAttestationProvider](-wallet-key-attestation-provider/index.md)<br>Combined interface for backward compatibility. |
| [WalletInstanceAttestationProvider](-wallet-instance-attestation-provider/index.md) | [release]<br>interface [WalletInstanceAttestationProvider](-wallet-instance-attestation-provider/index.md)<br>Provides Wallet Instance Attestation (WIA) for client authentication. |
| [WalletKeyAttestationProvider](-wallet-key-attestation-provider/index.md) | [release]<br>interface [WalletKeyAttestationProvider](-wallet-key-attestation-provider/index.md)<br>Provides Wallet Unit Attestation (WUA) / Key Attestation for proof of possession. |
| [WalletKeyManager](-wallet-key-manager/index.md) | [release]<br>interface [WalletKeyManager](-wallet-key-manager/index.md)<br>Manages the cryptographic keys used for Client Authentication and Attestation binding. |