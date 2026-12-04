//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkManager](index.md)/[getTrustMark](get-trust-mark.md)

# getTrustMark

[release]\
abstract suspend fun [getTrustMark](get-trust-mark.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[TrustMark](../-trust-mark/index.md)&gt;

Retrieves the complete [TrustMark](../-trust-mark/index.md) for this wallet solution.

This resolves the [TrustMarkInformation](../-trust-mark-information/index.md) (from static configuration or dynamic provider) and then fetches the [TrustMarkResource](../-trust-mark-resource/index.md) (logo and localised text) from the [TrustMarkInformation.trustMarkResourceURL](../-trust-mark-information/trust-mark-resource-u-r-l.md) via an HTTP GET to the EC-hosted resource endpoint.

#### Return

A [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) containing the [TrustMark](../-trust-mark/index.md) (information + resource), or a failure if the information could not be obtained or the resource could not be fetched or parsed.