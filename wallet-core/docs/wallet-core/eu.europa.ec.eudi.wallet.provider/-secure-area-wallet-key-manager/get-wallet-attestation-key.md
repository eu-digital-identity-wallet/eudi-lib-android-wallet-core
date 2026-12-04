//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[SecureAreaWalletKeyManager](index.md)/[getWalletAttestationKey](get-wallet-attestation-key.md)

# getWalletAttestationKey

[release]\
open suspend override fun [getWalletAttestationKey](get-wallet-attestation-key.md)(keyAlias: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [WalletAttestationKey](../-wallet-attestation-key/index.md)?

Retrieves the existing Wallet Attestation Key with the given alias, as found in the [WalletAttestationKey.keyInfo](../-wallet-attestation-key/key-info.md) of a key returned by [getOrCreateWalletAttestationKey](../-wallet-key-manager/get-or-create-wallet-attestation-key.md).

#### Return

The existing [WalletAttestationKey](../-wallet-attestation-key/index.md) or null if not found.

#### Parameters

release

| | |
|---|---|
| keyAlias | The alias of the key. |