//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkProvider](index.md)/[getTrustMarkInformation](get-trust-mark-information.md)

# getTrustMarkInformation

[release]\
abstract suspend fun [getTrustMarkInformation](get-trust-mark-information.md)(): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[TrustMarkInformation](../-trust-mark-information/index.md)&gt;

Retrieves the [TrustMarkInformation](../-trust-mark-information/index.md) for this wallet solution.

#### Return

A [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) containing the trust mark information, or a failure if the information could not be obtained.