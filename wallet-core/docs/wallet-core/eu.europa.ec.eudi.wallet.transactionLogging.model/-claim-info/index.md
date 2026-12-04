//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[ClaimInfo](index.md)

# ClaimInfo

[release]\
@Serializable

data class [ClaimInfo](index.md)(val credentialIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val claims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath](../-claim-path/index.md)&gt;)

Which claims were requested or presented in a transaction (TS10 §3.19.2).

Holds only which claims were involved, not their values.

## Constructors

| | |
|---|---|
| [ClaimInfo](-claim-info.md) | [release]<br>constructor(credentialIdentifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), claims: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath](../-claim-path/index.md)&gt;) |

## Properties

| Name | Summary |
|---|---|
| [claims](claims.md) | [release]<br>val [claims](claims.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimPath](../-claim-path/index.md)&gt;<br>the claim paths involved. Each [ClaimPath](../-claim-path/index.md) is one OpenID4VP §7 path pointer. |
| [credentialIdentifier](credential-identifier.md) | [release]<br>val [credentialIdentifier](credential-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the credential the claims belong to; the `vct` value for SD-JWT VC or the `docType` value for ISO/IEC 18013-5. |