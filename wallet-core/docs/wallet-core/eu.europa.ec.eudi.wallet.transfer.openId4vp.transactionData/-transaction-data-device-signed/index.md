//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[TransactionDataDeviceSigned](index.md)

# TransactionDataDeviceSigned

interface [TransactionDataDeviceSigned](index.md)

A transaction data type that returns its processed transaction data in a data element of its own.

OpenID4VP recommends in Appendix B.2.1 that each transaction data type define a data element — a name space, a data element identifier and a value — to return the processed transaction data in, along with the rules that produce it. A type that does so implements this interface; the elements it returns are added to the `DeviceSigned` structure of an ISO/IEC 18013-5 mdoc presentation, and are therefore covered by mdoc authentication.

The issuer authorizes the name space in the `KeyAuthorizations` of the mdoc. A request whose data element the mdoc is not authorized to return is rejected.

#### Inheritors

| |
|---|
| [QesApprovalTransactionType](../-qes-approval-transaction-type/index.md) |

## Properties

| Name | Summary |
|---|---|
| [nameSpace](name-space.md) | [release]<br>abstract val [nameSpace](name-space.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>The name space the elements of [deviceSignedElements](device-signed-elements.md) belong to. |

## Functions

| Name | Summary |
|---|---|
| [deviceSignedElements](device-signed-elements.md) | [release]<br>abstract fun [deviceSignedElements](device-signed-elements.md)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;*&gt;&gt;): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), DataItem&gt;<br>Calculates the `DeviceSigned` data elements that bind a presentation to [transactionData](device-signed-elements.md). |