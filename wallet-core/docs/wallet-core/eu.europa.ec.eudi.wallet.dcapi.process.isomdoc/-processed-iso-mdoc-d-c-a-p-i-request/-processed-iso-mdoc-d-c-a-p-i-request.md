//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.isomdoc](../index.md)/[ProcessedIsoMdocDCAPIRequest](index.md)/[ProcessedIsoMdocDCAPIRequest](-processed-iso-mdoc-d-c-a-p-i-request.md)

# ProcessedIsoMdocDCAPIRequest

[release]\
constructor(processedDeviceRequest: ProcessedDeviceRequest, providerGetCredentialRequest: [ProviderGetCredentialRequest](https://developer.android.com/reference/kotlin/androidx/credentials/provider/ProviderGetCredentialRequest.html), origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| processedDeviceRequest | the underlying ISO 18013-5 request, which generates the signed device response. |
| providerGetCredentialRequest | the original request, used to read the verifier's encryption key and to build the response intent. |
| origin | the resolved verifier origin. |
| presentmentData | the credentials offered for consent, narrowed to the user's selection. |
| requester | information about the verifier making the request. |
| trustMetadata | trust information about the verifier, when available. |
| logger | optional logger. |