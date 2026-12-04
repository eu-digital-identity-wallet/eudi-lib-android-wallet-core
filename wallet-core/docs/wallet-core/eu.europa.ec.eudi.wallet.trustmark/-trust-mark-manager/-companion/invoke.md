//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../../index.md)/[TrustMarkManager](../index.md)/[Companion](index.md)/[invoke](invoke.md)

# invoke

[release]\
operator fun [invoke](invoke.md)(source: [TrustMarkSource](../../-trust-mark-source/index.md), ktorHttpClientFactory: () -&gt; HttpClient = { HttpClient() }, logger: [Logger](../../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null): [TrustMarkManager](../index.md)

Creates a [TrustMarkManager](../index.md) from the given [TrustMarkSource](../../-trust-mark-source/index.md).

#### Return

A [TrustMarkManager](../index.md) instance.

#### Parameters

release

| | |
|---|---|
| source | The trust mark delivery configuration ([TrustMarkSource.Static](../../-trust-mark-source/-static/index.md) or [TrustMarkSource.Dynamic](../../-trust-mark-source/-dynamic/index.md)). |
| ktorHttpClientFactory | A factory for creating HttpClient instances used to fetch the [TrustMarkResource](../../-trust-mark-resource/index.md). Defaults to a plain HttpClient. |
| logger | Optional logger for diagnostic output. |