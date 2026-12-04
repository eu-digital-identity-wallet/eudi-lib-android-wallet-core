//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[WalletInstanceAttestationProvider](index.md)

# WalletInstanceAttestationProvider

interface [WalletInstanceAttestationProvider](index.md)

Provides Wallet Instance Attestation (WIA) for client authentication.

This attestation proves that the Wallet Application is genuine, untampered with, and trusted by the Wallet Provider. It is used for **Client Authentication** at the Authorization Server's Token Endpoint (OAuth 2.0).

#### Inheritors

| |
|---|
| [WalletAttestationsProvider](../-wallet-attestations-provider/index.md) |

## Functions

| Name | Summary |
|---|---|
| [getWalletAttestation](get-wallet-attestation.md) | [release]<br>abstract suspend fun [getWalletAttestation](get-wallet-attestation.md)(keyInfo: KeyInfo): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>Retrieves the Wallet Instance Attestation (WIA). |