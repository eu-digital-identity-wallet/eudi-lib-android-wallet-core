//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIManager](index.md)

# DCAPIManager

[release]\
class [DCAPIManager](index.md)(isoMdocRequestProcessor: RequestProcessor, openId4VpRequestProcessor: RequestProcessor? = null, supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../-d-c-a-p-i-protocol/index.md)&gt;, var logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, var listenersExecutor: [Executor](https://developer.android.com/reference/kotlin/java/util/concurrent/Executor.html)? = null) : TransferEvent.Listenable

Manages requests and responses for the Digital Credential API (DCAPI).

Each incoming request is routed to the processor for its protocol: ISO mdoc requests (ISO/IEC TS 18013-7:2025 Annex C) to isoMdocRequestProcessor, and OpenID4VP requests to openId4VpRequestProcessor when it is configured. A request for a protocol that is not in supportedProtocols is rejected.

## Constructors

| | |
|---|---|
| [DCAPIManager](-d-c-a-p-i-manager.md) | [release]<br>constructor(isoMdocRequestProcessor: RequestProcessor, openId4VpRequestProcessor: RequestProcessor? = null, supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../-d-c-a-p-i-protocol/index.md)&gt;, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, listenersExecutor: [Executor](https://developer.android.com/reference/kotlin/java/util/concurrent/Executor.html)? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [listenersExecutor](listeners-executor.md) | [release]<br>var [listenersExecutor](listeners-executor.md): [Executor](https://developer.android.com/reference/kotlin/java/util/concurrent/Executor.html)?<br>optional executor for running listener callbacks. |
| [logger](logger.md) | [release]<br>var [logger](logger.md): [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)?<br>optional logger for logging events. |

## Functions

| Name | Summary |
|---|---|
| [addTransferEventListener](add-transfer-event-listener.md) | [release]<br>open override fun [addTransferEventListener](add-transfer-event-listener.md)(listener: TransferEvent.Listener): [DCAPIManager](index.md) |
| [removeAllTransferEventListeners](remove-all-transfer-event-listeners.md) | [release]<br>open override fun [removeAllTransferEventListeners](remove-all-transfer-event-listeners.md)(): [DCAPIManager](index.md) |
| [removeTransferEventListener](remove-transfer-event-listener.md) | [release]<br>open override fun [removeTransferEventListener](remove-transfer-event-listener.md)(listener: TransferEvent.Listener): [DCAPIManager](index.md) |
| [resolveRequest](resolve-request.md) | [release]<br>fun [resolveRequest](resolve-request.md)(request: Request) |
| [sendResponse](send-response.md) | [release]<br>fun [sendResponse](send-response.md)(response: Response) |