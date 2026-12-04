//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql](../index.md)/[ProcessedDcqlRequest](index.md)

# ProcessedDcqlRequest

class [ProcessedDcqlRequest](index.md)(val resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, val msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, multipleByQueryId: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)&gt; = emptyMap(), wrpRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null) : RequestProcessor.ProcessedRequest.Success

Implementation of RequestProcessor.ProcessedRequest.Success for DCQL OpenID4VP flows.

Holds the CredentialQueryResult tree produced by [DcqlRequestProcessor](../-dcql-request-processor/index.md) together with the verifier's Requester and TrustMetadata. [generateResponse](generate-response.md) takes the user's CredentialSelection and emits an [OpenId4VpResponse](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/index.md) containing one VerifiablePresentation per match, grouped by the originating credential query.

#### Parameters

release

| | |
|---|---|
| wrpRegistration | the relying party's registration information resolved for this request, or null when none was available. Exposed uniformly through [RequestProcessor.ProcessedRequest.Success.wrpRegistration](index.md#1637206901%2FProperties%2F-946843593). |

## Constructors

| | |
|---|---|
| [ProcessedDcqlRequest](-processed-dcql-request.md) | [release]<br>constructor(resolvedRequestObject: ResolvedRequestObject, documentManager: DocumentManager, presentmentData: CredentialQueryResult, requester: Requester, trustMetadata: TrustMetadata?, msoMdocNonce: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), readerAuthPolicy: ReaderAuthPolicy, multipleByQueryId: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;QueryId, [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)&gt; = emptyMap(), wrpRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [msoMdocNonce](mso-mdoc-nonce.md) | [release]<br>val [msoMdocNonce](mso-mdoc-nonce.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>nonce used for both MSO mdoc handover binding and JARM encryption. |
| [presentmentData](index.md#1450764160%2FProperties%2F-946843593) | [release]<br>val [presentmentData](index.md#1450764160%2FProperties%2F-946843593): CredentialQueryResult |
| [presentmentSelections](presentment-selections.md) | [release]<br>open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt;<br>The options the user can choose from. For a query with `multiple = false` (the default), each candidate credential becomes its own option; for `multiple = true`, all candidates of the query are grouped into one option. Falls back to the default behaviour when no per-query flags were supplied. |
| [requester](index.md#-1004817785%2FProperties%2F-946843593) | [release]<br>val [requester](index.md#-1004817785%2FProperties%2F-946843593): Requester |
| [resolvedRequestObject](resolved-request-object.md) | [release]<br>val [resolvedRequestObject](resolved-request-object.md): ResolvedRequestObject<br>the parsed OpenID4VP authorization request — used by the SD-JWT VC presentation builder (client id, nonce) and for session transcript derivation in MSO mdoc presentations. |
| [trustMetadata](index.md#-1062869060%2FProperties%2F-946843593) | [release]<br>val [trustMetadata](index.md#-1062869060%2FProperties%2F-946843593): TrustMetadata? |
| [wrpRegistration](index.md#1637206901%2FProperties%2F-946843593) | [release]<br>val [wrpRegistration](index.md#1637206901%2FProperties%2F-946843593): WrpRegistrationInfo? |

## Functions

| Name | Summary |
|---|---|
| [generateResponse](generate-response.md) | [release]<br>open suspend override fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;): ResponseResult<br>Generates an [OpenId4VpResponse](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-response/index.md) with one VerifiablePresentation per selected match.<br>[release]<br>suspend fun [generateResponse](generate-response.md)(selection: CredentialSelection, keyUnlockData: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), KeyUnlockData&gt;, sessionTranscriptProvider: (ResolvedRequestObject) -&gt; [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), sdJwtAudience: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?): ResponseResult<br>Core response builder, parameterized so the DC API channel can inject the `OpenID4VPDCAPIHandover`-based session transcript (via [sessionTranscriptProvider](generate-response.md), which receives resolvedRequestObject) and the SD-JWT VC `aud` ([sdJwtAudience](generate-response.md), `origin:<origin>` for DC API). The default 2-arg override reproduces the HTTP behaviour. |
| [getOrNull](index.md#1268647320%2FFunctions%2F-946843593) | [release]<br>open fun [getOrNull](index.md#1268647320%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success? |
| [getOrThrow](index.md#-927339947%2FFunctions%2F-946843593) | [release]<br>open fun [getOrThrow](index.md#-927339947%2FFunctions%2F-946843593)(): RequestProcessor.ProcessedRequest.Success |
| [withPresentmentData](with-presentment-data.md) | [release]<br>fun [withPresentmentData](with-presentment-data.md)(presentmentData: CredentialQueryResult): [ProcessedDcqlRequest](index.md)<br>Returns a copy of this request with its presentment tree replaced by [presentmentData](with-presentment-data.md), preserving the resolved request, document manager, requester, trust metadata, nonce, per-query `multiple` flags (so the `multiple`-aware [presentmentSelections](presentment-selections.md) logic is kept) and the resolved relying party registration. Useful for narrowing the offered credentials to a previously made selection. |