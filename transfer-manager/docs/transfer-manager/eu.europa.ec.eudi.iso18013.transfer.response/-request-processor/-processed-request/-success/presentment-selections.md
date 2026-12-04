//[transfer-manager](../../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../../index.md)/[RequestProcessor](../../index.md)/[ProcessedRequest](../index.md)/[Success](index.md)/[presentmentSelections](presentment-selections.md)

# presentmentSelections

[release]\
open val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;CredentialSelection&gt;

The list of options the user can choose from in the consent UI. Each entry groups the credentials that would be shared if the user picks it; pass the chosen one to [generateResponse](generate-response.md).

The default contains every valid choice that satisfies the request. Subclasses may produce a different list (e.g. a single grouped option). An empty list means the wallet cannot satisfy the request.