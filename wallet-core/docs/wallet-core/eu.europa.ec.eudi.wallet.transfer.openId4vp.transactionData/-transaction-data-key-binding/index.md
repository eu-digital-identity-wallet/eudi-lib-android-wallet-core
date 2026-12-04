//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[TransactionDataKeyBinding](index.md)

# TransactionDataKeyBinding

interface [TransactionDataKeyBinding](index.md)

A transaction data type that returns its processed transaction data in a claim of its own.

OpenID4VP recommends in Appendix B.3.3 that each transaction data type define a top-level claim of the Key Binding JWT to return the processed transaction data in, along with the rules that produce it. A type that does so implements this interface; the claims it returns are added to the Key Binding JWT beside the `transaction_data_hashes` of the profile in Appendix B.3.3.1, which the wallet always sends.

A type that does not implement this interface is bound by that profile alone.

#### Inheritors

| |
|---|
| [QesApprovalTransactionType](../-qes-approval-transaction-type/index.md) |

## Functions

| Name | Summary |
|---|---|
| [keyBindingClaims](key-binding-claims.md) | [release]<br>abstract fun [keyBindingClaims](key-binding-claims.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), JsonElement&gt;<br>Calculates the Key Binding JWT claims that bind a presentation to [transactionData](key-binding-claims.md). |