//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[Config](../index.md)/[Builder](index.md)/[withResponseEncryptionConfig](with-response-encryption-config.md)

# withResponseEncryptionConfig

[release]\
fun [withResponseEncryptionConfig](with-response-encryption-config.md)(responseEncryptionConfig: EncryptionSupportConfig): [OpenId4VciManager.Config.Builder](index.md)

Sets the credential response encryption configuration.

Controls whether and how credential responses from the issuer are encrypted. The configuration includes the encryption policy, EC key curve, and RSA key size.

**Default:**CredentialResponseEncryptionPolicy.REQUIRED with EC P-256 and RSA 2048

#### Return

This builder instance for method chaining

#### Parameters

release

| | |
|---|---|
| responseEncryptionConfig | The EncryptionSupportConfig to use |

#### See also

| |
|---|
| EncryptionSupportConfig |
| CredentialResponseEncryptionPolicy |