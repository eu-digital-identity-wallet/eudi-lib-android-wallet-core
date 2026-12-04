//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[AccessControlMethod](index.md)

# AccessControlMethod

[release]\
@Serializable

data class [AccessControlMethod](index.md)(val accessMode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val oneTimePassword: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

How a document is accessed.

## Constructors

| | |
|---|---|
| [AccessControlMethod](-access-control-method.md) | [release]<br>constructor(accessMode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), oneTimePassword: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [accessMode](access-mode.md) | [release]<br>@SerialName(value = &quot;type&quot;)<br>val [accessMode](access-mode.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the access method, for example [ACCESS_MODE_PUBLIC](-companion/-a-c-c-e-s-s_-m-o-d-e_-p-u-b-l-i-c.md) |
| [oneTimePassword](one-time-password.md) | [release]<br>@SerialName(value = &quot;oneTimePassword&quot;)<br>val [oneTimePassword](one-time-password.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the password to access the document, required for [ACCESS_MODE_ONE_TIME_PASSWORD](-companion/-a-c-c-e-s-s_-m-o-d-e_-o-n-e_-t-i-m-e_-p-a-s-s-w-o-r-d.md) |