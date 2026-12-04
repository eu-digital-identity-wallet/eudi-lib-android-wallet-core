//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMark](index.md)

# TrustMark

[release]\
data class [TrustMark](index.md)(val information: [TrustMarkInformation](../-trust-mark-information/index.md), val resource: [TrustMarkResource](../-trust-mark-resource/index.md))

Combined Trust Mark data containing both the configuration information and the fetched resource (logo and localised text).

Returned by [TrustMarkManager.getTrustMark](../-trust-mark-manager/get-trust-mark.md) as a single result combining the [TrustMarkInformation](../-trust-mark-information/index.md) (URLs, QR codes) with the [TrustMarkResource](../-trust-mark-resource/index.md) (image and localised text) fetched from the EC-hosted endpoint.

## Constructors

| | |
|---|---|
| [TrustMark](-trust-mark.md) | [release]<br>constructor(information: [TrustMarkInformation](../-trust-mark-information/index.md), resource: [TrustMarkResource](../-trust-mark-resource/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [information](information.md) | [release]<br>val [information](information.md): [TrustMarkInformation](../-trust-mark-information/index.md)<br>The Trust Mark configuration (URLs, optional QR codes). |
| [resource](resource.md) | [release]<br>val [resource](resource.md): [TrustMarkResource](../-trust-mark-resource/index.md)<br>The Trust Mark resource (logo and localised user text). |