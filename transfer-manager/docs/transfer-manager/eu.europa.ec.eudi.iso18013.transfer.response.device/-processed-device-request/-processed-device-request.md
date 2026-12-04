//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response.device](../index.md)/[ProcessedDeviceRequest](index.md)/[ProcessedDeviceRequest](-processed-device-request.md)

# ProcessedDeviceRequest

[release]\
constructor(documentManager: DocumentManager, sessionTranscript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, readerAuthPolicy: [ReaderAuthPolicy](../../eu.europa.ec.eudi.iso18013.transfer.response/-reader-auth-policy/index.md), readerAuthFailed: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html), zkSystemRepository: ZkSystemRepository? = null, zkResponsePolicy: [ZkResponsePolicy](../../eu.europa.ec.eudi.iso18013.transfer.zkp/-zk-response-policy/index.md) = ZkResponsePolicy.Strict, wrpRegistration: [WrpRegistrationInfo](../../eu.europa.ec.eudi.iso18013.transfer.response/-wrp-registration-info/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| wrpRegistration | the resolved relying party registration information; null when no registration validator is configured. Exposed through [Success.wrpRegistration](../../eu.europa.ec.eudi.iso18013.transfer.response/-request-processor/-processed-request/-success/wrp-registration.md). |