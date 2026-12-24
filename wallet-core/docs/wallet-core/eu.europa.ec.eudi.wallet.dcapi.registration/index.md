//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.registration](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [DCAPIRegistration](-d-c-a-p-i-registration/index.md) | [release]<br>interface [DCAPIRegistration](-d-c-a-p-i-registration/index.md)<br>Registers and unregisters the wallet's documents with the Digital Credential API (DCAPI). |
| [DefaultDCAPIRegistration](-default-d-c-a-p-i-registration/index.md) | [release]<br>class [DefaultDCAPIRegistration](-default-d-c-a-p-i-registration/index.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), documentManager: DocumentManager, supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, registeredData: [DCAPIRegisteredData](../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-registered-data/index.md), logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO) : [DCAPIRegistration](-d-c-a-p-i-registration/index.md)<br>Default [DCAPIRegistration](-d-c-a-p-i-registration/index.md) that registers the wallet's issued documents with the Digital Credential API (DCAPI), so they can be offered to verifiers. |