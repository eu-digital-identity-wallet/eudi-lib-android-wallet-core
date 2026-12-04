//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.internal](../index.md)/[DocumentResponseGenerator](index.md)/[generateDocumentResponseWithoutConsuming](generate-document-response-without-consuming.md)

# generateDocumentResponseWithoutConsuming

[release]\
suspend fun IssuedDocument.[generateDocumentResponseWithoutConsuming](generate-document-response-without-consuming.md)(transcript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), elements: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;NameSpace, [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;ElementIdentifier&gt;&gt;? = null, keyUnlockData: KeyUnlockData? = null): [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html)&lt;[ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)&gt;

Suspend extension wrapping [generateWithoutConsuming](generate-without-consuming.md) in a [Result](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-result/index.html) for safe error handling.