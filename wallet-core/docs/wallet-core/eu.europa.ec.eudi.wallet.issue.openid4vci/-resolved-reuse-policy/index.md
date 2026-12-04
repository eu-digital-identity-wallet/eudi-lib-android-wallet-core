//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[ResolvedReusePolicy](index.md)

# ResolvedReusePolicy

[release]\
data class [ResolvedReusePolicy](index.md)(val credentialPolicy: CreateDocumentSettings.CredentialPolicy, val selectedEudiReusePolicy: EudiReusePolicy)

The result of resolving an issuer's credential reuse policy against the wallet's supported policies.

## Constructors

| | |
|---|---|
| [ResolvedReusePolicy](-resolved-reuse-policy.md) | [release]<br>constructor(credentialPolicy: CreateDocumentSettings.CredentialPolicy, selectedEudiReusePolicy: EudiReusePolicy) |

## Properties

| Name | Summary |
|---|---|
| [credentialPolicy](credential-policy.md) | [release]<br>val [credentialPolicy](credential-policy.md): CreateDocumentSettings.CredentialPolicy<br>The CredentialPolicy that the document should be created with.            The number of credentials (batch size) is embedded in the policy itself via            CredentialPolicy.numberOfCredentials. |
| [selectedEudiReusePolicy](selected-eudi-reuse-policy.md) | [release]<br>val [selectedEudiReusePolicy](selected-eudi-reuse-policy.md): EudiReusePolicy<br>The specific EudiReusePolicy option that was selected            from the issuer's advertised options. |