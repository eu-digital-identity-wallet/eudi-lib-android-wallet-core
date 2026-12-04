//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.model](../index.md)/[MultiLangString](index.md)

# MultiLangString

[release]\
@Serializable

data class [MultiLangString](index.md)(val lang: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val content: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))

A piece of text in one language (TS05 §2.4.5). Use a list of these for multi-language text.

## Constructors

| | |
|---|---|
| [MultiLangString](-multi-lang-string.md) | [release]<br>constructor(lang: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), content: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)) |

## Properties

| Name | Summary |
|---|---|
| [content](content.md) | [release]<br>val [content](content.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the text. |
| [lang](lang.md) | [release]<br>val [lang](lang.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the language code. |