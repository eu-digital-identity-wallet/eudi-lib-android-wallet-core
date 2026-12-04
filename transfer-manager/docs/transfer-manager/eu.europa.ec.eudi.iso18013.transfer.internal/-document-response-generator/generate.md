//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.internal](../index.md)/[DocumentResponseGenerator](index.md)/[generate](generate.md)

# generate

[release]\
suspend fun [generate](generate.md)(document: IssuedDocument, transcript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), elements: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;NameSpace, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;ElementIdentifier&gt;&gt;? = null, keyUnlockData: KeyUnlockData? = null, deviceNamespaces: DeviceNamespaces = buildDeviceNamespaces {}): [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)

Generate a device response for a given document, consuming the credential according to the document's eu.europa.ec.eudi.wallet.document.CreateDocumentSettings.CredentialPolicy.

Document must be in MsoMdocFormat and not have an invalidated key.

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
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if the document format is not MsoMdocFormat, the document key is invalidated, |
| org.multipaz.securearea.KeyLockedException | if the document key is locked and cannot be unlocked |