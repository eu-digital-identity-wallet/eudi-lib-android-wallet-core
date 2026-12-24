//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[AuthorizationResponse](index.md)

# AuthorizationResponse

[release]\
data class [AuthorizationResponse](index.md)@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)constructor(val authorizationCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val serverState: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val dpopNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val issuer: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

Response from the authorization flow containing the authorization code, server state and, when the authorization server returns it, its issuer identifier.

## Constructors

| | |
|---|---|
| [AuthorizationResponse](-authorization-response.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>constructor(authorizationCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), serverState: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), dpopNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, issuer: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [authorizationCode](authorization-code.md) | [release]<br>val [authorizationCode](authorization-code.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The authorization code received from the authorization server |
| [dpopNonce](dpop-nonce.md) | [release]<br>val [dpopNonce](dpop-nonce.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>The DPoP nonce the authorization server returned with the authorization response, if any. When present and not blank, it is used for the token request instead of the nonce obtained during the authorization request. Only return a nonce issued by the authorization server whose token endpoint is used. |
| [issuer](issuer.md) | [release]<br>val [issuer](issuer.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>The `iss` parameter of the authorization response ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)),            or null when the response has none. It is checked against the authorization server's            issuer identifier according to [OpenId4VciManager.Config.authResponseIssChecking](../-open-id4-vci-manager/-config/auth-response-iss-checking.md), to            prevent mix-up attacks. Custom [AuthorizationHandler](../-authorization-handler/index.md)s should pass it on. |
| [serverState](server-state.md) | [release]<br>val [serverState](server-state.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The state parameter from the authorization server used for CSRF protection |