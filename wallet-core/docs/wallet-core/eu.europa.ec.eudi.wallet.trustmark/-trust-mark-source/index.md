//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkSource](index.md)

# TrustMarkSource

sealed interface [TrustMarkSource](index.md)

Sealed hierarchy representing how Trust Mark information is sourced.

Matches the two delivery mechanisms described in EC TS01 v1.2:

- 
   **Pre-distribution**: data compiled into the Wallet Solution at build time ([Static](-static/index.md)).
- 
   **On-demand**: data fetched from a Wallet Provider backend at runtime ([Dynamic](-dynamic/index.md)).

Pass an instance to [EudiWallet.invoke](../../eu.europa.ec.eudi.wallet/-eudi-wallet/-companion/invoke.md) or [EudiWallet.Builder](../../eu.europa.ec.eudi.wallet/-eudi-wallet/-builder/index.md) to configure the wallet's Trust Mark support.

#### Inheritors

| |
|---|
| [Static](-static/index.md) |
| [Dynamic](-dynamic/index.md) |

## Types

| Name | Summary |
|---|---|
| [Dynamic](-dynamic/index.md) | [release]<br>data class [Dynamic](-dynamic/index.md)(val provider: [TrustMarkProvider](../-trust-mark-provider/index.md)) : [TrustMarkSource](index.md)<br>Dynamic (on-demand) source. The provider is called at runtime to fetch Trust Mark information from a Wallet Provider backend. |
| [Static](-static/index.md) | [release]<br>data class [Static](-static/index.md)(val information: [TrustMarkInformation](../-trust-mark-information/index.md)) : [TrustMarkSource](index.md)<br>Static (pre-distribution) source. The information is known at build time and returned directly without any network call. |