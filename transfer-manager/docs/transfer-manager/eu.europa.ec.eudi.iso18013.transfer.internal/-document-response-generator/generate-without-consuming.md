//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.internal](../index.md)/[DocumentResponseGenerator](index.md)/[generateWithoutConsuming](generate-without-consuming.md)

# generateWithoutConsuming

[release]\
suspend fun [generateWithoutConsuming](generate-without-consuming.md)(document: IssuedDocument, transcript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), elements: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;NameSpace, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;ElementIdentifier&gt;&gt;? = null, keyUnlockData: KeyUnlockData? = null, deviceNamespaces: DeviceNamespaces = buildDeviceNamespaces {}): [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)

Generate a device response for a given document without consuming the credential. Uses IssuedDocument.findCredential instead of IssuedDocument.consumingCredential, bypassing the eu.europa.ec.eudi.wallet.document.CreateDocumentSettings.CredentialPolicy checks. This is used for ZK proof generation where the credential key is not sent to the verifier and should not count against usage limits.

#### Parameters

release

| | |
|---|---|
| document | the document to generate the response for |
| transcript | the transcript to use for the response |
| elements | the elements to include in the response |
| deviceNamespaces | the data elements to return in the `DeviceSigned` structure, which mdoc authentication covers |
| keyUnlockData | the key unlock data for unlocking the document key if needed |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if the document format is not MsoMdocFormat |
| [IllegalStateException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-state-exception/index.html) | if no credential is found |
| org.multipaz.securearea.KeyLockedException | if the document key is locked and cannot be unlocked |