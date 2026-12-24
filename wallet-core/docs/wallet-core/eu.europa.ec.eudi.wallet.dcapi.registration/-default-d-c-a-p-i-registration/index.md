//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.registration](../index.md)/[DefaultDCAPIRegistration](index.md)

# DefaultDCAPIRegistration

[release]\
class [DefaultDCAPIRegistration](index.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), documentManager: DocumentManager, supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, registeredData: [DCAPIRegisteredData](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-registered-data/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO) : [DCAPIRegistration](../-d-c-a-p-i-registration/index.md)

Default [DCAPIRegistration](../-d-c-a-p-i-registration/index.md) that registers the wallet's issued documents with the Digital Credential API (DCAPI), so they can be offered to verifiers.

It collects the issued documents from the DocumentManager and registers them with the system registry. Which document formats are registered depends on supportedProtocols: MSO mdoc is always registered, while SD-JWT VC is registered only when an OpenID4VP protocol is enabled, since it can only be presented over OpenID4VP.

## Constructors

| | |
|---|---|
| [DefaultDCAPIRegistration](-default-d-c-a-p-i-registration.md) | [release]<br>constructor(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), documentManager: DocumentManager, supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, registeredData: [DCAPIRegisteredData](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-registered-data/index.md), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, ioDispatcher: CoroutineDispatcher = Dispatchers.IO) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [registerCredentials](register-credentials.md) | [release]<br>open suspend override fun [registerCredentials](register-credentials.md)()<br>Registers the wallet's currently issued documents with the system registry. |
| [unregisterCredentials](unregister-credentials.md) | [release]<br>open suspend override fun [unregisterCredentials](unregister-credentials.md)()<br>Removes all of the wallet's documents from the system registry. |