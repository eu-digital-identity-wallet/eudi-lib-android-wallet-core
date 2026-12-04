//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation](../index.md)/[PresentationLogger](index.md)/[stopProximityPresentation](stop-proximity-presentation.md)

# stopProximityPresentation

[release]\
open override fun [stopProximityPresentation](stop-proximity-presentation.md)(flags: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html) = SEND_SESSION_TERMINATION_MESSAGE)

Stops the proximity presentation and finalizes logging via [PresentationLogListener.logStopped](../-presentation-log-listener/log-stopped.md).

#### Parameters

release

| | |
|---|---|
| flags | passed to the delegate to control stopping. |