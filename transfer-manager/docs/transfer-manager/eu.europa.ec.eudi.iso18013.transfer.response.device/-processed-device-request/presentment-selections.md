//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response.device](../index.md)/[ProcessedDeviceRequest](index.md)/[presentmentSelections](presentment-selections.md)

# presentmentSelections

[release]\
open override val [presentmentSelections](presentment-selections.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;PresentmentSelection&gt;

One choice containing every credential the wallet has for the request. The consent UI shows them on a single screen; the user can select which credentials to share before [generateResponse](generate-response.md) is called.