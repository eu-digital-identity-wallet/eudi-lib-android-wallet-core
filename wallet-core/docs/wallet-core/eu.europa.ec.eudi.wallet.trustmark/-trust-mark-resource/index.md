//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkResource](index.md)

# TrustMarkResource

[release]\
@Serializable

data class [TrustMarkResource](index.md)(val image: [TrustMarkResource.Image](-image/index.md), val text: [TrustMarkResource.Text](-text/index.md))

Data model for the EUDI Wallet Trust Mark Resource as defined in EC TS01 v1.2 (2026-06) — Specification of EUDI Wallet Trust Mark.

This object is fetched from the [TrustMarkInformation.trustMarkResourceURL](../-trust-mark-information/trust-mark-resource-u-r-l.md) and contains the official Trust Mark graphics and localised user information for rendering in the Wallet user interface.

JSON schema: `http://data.europa.eu/eudi/TrustMarkResource.json`

## Constructors

| | |
|---|---|
| [TrustMarkResource](-trust-mark-resource.md) | [release]<br>constructor(image: [TrustMarkResource.Image](-image/index.md), text: [TrustMarkResource.Text](-text/index.md)) |

## Types

| Name | Summary |
|---|---|
| [Image](-image/index.md) | [release]<br>@Serializable<br>data class [Image](-image/index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val url: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html))<br>The Trust Mark image resource. |
| [Text](-text/index.md) | [release]<br>@Serializable<br>data class [Text](-text/index.md)(val name: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val localisations: [Map](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-map/index.html)&lt;[String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)&gt;)<br>The Trust Mark text resource with localised strings. |

## Properties

| Name | Summary |
|---|---|
| [image](image.md) | [release]<br>val [image](image.md): [TrustMarkResource.Image](-image/index.md)<br>The Trust Mark image resource (logo). |
| [text](text.md) | [release]<br>val [text](text.md): [TrustMarkResource.Text](-text/index.md)<br>The Trust Mark text resource with localised strings. |