//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[WalletKeyAttestationProvider](index.md)

# WalletKeyAttestationProvider

interface [WalletKeyAttestationProvider](index.md)

Provides Wallet Unit Attestation (WUA) / Key Attestation for proof of possession.

This is used when issuing with Attestation Proof Type or JWT with Key Attestation Proof Type at the Credential Endpoint.

#### Inheritors

| |
|---|
| [WalletAttestationsProvider](../-wallet-attestations-provider/index.md) |

## Functions

| Name | Summary |
|---|---|
| [getKeyAttestation](get-key-attestation.md) | [release]<br>abstract suspend fun [getKeyAttestation](get-key-attestation.md)(keys: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;KeyInfo&gt;, nonce: Nonce?): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>Retrieves the Wallet Unit Attestation (WUA) or Key Attestation. |