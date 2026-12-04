//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIResponse](index.md)

# DCAPIResponse

sealed interface [DCAPIResponse](index.md) : Response

A response for the Digital Credential API (DCAPI). There is one subtype per protocol, since the payloads differ:

- 
   [IsoMdocDCAPIResponse](../-iso-mdoc-d-c-a-p-i-response/index.md) for ISO mdoc — an ISO 18013-5 device response;
- 
   [OpenId4VpDCAPIResponse](../-open-id4-vp-d-c-a-p-i-response/index.md) for OpenID4VP — a verifiable presentation token.

Each carries the [intent](intent.md) returned to the system. The protocol-specific payload is also kept in structured form, so it remains available even when the [intent](intent.md) carries an encrypted response.

#### Inheritors

| |
|---|
| [IsoMdocDCAPIResponse](../-iso-mdoc-d-c-a-p-i-response/index.md) |
| [OpenId4VpDCAPIResponse](../-open-id4-vp-d-c-a-p-i-response/index.md) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [intent](intent.md) | [release]<br>abstract val [intent](intent.md): [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html) |