//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[Builder](index.md)/[withEncryptionPolicy](with-encryption-policy.md)

# withEncryptionPolicy

[release]\
fun [withEncryptionPolicy](with-encryption-policy.md)(encryptionPolicy: [OpenId4VpConfig.EncryptionPolicy](../-encryption-policy/index.md)): [OpenId4VpConfig.Builder](index.md)

Sets the [EncryptionPolicy](../-encryption-policy/index.md) applied to the response mode of an incoming request. Defaults to [EncryptionPolicy.HAIP](../-encryption-policy/-companion/-h-a-i-p.md), which accepts only encrypted response modes.

#### Parameters

release

| | |
|---|---|
| encryptionPolicy | the policy to apply. |