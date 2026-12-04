//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../../index.md)/[TrustMarkSource](../index.md)/[Dynamic](index.md)

# Dynamic

[release]\
data class [Dynamic](index.md)(val provider: [TrustMarkProvider](../../-trust-mark-provider/index.md)) : [TrustMarkSource](../index.md)

Dynamic (on-demand) source. The provider is called at runtime to fetch Trust Mark information from a Wallet Provider backend.

## Constructors

| | |
|---|---|
| [Dynamic](-dynamic.md) | [release]<br>constructor(provider: [TrustMarkProvider](../../-trust-mark-provider/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [provider](provider.md) | [release]<br>val [provider](provider.md): [TrustMarkProvider](../../-trust-mark-provider/index.md) |