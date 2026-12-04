//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../../index.md)/[OpenId4VpConfig](../../index.md)/[EncryptionPolicy](../index.md)/[Companion](index.md)/[HAIP](-h-a-i-p.md)

# HAIP

[release]\
val [HAIP](-h-a-i-p.md): [OpenId4VpConfig.EncryptionPolicy](../index.md)

HAIP profile — accepts only encrypted response modes:

- 
   OpenID4VP flow: ResponseMode.DirectPostJwt
- 
   DC-API flow:    ResponseMode.DCApiJwt

Anything else is rejected.