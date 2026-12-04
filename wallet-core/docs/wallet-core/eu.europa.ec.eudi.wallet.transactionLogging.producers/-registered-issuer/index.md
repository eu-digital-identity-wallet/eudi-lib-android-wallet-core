//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers](../index.md)/[RegisteredIssuer](index.md)

# RegisteredIssuer

[release]\
data class [RegisteredIssuer](index.md)(val identifier: [QualifiedIdentifier](../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

What the wallet kept about a credential's issuer when it was issued, so a deletion can still name it (TS10 §3.6). The registration certificate itself is gone by then.

## Constructors

| | |
|---|---|
| [RegisteredIssuer](-registered-issuer.md) | [release]<br>constructor(identifier: [QualifiedIdentifier](../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)? = null, name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [identifier](identifier.md) | [release]<br>val [identifier](identifier.md): [QualifiedIdentifier](../../eu.europa.ec.eudi.wallet.registration/-qualified-identifier/index.md)?<br>the issuer's registered identifier. |
| [name](name.md) | [release]<br>val [name](name.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the issuer's registered name. |