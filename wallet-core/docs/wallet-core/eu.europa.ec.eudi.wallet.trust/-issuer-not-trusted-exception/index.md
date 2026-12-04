//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[IssuerNotTrustedException](index.md)

# IssuerNotTrustedException

class [IssuerNotTrustedException](index.md)(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null) : [Exception](https://developer.android.com/reference/kotlin/java/lang/Exception.html)

Thrown when the issuer certificate chain is not trusted and the [trust policy](../-trust-policy/index.md) action is [TrustPolicy.Action.ENFORCE](../-trust-policy/-action/-e-n-f-o-r-c-e/index.md).

#### Parameters

release

| | |
|---|---|
| message | description of the trust failure |
| cause | the underlying cause from the trust evaluation, if available |

## Constructors

| | |
|---|---|
| [IssuerNotTrustedException](-issuer-not-trusted-exception.md) | [release]<br>constructor(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [cause](index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |