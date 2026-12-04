//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet](../../index.md)/[EudiWallet](../index.md)/[Companion](index.md)/[invoke](invoke.md)

# invoke

[release]\
operator fun [invoke](invoke.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), config: [EudiWalletConfig](../../-eudi-wallet-config/index.md), walletProvider: [WalletAttestationsProvider](../../../eu.europa.ec.eudi.wallet.provider/-wallet-attestations-provider/index.md)? = null, trustMarkSource: [TrustMarkSource](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/index.md)? = null, extraConfiguration: [EudiWallet.Builder](../-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null): [EudiWallet](../index.md)

Create an instance of [EudiWallet](../index.md) with the given configuration and additional configuration using the [Builder](../-builder/index.md) class.

Trust Mark information can be supplied via [TrustMarkSource](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/index.md):

- 
   [**TrustMarkSource.Static**](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/-static/index.md): data compiled into the app at build time.
- 
   [**TrustMarkSource.Dynamic**](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/-dynamic/index.md): data fetched from a backend at runtime via [TrustMarkProvider](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-provider/index.md).

#### Parameters

release

| | |
|---|---|
| context | application context |
| config | the configuration object |
| walletProvider | optional provider for Wallet Instance/Unit Attestations |
| trustMarkSource | optional Trust Mark delivery configuration |
| extraConfiguration | additional configuration to be applied based on the [Builder](../-builder/index.md) |