//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response.device](../index.md)/[DeviceRequestProcessor](index.md)

# DeviceRequestProcessor

[release]\
class [DeviceRequestProcessor](index.md)(documentManager: DocumentManager, readerAuthPolicy: [ReaderAuthPolicy](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/index.md), zkSystemRepository: ZkSystemRepository? = null, zkResponsePolicy: [ZkResponsePolicy](../../eu.europa.ec.eudi.iso18013.transfer.zkp/-zk-response-policy/index.md) = ZkResponsePolicy.Strict, wrpRegistrationValidator: [WrpRegistrationValidator](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-validator/index.md)? = null) : [RequestProcessor](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/index.md)

Implementation of [RequestProcessor](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/index.md) for [DeviceRequest](../-device-request/index.md) (ISO 18013-5).

Builds a PresentmentData directly from the matched documents, one PresentmentUseCase per parsed DocRequest. Each use case has one solution per candidate credential that has **at least one** of the verifier's requested data elements (soft matching). Missing elements are simply omitted from the resulting PresentmentCredentialMatch.claims map; the disclosure phase will produce an IssuerSigned only for the elements that were actually matched and confirmed by the user, in line with ISO 18013-5 partial-response semantics. For an mDL, a requested `age_over_NN` element is matched with the age attestation that ISO/IEC 18013-5 §7.2.5 selects, which can have another `NN`. When a DocRequest sets `zkRequired`, a credential is offered only when a ZK system in zkSystemRepository matches its claims.

## Constructors

| | |
|---|---|
| [DeviceRequestProcessor](-device-request-processor.md) | [release]<br>constructor(documentManager: DocumentManager, readerAuthPolicy: [ReaderAuthPolicy](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/index.md), zkSystemRepository: ZkSystemRepository? = null, zkResponsePolicy: [ZkResponsePolicy](../../eu.europa.ec.eudi.iso18013.transfer.zkp/-zk-response-policy/index.md) = ZkResponsePolicy.Strict, wrpRegistrationValidator: [WrpRegistrationValidator](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-validator/index.md)? = null) |

## Functions

| Name | Summary |
|---|---|
| [process](process.md) | [release]<br>open suspend override fun [process](process.md)(request: [Request](../../eu.europa.ec.eudi.iso18013.transfer.response/-request/index.md)): [RequestProcessor.ProcessedRequest](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/index.md)<br>Process the [DeviceRequest](../-device-request/index.md) and return [ProcessedDeviceRequest](../-processed-device-request/index.md) (success) or [RequestProcessor.ProcessedRequest.Failure](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-failure/index.md) (parsing/matching error). |