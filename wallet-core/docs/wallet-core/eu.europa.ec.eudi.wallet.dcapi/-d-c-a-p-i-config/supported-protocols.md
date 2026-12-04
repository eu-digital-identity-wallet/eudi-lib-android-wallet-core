//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi](../index.md)/[DCAPIConfig](index.md)/[supportedProtocols](supported-protocols.md)

# supportedProtocols

[release]\
val [supportedProtocols](supported-protocols.md): [Set](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-set/index.html)&lt;[DCAPIProtocol](../-d-c-a-p-i-protocol/index.md)&gt;

The Digital Credential API protocols this wallet will process. A request for any protocol that is not listed here is rejected. At least one protocol is required when the DCAPI is [enabled](enabled.md).