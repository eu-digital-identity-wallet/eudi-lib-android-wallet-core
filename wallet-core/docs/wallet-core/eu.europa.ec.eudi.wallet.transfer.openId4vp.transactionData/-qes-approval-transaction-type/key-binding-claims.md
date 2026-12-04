//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[QesApprovalTransactionType](index.md)/[keyBindingClaims](key-binding-claims.md)

# keyBindingClaims

[release]\
open override fun [keyBindingClaims](key-binding-claims.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), JsonElement&gt;

Calculates the `qesApproval` that binds the presentation to the approved transaction data, as defined by CSC Data Model Bindings clause 7.2.1.2.

The digest is calculated over the transaction data string as it was received, which for an SD-JWT VC is not base64url decoded first, with the algorithm the request names in `hashAlgorithmOID`, and is encoded with base64 as CSC Data Model clause 5.2 requires.

`transaction_data_hashes` covers the same string but takes its algorithm from `transaction_data_hashes_alg` and encodes with base64url, so the two are the same digest only when the request names the same algorithm in both.

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | when [transactionData](key-binding-claims.md) holds more than one approval, which a single `qesApproval` cannot represent, or names a hash algorithm the wallet cannot use |