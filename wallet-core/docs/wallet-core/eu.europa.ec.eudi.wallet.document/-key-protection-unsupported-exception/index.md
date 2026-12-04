//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.document](../index.md)/[KeyProtectionUnsupportedException](index.md)

# KeyProtectionUnsupportedException

[release]\
class [KeyProtectionUnsupportedException](index.md)(val protection: [KeyProtectionUnsupportedException.Protection](-protection/index.md), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [IllegalStateException](https://developer.android.com/reference/kotlin/java/lang/IllegalStateException.html)

Thrown when the wallet is built with [KeyProtectionPolicy.Required](../-key-protection-policy/-required/index.md) for a protection that the device does not support.

## Constructors

| | |
|---|---|
| [KeyProtectionUnsupportedException](-key-protection-unsupported-exception.md) | [release]<br>constructor(protection: [KeyProtectionUnsupportedException.Protection](-protection/index.md), message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Types

| Name | Summary |
|---|---|
| [Protection](-protection/index.md) | [release]<br>enum [Protection](-protection/index.md) : [Enum](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-enum/index.html)&lt;[KeyProtectionUnsupportedException.Protection](-protection/index.md)&gt; <br>A key protection that the device may not support. |

## Properties

| Name | Summary |
|---|---|
| [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |
| [protection](protection.md) | [release]<br>val [protection](protection.md): [KeyProtectionUnsupportedException.Protection](-protection/index.md)<br>the protection that the device does not support |