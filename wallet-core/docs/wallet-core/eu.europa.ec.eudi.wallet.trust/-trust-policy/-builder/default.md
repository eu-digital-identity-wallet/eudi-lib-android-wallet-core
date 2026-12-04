//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[TrustPolicy](../index.md)/[Builder](index.md)/[default](default.md)

# default

[release]\
fun [default](default.md)(action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)

Sets the default action when no specific override matches.

#### Return

this builder for chaining

#### Parameters

release

| | |
|---|---|
| action | the fallback action (defaults to [Action.ENFORCE](../-action/-e-n-f-o-r-c-e/index.md) if not called) |