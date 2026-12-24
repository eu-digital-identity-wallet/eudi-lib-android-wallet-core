//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[Config](../index.md)/[Builder](index.md)

# Builder

[release]\
class [Builder](index.md)

Builder for [Config](../index.md)

## Constructors

| | |
|---|---|
| [Builder](-builder.md) | [release]<br>constructor() |

## Properties

| Name | Summary |
|---|---|
| [authFlowRedirectionURI](auth-flow-redirection-u-r-i.md) | [release]<br>var [authFlowRedirectionURI](auth-flow-redirection-u-r-i.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the redirection URI for the authorization flow |
| [authorizationHandler](authorization-handler.md) | [release]<br>var [authorizationHandler](authorization-handler.md): [AuthorizationHandler](../../../-authorization-handler/index.md)?<br>the handler for authorization requests. If null, uses [BrowserAuthorizationHandler](../../../-browser-authorization-handler/index.md) |
| [authResponseIssChecking](auth-response-iss-checking.md) | [release]<br>var [authResponseIssChecking](auth-response-iss-checking.md): AuthorizationResponseIssChecking<br>how the `iss` parameter of the authorization response is checked |
| [clientAuthenticationType](client-authentication-type.md) | [release]<br>var [clientAuthenticationType](client-authentication-type.md): [OpenId4VciManager.ClientAuthenticationType](../../-client-authentication-type/index.md)?<br>the client authentication type |
| [dpopConfig](dpop-config.md) | [release]<br>var [dpopConfig](dpop-config.md): [DPopConfig](../../../../eu.europa.ec.eudi.wallet.issue.openid4vci.dpop/-d-pop-config/index.md)<br>The DPoP configuration for credential issuance. |
| [issuanceMetadataStorage](issuance-metadata-storage.md) | [release]<br>var [issuanceMetadataStorage](issuance-metadata-storage.md): Storage? |
| [issuanceProofProfile](issuance-proof-profile.md) | [release]<br>var [issuanceProofProfile](issuance-proof-profile.md): [OpenId4VciManager.IssuanceProofProfile](../../-issuance-proof-profile/index.md)? |
| [parUsage](par-usage.md) | [release]<br>var [parUsage](par-usage.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>if PAR should be used |
| [proofTypes](proof-types.md) | [release]<br>var [~~proofTypes~~](proof-types.md): [OpenId4VciManager.SupportedProofTypes](../../-supported-proof-types/index.md)? |
| [responseEncryptionConfig](response-encryption-config.md) | [release]<br>var [responseEncryptionConfig](response-encryption-config.md): EncryptionSupportConfig |
| [supportedCredentialReusePolicies](supported-credential-reuse-policies.md) | [release]<br>var [supportedCredentialReusePolicies](supported-credential-reuse-policies.md): CredentialReusePolicies? |

## Functions

| Name | Summary |
|---|---|
| [build](build.md) | [release]<br>fun [build](build.md)(): [OpenId4VciManager.Config](../index.md)<br>Build the [Config](../index.md) |
| [withAuthFlowRedirectionURI](with-auth-flow-redirection-u-r-i.md) | [release]<br>fun [withAuthFlowRedirectionURI](with-auth-flow-redirection-u-r-i.md)(authFlowRedirectionURI: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): [OpenId4VciManager.Config.Builder](index.md)<br>Set the redirection URI for the authorization flow |
| [withAuthorizationHandler](with-authorization-handler.md) | [release]<br>fun [withAuthorizationHandler](with-authorization-handler.md)(authorizationHandler: [AuthorizationHandler](../../../-authorization-handler/index.md)): [OpenId4VciManager.Config.Builder](index.md)<br>Set the authorization handler for handling authorization requests. If not set, [BrowserAuthorizationHandler](../../../-browser-authorization-handler/index.md) will be used by default. |
| [withAuthResponseIssChecking](with-auth-response-iss-checking.md) | [release]<br>fun [withAuthResponseIssChecking](with-auth-response-iss-checking.md)(authResponseIssChecking: AuthorizationResponseIssChecking): [OpenId4VciManager.Config.Builder](index.md)<br>Sets how the `iss` parameter of the authorization response ([RFC 9207](https://www.rfc-editor.org/rfc/rfc9207)) is checked against the authorization server's issuer identifier, to prevent mix-up attacks. |
| [withClientAuthenticationType](with-client-authentication-type.md) | [release]<br>fun [withClientAuthenticationType](with-client-authentication-type.md)(clientAuthenticationType: [OpenId4VciManager.ClientAuthenticationType](../../-client-authentication-type/index.md)): [OpenId4VciManager.Config.Builder](index.md)<br>Set the client authentication type |
| [withDPopConfig](with-d-pop-config.md) | [release]<br>fun [withDPopConfig](with-d-pop-config.md)(dpopConfig: [DPopConfig](../../../../eu.europa.ec.eudi.wallet.issue.openid4vci.dpop/-d-pop-config/index.md)): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the DPoP (Demonstrating Proof-of-Possession) configuration. |
| [withIssuanceMetadataStorage](with-issuance-metadata-storage.md) | [release]<br>fun [withIssuanceMetadataStorage](with-issuance-metadata-storage.md)(storage: Storage?): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the storage for issuance metadata. |
| [withIssuanceProofProfile](with-issuance-proof-profile.md) | [release]<br>fun [withIssuanceProofProfile](with-issuance-proof-profile.md)(profile: [OpenId4VciManager.IssuanceProofProfile](../../-issuance-proof-profile/index.md)): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the issuance proof profile that determines how the wallet negotiates proof types with issuers. |
| [withParUsage](with-par-usage.md) | [release]<br>fun [withParUsage](with-par-usage.md)(parUsage: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)): [OpenId4VciManager.Config.Builder](index.md)<br>Set the PAR usage |
| [withResponseEncryptionConfig](with-response-encryption-config.md) | [release]<br>fun [withResponseEncryptionConfig](with-response-encryption-config.md)(responseEncryptionConfig: EncryptionSupportConfig): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the credential response encryption configuration. |
| [withSupportedCredentialReusePolicies](with-supported-credential-reuse-policies.md) | [release]<br>fun [withSupportedCredentialReusePolicies](with-supported-credential-reuse-policies.md)(policies: CredentialReusePolicies): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the credential reuse policies supported by this wallet. |
| [withSupportedProofTypes](with-supported-proof-types.md) | [release]<br>fun [~~withSupportedProofTypes~~](with-supported-proof-types.md)(proofTypes: [OpenId4VciManager.SupportedProofTypes](../../-supported-proof-types/index.md)): [OpenId4VciManager.Config.Builder](index.md)<br>Sets the supported proof types and their signing algorithms. |