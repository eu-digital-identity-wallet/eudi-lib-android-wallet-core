//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[Config](../index.md)/[Builder](index.md)/[withAuthResponseIssChecking](with-auth-response-iss-checking.md)

# withAuthResponseIssChecking

[release]\
fun [withAuthResponseIssChecking](with-auth-response-iss-checking.md)(authResponseIssChecking: AuthorizationResponseIssChecking): [OpenId4VciManager.Config.Builder](index.md)

Sets how the `iss` parameter of the authorization response ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)) is checked against the authorization server's issuer identifier, to prevent mix-up attacks.

**Default:**AuthorizationResponseIssChecking.IfSupported, which checks it whenever it is present, and requires it when the authorization server advertises `authorization_response_iss_parameter_supported`. HAIP wallets can use AuthorizationResponseIssChecking.Required to also refuse authorization servers that do not support it.

#### Return

This builder instance for method chaining

#### Parameters

release

| | |
|---|---|
| authResponseIssChecking | the checking policy |

#### See also

| |
|---|
| AuthorizationResponseIssChecking |