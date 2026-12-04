//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkProvider](index.md)

# TrustMarkProvider

[release]\
fun interface [TrustMarkProvider](index.md)

Provider interface for EUDI Wallet Trust Mark information.

The consuming application implements this interface to supply [TrustMarkInformation](../-trust-mark-information/index.md) to the wallet core. The data may come from:

- 
   A **bundled configuration** compiled into the app at build time, or
- 
   A **Wallet Provider backend** that serves trust mark data on demand.

```kotlin
val provider = TrustMarkProvider {
    Result.success(TrustMarkInformation(
        trustMarkResourceURL = "https://...",
        listOfCertifiedWalletsURL = "https://...",
        walletSolutionInfoPageURL = "https://...",
    ))
}
```

## Functions

| Name | Summary |
|---|---|
| [getTrustMarkInformation](get-trust-mark-information.md) | [release]<br>abstract suspend fun [getTrustMarkInformation](get-trust-mark-information.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[TrustMarkInformation](../-trust-mark-information/index.md)&gt;<br>Retrieves the [TrustMarkInformation](../-trust-mark-information/index.md) for this wallet solution. |