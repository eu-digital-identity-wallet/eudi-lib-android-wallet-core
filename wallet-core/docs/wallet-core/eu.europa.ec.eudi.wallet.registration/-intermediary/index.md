//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[Intermediary](index.md)

# Intermediary

[release]\
data class [Intermediary](index.md)(val identifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

An intermediary presenting a request on behalf of the relying party. Corresponds to the WRPRC `intermediary` claim.

## Constructors

| | |
|---|---|
| [Intermediary](-intermediary.md) | [release]<br>constructor(identifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [identifier](identifier.md) | [release]<br>val [identifier](identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the intermediary's unique identifier (WRPRC `intermediary.sub`) |
| [name](name.md) | [release]<br>val [name](name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the user-friendly name of the intermediary (WRPRC `intermediary.name`) |

## Functions

| Name | Summary |
|---|---|
| [structuredIdentifier](../structured-identifier.md) | [release]<br>fun [Intermediary](index.md).[structuredIdentifier](../structured-identifier.md)(): [QualifiedIdentifier](../-qualified-identifier/index.md)?<br>The intermediary's identifier in structured form. Its `sub` follows the same scheme-prefix convention as the relying party's own, so it is decoded the same way; null if the scheme is not recognized. |