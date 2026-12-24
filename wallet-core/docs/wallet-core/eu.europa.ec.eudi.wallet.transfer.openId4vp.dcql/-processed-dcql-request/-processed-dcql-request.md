//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)/[ProcessedDcqlRequest](-processed-dcql-request.md)

# ProcessedDcqlRequest

[release]\
constructor(resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: PresentmentData, requester: Requester, trustMetadata: TrustMetadata?, msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, wrpRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| wrpRegistration | the relying party's registration information resolved for this request, or null when none was available. Exposed uniformly through [RequestProcessor.ProcessedRequest.Success.wrpRegistration](index.md#1637206901%2FProperties%2F-946843593). |

[release]\
constructor(resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: PresentmentData, requester: Requester, trustMetadata: TrustMetadata?, msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, multipleByQueryId: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)&gt;, wrpRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null)

---

### Deprecated

multipleByQueryId is not used: the multiple flag of a query is credentialQuery.multiple of the source of its matches.

#### Replace with

```kotlin
ProcessedDcqlRequest(resolvedRequestObject, documentManager, presentmentData, requester, trustMetadata, msoMdocNonce, readerAuthPolicy, wrpRegistration)
```
---

Creates the request; multipleByQueryId is not used.

#### Parameters

release

| | |
|---|---|
| multipleByQueryId | not used: the `multiple` flag of a query is `credentialQuery.multiple` of the PresentmentCredentialMatchSourceOpenID4VP of its matches. |