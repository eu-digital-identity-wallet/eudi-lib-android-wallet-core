//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[QesApprovalTransactionType](index.md)/[deviceSignedElements](device-signed-elements.md)

# deviceSignedElements

[release]\
open override fun [deviceSignedElements](device-signed-elements.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), DataItem&gt;

Calculates the `qesApproval` that binds an ISO/IEC 18013-5 mdoc presentation to the approved transaction data, as defined by CSC Data Model Bindings clause 7.2.1.1.

The digest is calculated over the base64url decoded transaction data, always with SHA-256, and is returned as the digest itself, not base64 encoded. The key of the returned map is the data element identifier, within the name space QES_APPROVAL_NAMESPACE.

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when [transactionData](device-signed-elements.md) holds more than one approval, which a single `qesApproval` cannot represent |