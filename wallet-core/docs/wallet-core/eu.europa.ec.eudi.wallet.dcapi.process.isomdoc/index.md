//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.isomdoc](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [IsoMdocDCAPIRequestProcessor](-iso-mdoc-d-c-a-p-i-request-processor/index.md) | [release]<br>class [IsoMdocDCAPIRequestProcessor](-iso-mdoc-d-c-a-p-i-request-processor/index.md)(documentManager: DocumentManager, readerAuthPolicy: ReaderAuthPolicy, privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), zkSystemRepository: ZkSystemRepository?, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict, wrpRegistrationValidator: WrpRegistrationValidator? = null, logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : RequestProcessor<br>Processes ISO mdoc requests for the Digital Credential API (DCAPI), following the `org-iso-mdoc` protocol of ISO/IEC TS 18013-7:2025 Annex C. |
| [ProcessedIsoMdocDCAPIRequest](-processed-iso-mdoc-d-c-a-p-i-request/index.md) | [release]<br>class [ProcessedIsoMdocDCAPIRequest](-processed-iso-mdoc-d-c-a-p-i-request/index.md)(processedDeviceRequest: ProcessedDeviceRequest, providerGetCredentialRequest: [ProviderGetCredentialRequest](https://developer.android.com/reference/kotlin/androidx/credentials/provider/ProviderGetCredentialRequest.html), val origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : RequestProcessor.ProcessedRequest.Success<br>Generates the response for an ISO mdoc Digital Credential API request, following the `org-iso-mdoc` protocol of ISO/IEC TS 18013-7:2025 Annex C. |