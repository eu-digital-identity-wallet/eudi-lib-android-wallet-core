//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.isomdoc](../index.md)/[IsoMdocDCAPIRequestProcessor](index.md)/[IsoMdocDCAPIRequestProcessor](-iso-mdoc-d-c-a-p-i-request-processor.md)

# IsoMdocDCAPIRequestProcessor

[release]\
constructor(documentManager: DocumentManager, readerAuthPolicy: ReaderAuthPolicy, privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), zkSystemRepository: ZkSystemRepository?, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict, wrpRegistrationValidator: WrpRegistrationValidator? = null, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null)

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