//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[QualifiedIdentifier](index.md)

# QualifiedIdentifier

[release]\
@Serializable

data class [QualifiedIdentifier](index.md)(val type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

An identifier in structured form: the scheme type as a URI and the bare value. Derived from a raw [RegistrationIdentifier](../-registration-identifier/index.md) via [structuredIdentifier](../structured-identifier.md).

## Constructors

| | |
|---|---|
| [QualifiedIdentifier](-qualified-identifier.md) | [release]<br>constructor(type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [type](type.md) | [release]<br>val [type](type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the identifier scheme as a URI (for example [LEI](-companion/-l-e-i.md), [EUID](-companion/-e-u-i-d.md)). |
| [value](value.md) | [release]<br>@SerialName(value = &quot;identifier&quot;)<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the bare identifier value. |