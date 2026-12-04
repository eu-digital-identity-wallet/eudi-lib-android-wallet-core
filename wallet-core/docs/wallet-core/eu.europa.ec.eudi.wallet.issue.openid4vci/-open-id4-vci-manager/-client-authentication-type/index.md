//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../index.md)/[OpenId4VciManager](../index.md)/[ClientAuthenticationType](index.md)

# ClientAuthenticationType

sealed interface [ClientAuthenticationType](index.md)

Client Authentication for the OpenId4Vci issuer

#### Inheritors

| |
|---|
| [None](-none/index.md) |
| [AttestationBased](-attestation-based/index.md) |

## Types

| Name | Summary |
|---|---|
| [AttestationBased](-attestation-based/index.md) | [release]<br>data class [AttestationBased](-attestation-based/index.md)(val clientId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [OpenId4VciManager.ClientAuthenticationType](index.md)<br>Attestation based client authentication. Requires a [WalletInstanceAttestationProvider](../../../eu.europa.ec.eudi.wallet.provider/-wallet-instance-attestation-provider/index.md) to be available at runtime, typically provided via [EudiWallet.walletProvider](../../../eu.europa.ec.eudi.wallet/-eudi-wallet/wallet-provider.md) or [OpenId4VciManager.Builder.walletAttestationsProvider](../-builder/wallet-attestations-provider.md). |
| [None](-none/index.md) | [release]<br>data class [None](-none/index.md)(val clientId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [OpenId4VciManager.ClientAuthenticationType](index.md)<br>No client authentication, only client id is provided |