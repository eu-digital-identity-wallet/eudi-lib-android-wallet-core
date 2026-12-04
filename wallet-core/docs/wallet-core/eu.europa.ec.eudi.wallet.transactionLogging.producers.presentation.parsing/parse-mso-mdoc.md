//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation.parsing](index.md)/[parseMsoMdoc](parse-mso-mdoc.md)

# parseMsoMdoc

[release]\
fun [parseMsoMdoc](parse-mso-mdoc.md)(rawResponse: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html), sessionTranscript: [ByteArray](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-byte-array/index.html)?): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md)&gt;

Parses an mdoc response into one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per document, with its `docType` and `[namespace, elementIdentifier]` claim paths. Only paths are read, never values.

#### Return

one [ClaimInfo](../eu.europa.ec.eudi.wallet.transactionLogging.model/-claim-info/index.md) per parsed document (paths only).

#### Parameters

release

| | |
|---|---|
| rawResponse | the raw device response bytes. |
| sessionTranscript | the session transcript bytes, or null if not available. |