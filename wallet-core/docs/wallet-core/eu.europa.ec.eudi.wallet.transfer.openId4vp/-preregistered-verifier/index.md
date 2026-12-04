//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../index.md)/[PreregisteredVerifier](index.md)

# PreregisteredVerifier

[release]\
data class [PreregisteredVerifier](index.md)(var clientId: [ClientId](../-client-id/index.md), var legalName: [LegalName](../-legal-name/index.md), var verifierApi: [VerifierApi](../-verifier-api/index.md), var jwsAlgorithm: Algorithm = Algorithm.ESP256, var jwkSet: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

Preregistered verifier for the [ClientIdScheme.Preregistered](../-client-id-scheme/-preregistered/index.md) client identifier scheme.

## Constructors

| | |
|---|---|
| [PreregisteredVerifier](-preregistered-verifier.md) | [release]<br>constructor(clientId: [ClientId](../-client-id/index.md), legalName: [LegalName](../-legal-name/index.md), verifierApi: [VerifierApi](../-verifier-api/index.md), jwsAlgorithm: Algorithm = Algorithm.ESP256, jwkSet: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [clientId](client-id.md) | [release]<br>var [clientId](client-id.md): [ClientId](../-client-id/index.md)<br>the client identifier |
| [jwkSet](jwk-set.md) | [release]<br>var [jwkSet](jwk-set.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the verifier's public keys as a JWK Set (JSON), used to verify its signed (JAR) requests, or `null` if the verifier does not send signed requests. Must contain only public keys. |
| [jwsAlgorithm](jws-algorithm.md) | [release]<br>var [jwsAlgorithm](jws-algorithm.md): Algorithm<br>the JWS algorithm. Default is Algorithm.ESP256 |
| [legalName](legal-name.md) | [release]<br>var [legalName](legal-name.md): [LegalName](../-legal-name/index.md)<br>the legal name of the client |
| [verifierApi](verifier-api.md) | [release]<br>var [verifierApi](verifier-api.md): [VerifierApi](../-verifier-api/index.md)<br>the verifier API |