//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[DocumentDigest](index.md)

# DocumentDigest

[release]\
@Serializable

data class [DocumentDigest](index.md)(val label: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val hash: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val hashType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = HASH_TYPE_DTBSR, val signedProperties: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;? = null, val circumstantialData: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val href: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val checksum: [Checksum](../-checksum/index.md)? = null, val access: [AccessControlMethod](../-access-control-method/index.md)? = null)

The digest of a document to be signed, with the information needed to show the document to the user and, when the document can be retrieved, to check what was retrieved.

## Constructors

| | |
|---|---|
| [DocumentDigest](-document-digest.md) | [release]<br>constructor(label: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, hash: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), hashType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) = HASH_TYPE_DTBSR, signedProperties: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;? = null, circumstantialData: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, href: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, checksum: [Checksum](../-checksum/index.md)? = null, access: [AccessControlMethod](../-access-control-method/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [access](access.md) | [release]<br>@SerialName(value = &quot;access&quot;)<br>val [access](access.md): [AccessControlMethod](../-access-control-method/index.md)?<br>how the document at href is accessed |
| [checksum](checksum.md) | [release]<br>@SerialName(value = &quot;checksum&quot;)<br>val [checksum](checksum.md): [Checksum](../-checksum/index.md)?<br>the digest with which the retrieved document is checked |
| [circumstantialData](circumstantial-data.md) | [release]<br>@SerialName(value = &quot;circumstantialData&quot;)<br>val [circumstantialData](circumstantial-data.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>data about the circumstances under which the signature is created |
| [hash](hash.md) | [release]<br>@SerialName(value = &quot;hash&quot;)<br>val [hash](hash.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the digest of the document, produced with [QesApprovalRequest.hashAlgorithmOid](../-qes-approval-request/hash-algorithm-oid.md) |
| [hashType](hash-type.md) | [release]<br>@SerialName(value = &quot;hashType&quot;)<br>val [hashType](hash-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>what hash was calculated over; one of [HASH_TYPE_SDR](-companion/-h-a-s-h_-t-y-p-e_-s-d-r.md), [HASH_TYPE_DTBSR](-companion/-h-a-s-h_-t-y-p-e_-d-t-b-s-r.md) or [HASH_TYPE_SODR](-companion/-h-a-s-h_-t-y-p-e_-s-o-d-r.md) |
| [href](href.md) | [release]<br>@SerialName(value = &quot;href&quot;)<br>val [href](href.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>where the document can be retrieved from |
| [label](label.md) | [release]<br>@SerialName(value = &quot;label&quot;)<br>val [label](label.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the name of the document, to designate it in the user's approval |
| [signedProperties](signed-properties.md) | [release]<br>@SerialName(value = &quot;signed_props&quot;)<br>val [signedProperties](signed-properties.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Attribute](../-attribute/index.md)&gt;?<br>the attributes to be included in the signature |