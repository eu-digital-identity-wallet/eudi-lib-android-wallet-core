//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp.transactionData](../index.md)/[RawTransactionType](index.md)

# RawTransactionType

class [RawTransactionType](index.md)(identifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) : TransactionType&lt;JsonObject&gt; 

A transaction data type whose contents are read as plain JSON. Only the members that OpenID4VP itself defines are checked; the rest is presented as it was received.

#### Parameters

release

| | |
|---|---|
| identifier | the transaction data type identifier |

## Constructors

| | |
|---|---|
| [RawTransactionType](-raw-transaction-type.md) | [release]<br>constructor(identifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [delegates](index.md#-2074733972%2FProperties%2F-946843593) | [release]<br>open val [delegates](index.md#-2074733972%2FProperties%2F-946843593): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [displayName](index.md#-1213330131%2FProperties%2F-946843593) | [release]<br>val [displayName](index.md#-1213330131%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [identifier](index.md#-209428393%2FProperties%2F-946843593) | [release]<br>val [identifier](index.md#-209428393%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [iso18013RequestInfoIdentifier](index.md#125849370%2FProperties%2F-946843593) | [release]<br>val [iso18013RequestInfoIdentifier](index.md#125849370%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [kbJwtResponseClaimName](index.md#-76403318%2FProperties%2F-946843593) | [release]<br>val [kbJwtResponseClaimName](index.md#-76403318%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [openId4VpMdocResponseNamespace](index.md#2047068122%2FProperties%2F-946843593) | [release]<br>val [openId4VpMdocResponseNamespace](index.md#2047068122%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [requiresUserAcceptance](index.md#769004176%2FProperties%2F-946843593) | [release]<br>open val [requiresUserAcceptance](index.md#769004176%2FProperties%2F-946843593): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |

## Functions

| Name | Summary |
|---|---|
| [checkPresentationAllowed](index.md#2338639%2FFunctions%2F-946843593) | [release]<br>fun [checkPresentationAllowed](index.md#2338639%2FFunctions%2F-946843593)(userInput: TransactionUserInput?) |
| [generateMdocResponseElements](index.md#1189456603%2FFunctions%2F-946843593) | [release]<br>open suspend fun [generateMdocResponseElements](index.md#1189456603%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, credential: Credential, userInput: TransactionUserInput?, docRequestId: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)?): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), DataItem&gt; |
| [generateSdJwtDelegation](index.md#285321260%2FFunctions%2F-946843593) | [release]<br>open suspend fun [generateSdJwtDelegation](index.md#285321260%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, credential: Credential, userInput: TransactionUserInput?): SdJwtDelegation? |
| [generateSdJwtResponseClaims](index.md#-694081662%2FFunctions%2F-946843593) | [release]<br>open suspend fun [generateSdJwtResponseClaims](index.md#-694081662%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, credential: Credential, userInput: TransactionUserInput?, docRequestId: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)?): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), JsonElement&gt; |
| [getMdocResponseNamespace](index.md#863176410%2FFunctions%2F-946843593) | [release]<br>fun [getMdocResponseNamespace](index.md#863176410%2FFunctions%2F-946843593)(protocol: TransactionProtocol): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [isApplicable](index.md#404495964%2FFunctions%2F-946843593) | [release]<br>open suspend fun [isApplicable](index.md#404495964%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, credential: Credential): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [isPresentationAllowed](index.md#-1800568941%2FFunctions%2F-946843593) | [release]<br>fun [isPresentationAllowed](index.md#-1800568941%2FFunctions%2F-946843593)(userInput: TransactionUserInput?): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [isUserInputAccepted](index.md#1454749739%2FFunctions%2F-946843593) | [release]<br>open fun [isUserInputAccepted](index.md#1454749739%2FFunctions%2F-946843593)(userInput: TransactionUserInput?): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) |
| [parseCbor](index.md#-1050597936%2FFunctions%2F-946843593) | [release]<br>open fun [parseCbor](index.md#-1050597936%2FFunctions%2F-946843593)(serialized: DataItem): TransactionData&lt;JsonObject&gt; |
| [parseIso18013Request](index.md#-83277739%2FFunctions%2F-946843593) | [release]<br>open fun [parseIso18013Request](index.md#-83277739%2FFunctions%2F-946843593)(dataItem: DataItem): JsonObject |
| [parseJson](parse-json.md) | [release]<br>open override fun [parseJson](parse-json.md)(serialized: ByteString): TransactionData&lt;JsonObject&gt; |
| [parseOpenId4VpRequest](parse-open-id4-vp-request.md) | [release]<br>open override fun [parseOpenId4VpRequest](parse-open-id4-vp-request.md)(jsonString: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)): JsonObject |
| [serializeIso18013Request](index.md#171709476%2FFunctions%2F-946843593) | [release]<br>open fun [serializeIso18013Request](index.md#171709476%2FFunctions%2F-946843593)(payload: JsonObject): DataItem |
| [serializeOpenId4VpRequest](index.md#322814442%2FFunctions%2F-946843593) | [release]<br>open fun [serializeOpenId4VpRequest](index.md#322814442%2FFunctions%2F-946843593)(payload: JsonObject, credentialIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;, hashAlgorithms: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;Algorithm&gt;?): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html) |
| [validateTransactionRequest](index.md#1694047345%2FFunctions%2F-946843593) | [release]<br>open suspend fun [validateTransactionRequest](index.md#1694047345%2FFunctions%2F-946843593)(items: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;JsonObject&gt;&gt;): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;JsonObject&gt;&gt; |
| [verifyMdocResponse](index.md#-971536675%2FFunctions%2F-946843593) | [release]<br>open suspend fun [verifyMdocResponse](index.md#-971536675%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, responseElements: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), DataItem&gt;) |
| [verifySdJwtDelegation](index.md#-1150532115%2FFunctions%2F-946843593) | [release]<br>open suspend fun [verifySdJwtDelegation](index.md#-1150532115%2FFunctions%2F-946843593)(transactionData: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;TransactionData&lt;JsonObject&gt;&gt;, delegation: VerifiedDelegatedSdJwt) |
| [verifySdJwtResponse](index.md#-2059265302%2FFunctions%2F-946843593) | [release]<br>open suspend fun [verifySdJwtResponse](index.md#-2059265302%2FFunctions%2F-946843593)(transactionData: TransactionData&lt;JsonObject&gt;, responseClaims: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), JsonElement&gt;) |