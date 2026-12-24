//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[OpenId4VciManager](index.md)/[resumeWithAuthorization](resume-with-authorization.md)

# resumeWithAuthorization

[release]\
abstract fun [resumeWithAuthorization](resume-with-authorization.md)(uri: [Uri](https://developer.android.com/reference/kotlin/android/net/Uri.html))

Resume the authorization flow after the user has been redirected back to the app.

**Note:** This method should only be called when using the default [BrowserAuthorizationHandler](../-browser-authorization-handler/index.md). If you are using a custom [AuthorizationHandler](../-authorization-handler/index.md) implementation, you are responsible for providing the authorization code, state and `iss` directly to your handler. Custom handlers should manage their own authorization flow completion without relying on this method.

#### Parameters

release

| | |
|---|---|
| uri | the redirect uri, unmodified, with the authorization code, state and, when the         authorization server sends it, `iss` (RFC 9207) parameters |

#### See also

| |
|---|
| [BrowserAuthorizationHandler](../-browser-authorization-handler/index.md) |
| [AuthorizationHandler](../-authorization-handler/index.md) |

#### Throws

| | |
|---|---|
| [IllegalStateException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-state-exception/index.html) | if no authorization request to resume or if a custom          [AuthorizationHandler](../-authorization-handler/index.md) is being used |

[release]\
abstract fun [resumeWithAuthorization](resume-with-authorization.md)(uri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

Resume the authorization flow after the user has been redirected back to the app.

**Note:** This method should only be called when using the default [BrowserAuthorizationHandler](../-browser-authorization-handler/index.md). If you are using a custom [AuthorizationHandler](../-authorization-handler/index.md) implementation, you are responsible for providing the authorization code, state and `iss` directly to your handler. Custom handlers should manage their own authorization flow completion without relying on this method.

#### Parameters

release

| | |
|---|---|
| uri | the redirect uri string, unmodified, with the authorization code, state and, when         the authorization server sends it, `iss` (RFC 9207) parameters |

#### See also

| |
|---|
| [BrowserAuthorizationHandler](../-browser-authorization-handler/index.md) |
| [AuthorizationHandler](../-authorization-handler/index.md) |

#### Throws

| | |
|---|---|
| [IllegalStateException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-state-exception/index.html) | if no authorization request to resume or if a custom          [AuthorizationHandler](../-authorization-handler/index.md) is being used |