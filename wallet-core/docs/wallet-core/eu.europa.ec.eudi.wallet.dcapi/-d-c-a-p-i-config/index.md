//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIConfig](index.md)

# DCAPIConfig

[release]\
class [DCAPIConfig](index.md)

Configuration for the Digital Credential API (DCAPI).

## Types

| Name | Summary |
|---|---|
| [Builder](-builder/index.md) | [release]<br>class [Builder](-builder/index.md)<br>Builder for [DCAPIConfig](index.md). |

## Properties

| Name | Summary |
|---|---|
| [enabled](enabled.md) | [release]<br>val [enabled](enabled.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether the DCAPI is enabled, defaults to false. |
| [privilegedAllowlist](privileged-allowlist.md) | [release]<br>val [privilegedAllowlist](privileged-allowlist.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the privileged allowlist for the DCAPI, if not set, a default value will be used, see file in assets/privilegedUserAgents.json |
| [registeredData](registered-data.md) | [release]<br>val [registeredData](registered-data.md): [DCAPIRegisteredData](../-d-c-a-p-i-registered-data/index.md)<br>the data of each document that is registered with Android Credential Manager, defaults to [DCAPIRegisteredData.TYPES_AND_ATTRIBUTES](../-d-c-a-p-i-registered-data/-t-y-p-e-s_-a-n-d_-a-t-t-r-i-b-u-t-e-s/index.md). |
| [supportedProtocols](supported-protocols.md) | [release]<br>val [supportedProtocols](supported-protocols.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[DCAPIProtocol](../-d-c-a-p-i-protocol/index.md)&gt;<br>The Digital Credential API protocols this wallet will process. A request for any protocol that is not listed here is rejected. At least one protocol is required when the DCAPI is [enabled](enabled.md). |