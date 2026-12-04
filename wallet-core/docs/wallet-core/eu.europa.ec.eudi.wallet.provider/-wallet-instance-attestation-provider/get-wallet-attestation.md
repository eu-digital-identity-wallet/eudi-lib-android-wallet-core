//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.provider](../index.md)/[WalletInstanceAttestationProvider](index.md)/[getWalletAttestation](get-wallet-attestation.md)

# getWalletAttestation

[release]\
abstract suspend fun [getWalletAttestation](get-wallet-attestation.md)(keyInfo: KeyInfo): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;

Retrieves the Wallet Instance Attestation (WIA).

#### Return

A [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) containing the WIA as a signed JWT string (e.g., Client Attestation JWT).

#### Parameters

release

| | |
|---|---|
| keyInfo | Information about the cryptographic key that will be bound to this attestation. The Wallet Provider must sign the WIA such that it confirms this key belongs to a valid app instance. |