//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[Pseudonym](index.md)

# Pseudonym

[release]\
@Serializable

data class [Pseudonym](index.md)(val value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val alias: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

A pseudonym (TS10 §3.19.3). Used by pseudonym transaction types.

## Constructors

| | |
|---|---|
| [Pseudonym](-pseudonym.md) | [release]<br>constructor(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), alias: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [alias](alias.md) | [release]<br>val [alias](alias.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>an optional friendly name. |
| [value](value.md) | [release]<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the pseudonym value. |