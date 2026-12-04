//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[QesRequest](index.md)

# QesRequest

[release]\
@Serializable

data class [QesRequest](index.md)(val type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val credentialIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, val hashAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, val signatureRequests: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SignatureRequest](../-signature-request/index.md)&gt;)

Transaction data with which a relying party asks the wallet to have one or more documents signed, as defined by ETSI TS 119 432 clause A.6.4 and CSC data model bindings clause 6.2.1.

Unlike [QesApprovalRequest](../-qes-approval-request/index.md) the documents are carried in the request, and the wallet drives the signature and returns it to the relying party.

## Constructors

| | |
|---|---|
| [QesRequest](-qes-request.md) | [release]<br>constructor(type: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), credentialIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, hashAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;? = null, signatureRequests: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SignatureRequest](../-signature-request/index.md)&gt;) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [credentialIds](credential-ids.md) | [release]<br>@SerialName(value = &quot;credential_ids&quot;)<br>val [credentialIds](credential-ids.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;<br>the DCQL query identifiers of the Credentials that may authorize the signature |
| [hashAlgorithms](hash-algorithms.md) | [release]<br>@SerialName(value = &quot;transaction_data_hashes_alg&quot;)<br>val [hashAlgorithms](hash-algorithms.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;?<br>the hash algorithms the relying party accepts for the transaction data hashes, as IANA names |
| [signatureRequests](signature-requests.md) | [release]<br>@SerialName(value = &quot;signatureRequests&quot;)<br>val [signatureRequests](signature-requests.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[SignatureRequest](../-signature-request/index.md)&gt;<br>the signatures to create, one per document |
| [type](type.md) | [release]<br>@SerialName(value = &quot;type&quot;)<br>val [type](type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the transaction data type, always [TYPE](-companion/-t-y-p-e.md) |