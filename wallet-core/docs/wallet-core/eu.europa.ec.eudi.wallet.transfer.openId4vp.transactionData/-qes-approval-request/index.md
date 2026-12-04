//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[QesApprovalRequest](index.md)

# QesApprovalRequest

[release]\
@Serializable

data class [QesApprovalRequest](index.md)(val type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val credentialIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, val hashAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val locations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val credentialId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val signatureQualifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val numSignatures: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), val documentDigests: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DocumentDigest](../-document-digest/index.md)&gt;, val hashAlgorithmOid: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

Transaction data with which a relying party asks the user to approve a signature it has already prepared, as defined by ETSI TS 119 432 clause B.6.2 and CSC Data Model clause 10.1.

The documents themselves are not carried; the relying party sends their digests in documentDigests and the signature is created by the trust service provider that holds the signing credential.

## Constructors

| | |
|---|---|
| [QesApprovalRequest](-qes-approval-request.md) | [release]<br>constructor(type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), credentialIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, hashAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, locations: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, credentialId: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, signatureQualifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, numSignatures: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), documentDigests: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DocumentDigest](../-document-digest/index.md)&gt;, hashAlgorithmOid: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [credentialId](credential-id.md) | [release]<br>@SerialName(value = &quot;credentialID&quot;)<br>val [credentialId](credential-id.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the identifier of the signing credential to use |
| [credentialIds](credential-ids.md) | [release]<br>@SerialName(value = &quot;credential_ids&quot;)<br>val [credentialIds](credential-ids.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>the DCQL query identifiers of the Credentials that may authorize the signature |
| [documentDigests](document-digests.md) | [release]<br>@SerialName(value = &quot;documentDigests&quot;)<br>val [documentDigests](document-digests.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DocumentDigest](../-document-digest/index.md)&gt;<br>the digests of the documents to be signed |
| [hashAlgorithmOid](hash-algorithm-oid.md) | [release]<br>@SerialName(value = &quot;hashAlgorithmOID&quot;)<br>val [hashAlgorithmOid](hash-algorithm-oid.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the object identifier of the algorithm that produced [DocumentDigest.hash](../-document-digest/hash.md) |
| [hashAlgorithms](hash-algorithms.md) | [release]<br>@SerialName(value = &quot;transaction_data_hashes_alg&quot;)<br>val [hashAlgorithms](hash-algorithms.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;?<br>the hash algorithms the relying party accepts for the transaction data hashes, as IANA names |
| [locations](locations.md) | [release]<br>@SerialName(value = &quot;locations&quot;)<br>val [locations](locations.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;?<br>the identifiers of the trust service providers the request is addressed to |
| [numSignatures](num-signatures.md) | [release]<br>@SerialName(value = &quot;numSignatures&quot;)<br>val [numSignatures](num-signatures.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>the number of signatures to create with the user's authorization |
| [signatureQualifier](signature-qualifier.md) | [release]<br>@SerialName(value = &quot;signatureQualifier&quot;)<br>val [signatureQualifier](signature-qualifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the kind of signature to create, for example `eu_eidas_qes` |
| [type](type.md) | [release]<br>@SerialName(value = &quot;type&quot;)<br>val [type](type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the transaction data type, always [TYPE](-companion/-t-y-p-e.md) |