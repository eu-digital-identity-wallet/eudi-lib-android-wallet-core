//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[Checksum](index.md)

# Checksum

[release]\
@Serializable

data class [Checksum](index.md)(val value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val algorithmOid: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

A digest with which a retrieved document is checked.

## Constructors

| | |
|---|---|
| [Checksum](-checksum.md) | [release]<br>constructor(value: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), algorithmOid: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [algorithmOid](algorithm-oid.md) | [release]<br>@SerialName(value = &quot;algorithmOID&quot;)<br>val [algorithmOid](algorithm-oid.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the object identifier of the algorithm that produced value |
| [value](value.md) | [release]<br>@SerialName(value = &quot;value&quot;)<br>val [value](value.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the digest |