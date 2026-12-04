//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[Builder](index.md)/[withTransactionDataTypes](with-transaction-data-types.md)

# withTransactionDataTypes

[release]\
fun [withTransactionDataTypes](with-transaction-data-types.md)(transactionDataTypes: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[TransactionDataType](../../-transaction-data-type/index.md)&gt;): [OpenId4VpConfig.Builder](index.md)

Sets the transaction data types that the wallet accepts. Defaults to an empty list, which rejects any request that contains transaction data.

#### Parameters

release

| | |
|---|---|
| transactionDataTypes | list of [TransactionDataType](../../-transaction-data-type/index.md) |

[release]\
fun [withTransactionDataTypes](with-transaction-data-types.md)(vararg transactionDataTypes: [TransactionDataType](../../-transaction-data-type/index.md)): [OpenId4VpConfig.Builder](index.md)

Sets the transaction data types that the wallet accepts. Defaults to an empty list, which rejects any request that contains transaction data.

#### Parameters

release

| | |
|---|---|
| transactionDataTypes | variable argument of [TransactionDataType](../../-transaction-data-type/index.md) |