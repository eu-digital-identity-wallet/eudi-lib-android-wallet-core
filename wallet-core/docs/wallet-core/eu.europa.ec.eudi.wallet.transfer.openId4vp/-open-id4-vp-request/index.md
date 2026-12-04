//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../index.md)/[OpenId4VpRequest](index.md)

# OpenId4VpRequest

[release]\
class [OpenId4VpRequest](index.md) : Request

An OpenID4VP request resolved by the OpenID4VP library, with the authentication of its verifier. Only the wallet creates instances; they are the requests that [eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql.DcqlRequestProcessor](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md) processes.

## Properties

| Name | Summary |
|---|---|
| [resolvedRequestObject](resolved-request-object.md) | [release]<br>val [resolvedRequestObject](resolved-request-object.md): ResolvedRequestObject<br>the resolved request |
| [responseEncryptionParameters](response-encryption-parameters.md) | [release]<br>val [responseEncryptionParameters](response-encryption-parameters.md): EncryptionParameters?<br>Computes the encryption parameters required to send a response (Success or Error) if the Verifier requested JARM encryption. |