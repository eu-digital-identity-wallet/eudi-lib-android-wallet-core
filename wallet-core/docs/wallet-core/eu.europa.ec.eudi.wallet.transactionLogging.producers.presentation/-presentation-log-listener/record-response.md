//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogListener](index.md)/[recordResponse](record-response.md)

# recordResponse

[release]\
fun [recordResponse](record-response.md)(response: Response)

Records the presented claims of a dispatched response without deciding the result. A later transfer event marks the entry completed or not completed, so the entry is not finalized here.

A proximity response is recorded only for the request it was generated for, while its session has not ended. A response generated for another session, or after the session ended without a response, is not sent, so it is not recorded.

#### Parameters

release

| | |
|---|---|
| response | the response that was dispatched. |