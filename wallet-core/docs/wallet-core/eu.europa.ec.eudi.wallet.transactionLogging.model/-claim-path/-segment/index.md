//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../../index.md)/[ClaimPath](../index.md)/[Segment](index.md)

# Segment

sealed interface [Segment](index.md)

A single segment of a [ClaimPath](../index.md).

#### Inheritors

| |
|---|
| [Key](-key/index.md) |
| [Index](-index/index.md) |
| [Wildcard](-wildcard/index.md) |

## Types

| Name | Summary |
|---|---|
| [Index](-index/index.md) | [release]<br>@Serializable<br>data class [Index](-index/index.md)(val value: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)) : [ClaimPath.Segment](index.md)<br>A non-negative array index. |
| [Key](-key/index.md) | [release]<br>@Serializable<br>data class [Key](-key/index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [ClaimPath.Segment](index.md)<br>A JSON object key, or an mdoc namespace/element name. |
| [Wildcard](-wildcard/index.md) | [release]<br>@Serializable<br>data object [Wildcard](-wildcard/index.md) : [ClaimPath.Segment](index.md)<br>Every element of the array here (JSON `null` on the wire). |