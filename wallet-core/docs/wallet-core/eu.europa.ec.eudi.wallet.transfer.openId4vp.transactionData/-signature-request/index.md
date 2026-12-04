//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[SignatureRequest](index.md)

# SignatureRequest

@Serializable(with = SignatureRequestSerializer::class)

sealed interface [SignatureRequest](index.md)

One signature requested by [QesRequest](../-qes-request/index.md). The document to sign is either carried in the request, as [WithDocument](-with-document/index.md), or retrieved by the wallet, as [WithDocumentReference](-with-document-reference/index.md).

#### Inheritors

| |
|---|
| [WithDocument](-with-document/index.md) |
| [WithDocumentReference](-with-document-reference/index.md) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |
| [WithDocument](-with-document/index.md) | [release]<br>@Serializable<br>data class [WithDocument](-with-document/index.md)(val signatureQualifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val responseUri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signatureFormat: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val conformanceLevel: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signedEnvelopeProperty: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signedProperties: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;? = null, val referenceUri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val label: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val document: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val documentType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = DOCUMENT_TYPE_ORIGINAL, val circumstantialData: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signAlgo: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val signAlgoParams: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) : [SignatureRequest](index.md)<br>A signature of a document carried in the request. |
| [WithDocumentReference](-with-document-reference/index.md) | [release]<br>@Serializable<br>data class [WithDocumentReference](-with-document-reference/index.md)(val signatureQualifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val responseUri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signatureFormat: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val conformanceLevel: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signedEnvelopeProperty: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signedProperties: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;? = null, val referenceUri: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val label: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val access: [AccessControlMethod](../-access-control-method/index.md)? = null, val href: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val checksum: [Checksum](../-checksum/index.md)? = null, val circumstantialData: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signAlgo: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val signAlgoParams: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) : [SignatureRequest](index.md)<br>A signature of a document the wallet retrieves. |

## Properties

| Name | Summary |
|---|---|
| [circumstantialData](circumstantial-data.md) | [release]<br>abstract val [circumstantialData](circumstantial-data.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>data about the circumstances under which the signature is created |
| [conformanceLevel](conformance-level.md) | [release]<br>abstract val [conformanceLevel](conformance-level.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the conformance level of the signature, for example `AdES-B-B` |
| [label](label.md) | [release]<br>abstract val [label](label.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the name of the document, to designate it in the user's approval |
| [referenceUri](reference-uri.md) | [release]<br>abstract val [referenceUri](reference-uri.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the reference to the signed document, for a detached signature |
| [responseUri](response-uri.md) | [release]<br>abstract val [responseUri](response-uri.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>where the created signature is sent |
| [signAlgo](sign-algo.md) | [release]<br>abstract val [signAlgo](sign-algo.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the object identifier of the signing algorithm |
| [signAlgoParams](sign-algo-params.md) | [release]<br>abstract val [signAlgoParams](sign-algo-params.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the parameters of the signing algorithm |
| [signatureFormat](signature-format.md) | [release]<br>abstract val [signatureFormat](signature-format.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the format of the signature; one of [SIGNATURE_FORMAT_CADES](-companion/-s-i-g-n-a-t-u-r-e_-f-o-r-m-a-t_-c-a-d-e-s.md), [SIGNATURE_FORMAT_XADES](-companion/-s-i-g-n-a-t-u-r-e_-f-o-r-m-a-t_-x-a-d-e-s.md), [SIGNATURE_FORMAT_PADES](-companion/-s-i-g-n-a-t-u-r-e_-f-o-r-m-a-t_-p-a-d-e-s.md) or [SIGNATURE_FORMAT_JADES](-companion/-s-i-g-n-a-t-u-r-e_-f-o-r-m-a-t_-j-a-d-e-s.md) |
| [signatureQualifier](signature-qualifier.md) | [release]<br>abstract val [signatureQualifier](signature-qualifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the kind of signature to create, for example `eu_eidas_qes` |
| [signedEnvelopeProperty](signed-envelope-property.md) | [release]<br>abstract val [signedEnvelopeProperty](signed-envelope-property.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>how the signature relates to the signed document |
| [signedProperties](signed-properties.md) | [release]<br>abstract val [signedProperties](signed-properties.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;?<br>the attributes to be included in the signature |