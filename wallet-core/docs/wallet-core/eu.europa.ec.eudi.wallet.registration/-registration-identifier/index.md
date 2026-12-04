//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.registration](../index.md)/[RegistrationIdentifier](index.md)

# RegistrationIdentifier

[release]\
data class [RegistrationIdentifier](index.md)(val value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

An identifier of the relying party as recorded in a national register. Corresponds to the WRPRC `Identifier` structure. It carries the ETSI EN 319 412-1 clause 5.1.4 legal-person semantic identifier, with the scheme encoded as a prefix in value (for example `"LEIXG-…"`). For the decoded scheme URI and bare value see [structuredIdentifier](../structured-identifier.md).

## Constructors

| | |
|---|---|
| [RegistrationIdentifier](-registration-identifier.md) | [release]<br>constructor(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [value](value.md) | [release]<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the identifier value |