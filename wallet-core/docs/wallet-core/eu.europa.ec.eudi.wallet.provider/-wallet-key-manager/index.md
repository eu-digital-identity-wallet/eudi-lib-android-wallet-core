//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[WalletKeyManager](index.md)

# WalletKeyManager

interface [WalletKeyManager](index.md)

Manages the cryptographic keys used for Client Authentication and Attestation binding.

Responsible for creating, storing, and retrieving the cryptographic keys that those attestations certify.

#### Inheritors

| |
|---|
| [DefaultWalletKeyManager](../-default-wallet-key-manager/index.md) |
| [SecureAreaWalletKeyManager](../-secure-area-wallet-key-manager/index.md) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [getOrCreateWalletAttestationKey](get-or-create-wallet-attestation-key.md) | [release]<br>abstract suspend fun [getOrCreateWalletAttestationKey](get-or-create-wallet-attestation-key.md)(issuerUrl: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), supportedAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;Algorithm&gt;): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[WalletAttestationKey](../-wallet-attestation-key/index.md)&gt;<br>Retrieves or creates a signing key to be used for Wallet Attestation (Client Authentication). The implementation must ensure that keys are scoped to the specific Authorization Server to prevent cross-service tracking (Unlinkability). The key alias is derived from the [issuerUrl](get-or-create-wallet-attestation-key.md). |
| [getWalletAttestationKey](get-wallet-attestation-key.md) | [release]<br>abstract suspend fun [getWalletAttestationKey](get-wallet-attestation-key.md)(keyAlias: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [WalletAttestationKey](../-wallet-attestation-key/index.md)?<br>Retrieves the existing Wallet Attestation Key with the given alias, as found in the [WalletAttestationKey.keyInfo](../-wallet-attestation-key/key-info.md) of a key returned by [getOrCreateWalletAttestationKey](get-or-create-wallet-attestation-key.md). |