//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../index.md)/[RequestProcessor](index.md)

# RequestProcessor

fun interface [RequestProcessor](index.md)

Interface for request processor. A request processor processes the raw request and returns a processed request. The processed request can be either a success or a failure.

On success, the processor exposes the matched credentials CredentialQueryResult, the verified Requester (cert chain, app id, origin) and any resolved TrustMetadata. The caller then drives consent UI to produce a CredentialSelection, which is passed back into Success.generateResponse to produce the wire response.

#### Inheritors

| |
|---|
| [DeviceRequestProcessor](../../eu.europa.ec.eudi.iso18013.transfer.response.device/-device-request-processor/index.md) |

## Types

| Name | Summary |
|---|---|
| [ProcessedRequest](-processed-request/index.md) | [release]<br>sealed interface [ProcessedRequest](-processed-request/index.md)<br>Represents the result of a processed request. |

## Functions

| Name | Summary |
|---|---|
| [process](process.md) | [release]<br>abstract suspend fun [process](process.md)(request: [Request](../-request/index.md)): [RequestProcessor.ProcessedRequest](-processed-request/index.md)<br>Processes the request. |