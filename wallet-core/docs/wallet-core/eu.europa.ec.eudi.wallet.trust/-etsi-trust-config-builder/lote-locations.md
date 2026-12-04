//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[loteLocations](lote-locations.md)

# loteLocations

[release]\
fun [loteLocations](lote-locations.md)(locations: SupportedLists&lt;Uri&gt;)

Sets the LoTE download locations.

Example:

```kotlin
loteLocations(SupportedLists(
    pidProviders = Uri("https://trustedlist.../PIDProviders.jwt"),
    wrpacProviders = Uri("https://trustedlist.../WRPACProviders.jwt"),
    wrprcProviders = Uri("https://trustedlist.../WRPRCProviders.jwt"),
))
```

#### Parameters

release

| | |
|---|---|
| locations | the supported lists with LoTE URLs |