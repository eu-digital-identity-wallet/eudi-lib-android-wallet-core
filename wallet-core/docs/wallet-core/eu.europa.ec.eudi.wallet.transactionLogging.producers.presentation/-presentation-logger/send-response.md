//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogger](index.md)/[sendResponse](send-response.md)

# sendResponse

[release]\
open override fun [sendResponse](send-response.md)(response: Response)

Sends a response and logs the outcome. On a send failure it logs the failure and re-throws.

#### Parameters

release

| | |
|---|---|
| response | the response to send. |

#### Throws

| | |
|---|---|
| [Exception](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-exception/index.html) | if sending the response fails. |