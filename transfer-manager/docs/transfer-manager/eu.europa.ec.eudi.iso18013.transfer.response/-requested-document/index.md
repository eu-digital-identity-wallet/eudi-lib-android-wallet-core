//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../index.md)/[RequestedDocument](index.md)

# RequestedDocument

[release]\
data class [RequestedDocument](index.md)(val docType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val nameSpaces: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;&gt; = emptyMap())

A document requested in a device request, used by the validator to determine whether the request asks for more than the relying party registered.

## Constructors

| | |
|---|---|
| [RequestedDocument](-requested-document.md) | [release]<br>constructor(docType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), nameSpaces: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;&gt; = emptyMap()) |

## Properties

| Name | Summary |
|---|---|
| [docType](doc-type.md) | [release]<br>val [docType](doc-type.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the requested document type |
| [nameSpaces](name-spaces.md) | [release]<br>val [nameSpaces](name-spaces.md): [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;&gt;<br>the requested data element identifiers, per namespace |