//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer](../../index.md)/[TransferEvent](../index.md)/[Rejected](index.md)

# Rejected

[release]\
data class [Rejected](index.md)(val redirectUri: [URI](https://developer.android.com/reference/kotlin/java/net/URI.html)?) : [TransferEvent](../index.md)

Rejected event. This event is triggered when the verifier rejects the response. This event is to be used for implementation of the OpenId4VP protocol.

## Constructors

| | |
|---|---|
| [Rejected](-rejected.md) | [release]<br>constructor(redirectUri: [URI](https://developer.android.com/reference/kotlin/java/net/URI.html)?) |

## Properties

| Name | Summary |
|---|---|
| [redirectUri](redirect-uri.md) | [release]<br>val [redirectUri](redirect-uri.md): [URI](https://developer.android.com/reference/kotlin/java/net/URI.html)?<br>the optional redirect URI provided by the verifier |