//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.internal](../index.md)/[DocumentResponseGenerator](index.md)/[generateDocumentResponse](generate-document-response.md)

# generateDocumentResponse

[release]\
suspend fun IssuedDocument.[generateDocumentResponse](generate-document-response.md)(transcript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), elements: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;NameSpace, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;ElementIdentifier&gt;&gt;? = null, keyUnlockData: KeyUnlockData? = null): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)&gt;

Suspend extension wrapping [generate](generate.md) in a [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) for safe error handling.