//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../../index.md)/[DCAPIResponse](../index.md)/[Companion](index.md)/[invoke](invoke.md)

# invoke

[release]\
operator fun [~~invoke~~](invoke.md)(deviceResponseBytes: DeviceResponseBytes, intent: [Intent](https://developer.android.com/reference/kotlin/android/content/Intent.html), documentIds: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;DocumentId&gt; = emptyList()): [DCAPIResponse](../index.md)

---

### Deprecated

Use IsoMdocDCAPIResponse or OpenId4VpDCAPIResponse.

#### Replace with

```kotlin
IsoMdocDCAPIResponse(deviceResponseBytes, documentIds, intent)
```
---