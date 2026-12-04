//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[Config](../index.md)/[Builder](index.md)/[withSupportedCredentialReusePolicies](with-supported-credential-reuse-policies.md)

# withSupportedCredentialReusePolicies

[release]\
fun [withSupportedCredentialReusePolicies](with-supported-credential-reuse-policies.md)(policies: CredentialReusePolicies): [OpenId4VciManager.Config.Builder](index.md)

Sets the credential reuse policies supported by this wallet.

When configured, the wallet will validate the issuer's `credential_reuse_policy` metadata against these supported policies during issuance, per ETSI TS 119 472-3.

#### Return

This builder instance for method chaining

#### Parameters

release

| | |
|---|---|
| policies | The CredentialReusePolicies supported by this wallet.         Use CredentialReusePolicies.Supported to declare supported policies,         or CredentialReusePolicies.Required to require at least one matching policy. |

#### See also

| |
|---|
| CredentialReusePolicies |