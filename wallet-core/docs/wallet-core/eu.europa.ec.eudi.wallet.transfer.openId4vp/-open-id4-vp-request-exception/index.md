//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../index.md)/[OpenId4VpRequestException](index.md)

# OpenId4VpRequestException

[release]\
class [OpenId4VpRequestException](index.md) : [RuntimeException](https://developer.android.com/reference/kotlin/java/lang/RuntimeException.html)

An OpenID4VP request that the wallet did not accept.

error identifies what was wrong with the request and is the same error that is reported to the verifier. Consumers match on it to choose the message they show to the user; the exception message itself describes the error for logs and is not meant to be displayed.

## Properties

| Name | Summary |
|---|---|
| [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [error](error.md) | [release]<br>val [error](error.md): AuthorizationRequestError<br>the error that the request was rejected with |
| [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |