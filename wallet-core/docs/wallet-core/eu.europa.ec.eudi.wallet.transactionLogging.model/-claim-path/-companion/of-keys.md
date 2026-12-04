//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[ClaimPath](../index.md)/[Companion](index.md)/[ofKeys](of-keys.md)

# ofKeys

[release]\
fun [ofKeys](of-keys.md)(vararg names: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [ClaimPath](../index.md)

Build a path of only key segments, e.g. `ofKeys(namespace, dataElement)` for mdoc or `ofKeys("address", "locality")` for JSON.