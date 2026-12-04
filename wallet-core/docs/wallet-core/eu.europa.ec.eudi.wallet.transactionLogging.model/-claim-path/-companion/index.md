//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[ClaimPath](../index.md)/[Companion](index.md)

# Companion

[release]\
object [Companion](index.md)

## Functions

| Name | Summary |
|---|---|
| [key](key.md) | [release]<br>fun [key](key.md)(name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [ClaimPath](../index.md)<br>Build a single-key path. |
| [ofKeys](of-keys.md) | [release]<br>fun [ofKeys](of-keys.md)(vararg names: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [ClaimPath](../index.md)<br>Build a path of only key segments, e.g. `ofKeys(namespace, dataElement)` for mdoc or `ofKeys("address", "locality")` for JSON. |