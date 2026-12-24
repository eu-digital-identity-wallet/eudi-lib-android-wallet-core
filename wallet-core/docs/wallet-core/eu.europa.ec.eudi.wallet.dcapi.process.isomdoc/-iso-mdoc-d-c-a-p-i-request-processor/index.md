//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.isomdoc](../index.md)/[IsoMdocDCAPIRequestProcessor](index.md)

# IsoMdocDCAPIRequestProcessor

class [IsoMdocDCAPIRequestProcessor](index.md)(documentManager: DocumentManager, readerAuthPolicy: ReaderAuthPolicy, privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), zkSystemRepository: ZkSystemRepository?, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict, wrpRegistrationValidator: WrpRegistrationValidator? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) : RequestProcessor

Processes ISO mdoc requests for the Digital Credential API (DCAPI), following the `org-iso-mdoc` protocol of ISO/IEC TS 18013-7:2025 Annex C.

It delegates to the ISO 18013-5 DeviceRequestProcessor and narrows the result to the document(s) the OS credential picker selected, so the wallet only discloses what the user chose. When the selected documents match no requested document, the result is a RequestProcessor.ProcessedRequest.Failure with a [SelectedDocumentMismatchException](../../eu.europa.ec.eudi.wallet.dcapi/-selected-document-mismatch-exception/index.md) when other documents match, otherwise with a [DCAPIException](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-exception/index.md).

#### Parameters

release

| | |
|---|---|
| documentManager | provides the issued documents to match against the request. |
| readerTrustStore | trust store used to verify the reader's authentication. |
| readerAuthPolicy | how reader authentication results affect document disclosure. |
| privilegedAllowlist | allowlist of privileged callers permitted to set the request origin. |
| zkSystemRepository | optional Zero-Knowledge Proof system repository. |
| wrpRegistrationValidator | validates the relying party registration certificate carried in the request; when null, registration is not validated. |
| logger | optional logger. |

## Constructors

| | |
|---|---|
| [IsoMdocDCAPIRequestProcessor](-iso-mdoc-d-c-a-p-i-request-processor.md) | [release]<br>constructor(documentManager: DocumentManager, readerAuthPolicy: ReaderAuthPolicy, privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), zkSystemRepository: ZkSystemRepository?, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict, wrpRegistrationValidator: WrpRegistrationValidator? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [process](process.md) | [release]<br>open suspend override fun [process](process.md)(request: Request): RequestProcessor.ProcessedRequest |