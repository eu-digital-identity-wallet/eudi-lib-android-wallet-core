//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[Attribute](index.md)

# Attribute

[release]\
@Serializable

data class [Attribute](index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

An attribute to be included in the signature, as defined by CSC Data Model clause 7.2.

## Constructors

| | |
|---|---|
| [Attribute](-attribute.md) | [release]<br>constructor(name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [name](name.md) | [release]<br>@SerialName(value = &quot;attribute_name&quot;)<br>val [name](name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the name of the attribute |
| [value](value.md) | [release]<br>@SerialName(value = &quot;attribute_value&quot;)<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the value of the attribute |