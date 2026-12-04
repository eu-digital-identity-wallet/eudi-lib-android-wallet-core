//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../index.md)/[ReaderAuthPolicyException](index.md)

# ReaderAuthPolicyException

[release]\
class [ReaderAuthPolicyException](index.md)(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : [Exception](https://developer.android.com/reference/kotlin/java/lang/Exception.html)

Thrown when a [ReaderAuthPolicy](../-reader-auth-policy/index.md) rejects a verifier request during response generation.

Wallet-UI code can catch this type to distinguish reader-authentication policy rejections from other failures without string-matching the message.

## Constructors

| | |
|---|---|
| [ReaderAuthPolicyException](-reader-auth-policy-exception.md) | [release]<br>constructor(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [cause](index.md#-654012527%2FProperties%2F1715836493) | [release]<br>open val [cause](index.md#-654012527%2FProperties%2F1715836493): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](index.md#1824300659%2FProperties%2F1715836493) | [release]<br>open val [message](index.md#1824300659%2FProperties%2F1715836493): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |