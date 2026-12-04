//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[StatusListNotTrustedException](index.md)

# StatusListNotTrustedException

class [StatusListNotTrustedException](index.md)(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null) : [Exception](https://developer.android.com/reference/kotlin/java/lang/Exception.html)

Thrown when the status list token signer's certificate chain is not trusted and the [trust policy](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/index.md) action is [ENFORCE](../../eu.europa.ec.eudi.wallet.trust/-trust-policy/-action/-e-n-f-o-r-c-e/index.md).

#### Parameters

release

| | |
|---|---|
| message | description of the trust failure |
| cause | the underlying cause from the trust evaluation, if available |

## Constructors

| | |
|---|---|
| [StatusListNotTrustedException](-status-list-not-trusted-exception.md) | [release]<br>constructor(message: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), cause: [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |