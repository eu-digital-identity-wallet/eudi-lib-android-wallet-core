//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[ClaimPath](index.md)

# ClaimPath

[release]\
@Serializable(with = ClaimPathSerializer::class)

data class [ClaimPath](index.md)(val segments: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath.Segment](-segment/index.md)&gt;)

Points to a claim (or set of claims) inside a credential (OpenID4VP §7).

A non-empty list of [Segment](-segment/index.md)s. Each segment is one of:

- 
   [Segment.Key](-segment/-key/index.md) — a JSON object key, or an mdoc `[namespace, dataElement]`.
- 
   [Segment.Index](-segment/-index/index.md) — a non-negative array index, e.g. `["documents", 0, "type"]`.
- 
   [Segment.Wildcard](-segment/-wildcard/index.md) — every element of the array here, e.g. `["nationalities", null]`.

On the wire it's a JSON array of strings, non-negative integers, and `null` (OpenID4VP §7.3, also TS10 §3.19.2). Examples:

```kotlin
["family_name"]              → ofKeys("family_name")
["address", "locality"]      → ofKeys("address", "locality")
["nationalities", null]      → ClaimPath(Key("nationalities"), Wildcard)
```

## Constructors

| | |
|---|---|
| [ClaimPath](-claim-path.md) | [release]<br>constructor(segments: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath.Segment](-segment/index.md)&gt;) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |
| [Segment](-segment/index.md) | [release]<br>sealed interface [Segment](-segment/index.md)<br>A single segment of a [ClaimPath](index.md). |

## Properties

| Name | Summary |
|---|---|
| [segments](segments.md) | [release]<br>val [segments](segments.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath.Segment](-segment/index.md)&gt; |

## Functions

| Name | Summary |
|---|---|
| [append](append.md) | [release]<br>fun [append](append.md)(segment: [ClaimPath.Segment](-segment/index.md)): [ClaimPath](index.md)<br>Return a new path with [segment](append.md) added at the end. |
| [appendIndex](append-index.md) | [release]<br>fun [appendIndex](append-index.md)(value: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)): [ClaimPath](index.md)<br>Append an array-index segment. The index must be non-negative. |
| [appendKey](append-key.md) | [release]<br>fun [appendKey](append-key.md)(name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [ClaimPath](index.md)<br>Append a string key segment. |
| [appendWildcard](append-wildcard.md) | [release]<br>fun [appendWildcard](append-wildcard.md)(): [ClaimPath](index.md)<br>Append a wildcard segment (all elements of the array here). |