//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[ClientAuthenticationType](../index.md)/[AttestationBased](index.md)

# AttestationBased

data class [AttestationBased](index.md)(val clientId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [OpenId4VciManager.ClientAuthenticationType](../index.md)

Attestation based client authentication. Requires a [WalletInstanceAttestationProvider](../../../../eu.europa.ec.eudi.wallet.provider/-wallet-instance-attestation-provider/index.md) to be available at runtime, typically provided via [EudiWallet.walletProvider](../../../../eu.europa.ec.eudi.wallet/-eudi-wallet/wallet-provider.md) or [OpenId4VciManager.Builder.walletAttestationsProvider](../../-builder/wallet-attestations-provider.md).

#### Parameters

release

| | |
|---|---|
| clientId | the client id |

## Constructors

| | |
|---|---|
| [AttestationBased](-attestation-based.md) | [release]<br>constructor(clientId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [clientId](client-id.md) | [release]<br>val [clientId](client-id.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |