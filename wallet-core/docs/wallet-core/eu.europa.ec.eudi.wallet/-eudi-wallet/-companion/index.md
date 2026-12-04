//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet](../../index.md)/[EudiWallet](../index.md)/[Companion](index.md)

# Companion

[release]\
object [Companion](index.md)

## Functions

| Name | Summary |
|---|---|
| [invoke](invoke.md) | [release]<br>operator fun [invoke](invoke.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), config: [EudiWalletConfig](../../-eudi-wallet-config/index.md), walletProvider: [WalletAttestationsProvider](../../../eu.europa.ec.eudi.wallet.provider/-wallet-attestations-provider/index.md)? = null, trustMarkSource: [TrustMarkSource](../../../eu.europa.ec.eudi.wallet.trustmark/-trust-mark-source/index.md)? = null, extraConfiguration: [EudiWallet.Builder](../-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)? = null): [EudiWallet](../index.md)<br>Create an instance of [EudiWallet](../index.md) with the given configuration and additional configuration using the [Builder](../-builder/index.md) class. |