//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[BrowserAuthorizationHandler](index.md)/[authorize](authorize.md)

# authorize

[release]\
open suspend override fun [authorize](authorize.md)(authorizationUrl: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[AuthorizationResponse](../-authorization-response/index.md)&gt;

Handles the authorization request by presenting the authorization URL to the user and eventually returning the authorization response.

This is a suspending function that should:

1. 
   Present the authorization URL to the user (e.g., open a browser)
2. 
   Wait for the user to complete authorization
3. 
   Return the authorization code, the server state and the `iss` parameter of the     authorization response, if it has one

The `iss` parameter ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)) must be passed on in [AuthorizationResponse.issuer](../-authorization-response/issuer.md). By default ([OpenId4VciManager.Config.authResponseIssChecking](../-open-id4-vci-manager/-config/auth-response-iss-checking.md)), an authorization server that advertises `authorization_response_iss_parameter_supported` is only trusted when its response carries a matching `iss`, so a handler that drops it makes issuance from such a server fail.

#### Return

Result containing the [AuthorizationResponse](../-authorization-response/index.md) with authorization code, server state          and issuer, or a failure if authorization fails or is cancelled

#### Parameters

release

| | |
|---|---|
| authorizationUrl | The URL to present to the user for authorization |