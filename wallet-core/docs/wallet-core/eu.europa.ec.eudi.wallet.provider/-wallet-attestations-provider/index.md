//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[WalletAttestationsProvider](index.md)

# WalletAttestationsProvider

[release]\
interface [WalletAttestationsProvider](index.md) : [WalletInstanceAttestationProvider](../-wallet-instance-attestation-provider/index.md), [WalletKeyAttestationProvider](../-wallet-key-attestation-provider/index.md)

Combined interface for backward compatibility.

Provides both Wallet Instance Attestation (WIA) for client authentication and Wallet Unit Attestation (WUA) / Key Attestation for proof of possession.

New code should prefer the narrower [WalletInstanceAttestationProvider](../-wallet-instance-attestation-provider/index.md) or [WalletKeyAttestationProvider](../-wallet-key-attestation-provider/index.md) interfaces depending on the use case.

## Functions

| Name | Summary |
|---|---|
| [getKeyAttestation](../-wallet-key-attestation-provider/get-key-attestation.md) | [release]<br>abstract suspend fun [getKeyAttestation](../-wallet-key-attestation-provider/get-key-attestation.md)(keys: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;KeyInfo&gt;, nonce: Nonce?): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>Retrieves the Wallet Unit Attestation (WUA) or Key Attestation. |
| [getWalletAttestation](../-wallet-instance-attestation-provider/get-wallet-attestation.md) | [release]<br>abstract suspend fun [getWalletAttestation](../-wallet-instance-attestation-provider/get-wallet-attestation.md)(keyInfo: KeyInfo): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>Retrieves the Wallet Instance Attestation (WIA). |