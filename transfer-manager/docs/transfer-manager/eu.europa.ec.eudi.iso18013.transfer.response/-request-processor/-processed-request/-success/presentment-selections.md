//[transfer-manager](../../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../../index.md)/[RequestProcessor](../../index.md)/[ProcessedRequest](../index.md)/[Success](index.md)/[presentmentSelections](presentment-selections.md)

# presentmentSelections

[release]\
open val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;PresentmentSelection&gt;

The list of choices the user can pick from in the consent UI. Each entry groups the credentials that would be shared if the user picks it; pass the chosen one to [generateResponse](generate-response.md).

The default contains every valid choice that satisfies the request. Subclasses may produce a different list (e.g. a single choice with every match). An empty list means the wallet cannot satisfy the request.

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | for the default, when there are more choices than PresentmentData.getAllSelections allows |