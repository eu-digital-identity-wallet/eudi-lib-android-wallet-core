//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../../index.md)/[DocumentStatusResolver](../index.md)/[Builder](index.md)

# Builder

[release]\
class [Builder](index.md)

Builder for [DocumentStatusResolver](../index.md) It allows to set the parameters for the resolver it builds a [DocumentStatusResolverImpl](../../-document-status-resolver-impl/index.md)

## Constructors

| | |
|---|---|
| [Builder](-builder.md) | [release]<br>constructor() |

## Properties

| Name | Summary |
|---|---|
| [allowedClockSkew](allowed-clock-skew.md) | [release]<br>var [allowedClockSkew](allowed-clock-skew.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)<br>the allowed clock skew for the verification; default is [Duration.ZERO](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/-companion/-z-e-r-o.html) |
| [extractor](extractor.md) | [release]<br>var [extractor](extractor.md): [StatusReferenceExtractor](../../-status-reference-extractor/index.md)<br>an instance of [StatusReferenceExtractor](../../-status-reference-extractor/index.md) to extract the status reference from the document; default is [DefaultStatusReferenceExtractor](../../-default-status-reference-extractor/index.md) |
| [ktorHttpClientFactory](ktor-http-client-factory.md) | [release]<br>var [ktorHttpClientFactory](ktor-http-client-factory.md): () -&gt; HttpClient<br>a factory function to create an HttpClient; default is HttpClient |
| [logger](logger.md) | [release]<br>var [logger](logger.md): [Logger](../../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)?<br>optional logger for logging events |
| [statusListTrustConfig](status-list-trust-config.md) | [release]<br>var [statusListTrustConfig](status-list-trust-config.md): [StatusListTrustConfig](../../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md)?<br>optional ETSI trust configuration for status list token signers |
| [verifyCwtSignature](verify-cwt-signature.md) | [release]<br>var [verifyCwtSignature](verify-cwt-signature.md): VerifyStatusListTokenCwtSignature<br>a function to verify the CWT status list token signature; default is VerifyStatusListTokenCwtSignature.x5c |
| [verifyJwtSignature](verify-jwt-signature.md) | [release]<br>var [verifyJwtSignature](verify-jwt-signature.md): VerifyStatusListTokenJwtSignature<br>a function to verify the JWT status list token signature; default is VerifyStatusListTokenJwtSignature.x5c |

## Functions

| Name | Summary |
|---|---|
| [build](build.md) | [release]<br>fun [build](build.md)(): [DocumentStatusResolver](../index.md)<br>Builds the [DocumentStatusResolver](../index.md) instance |
| [withAllowedClockSkew](with-allowed-clock-skew.md) | [release]<br>fun [withAllowedClockSkew](with-allowed-clock-skew.md)(allowedClockSkew: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)): [DocumentStatusResolver.Builder](index.md)<br>Sets the allowed clock skew for the verification |
| [withExtractor](with-extractor.md) | [release]<br>fun [withExtractor](with-extractor.md)(extractor: [StatusReferenceExtractor](../../-status-reference-extractor/index.md)): [DocumentStatusResolver.Builder](index.md)<br>Sets the instance of [StatusReferenceExtractor](../../-status-reference-extractor/index.md) to extract the status reference from the document |
| [withKtorHttpClientFactory](with-ktor-http-client-factory.md) | [release]<br>fun [withKtorHttpClientFactory](with-ktor-http-client-factory.md)(ktorHttpClientFactory: () -&gt; HttpClient): [DocumentStatusResolver.Builder](index.md)<br>Sets the factory function to create an HttpClient |
| [withLogger](with-logger.md) | [release]<br>fun [withLogger](with-logger.md)(logger: [Logger](../../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)?): [DocumentStatusResolver.Builder](index.md)<br>Sets the logger for logging events |
| [withStatusListTrustConfig](with-status-list-trust-config.md) | [release]<br>fun [withStatusListTrustConfig](with-status-list-trust-config.md)(config: [StatusListTrustConfig](../../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config/index.md)): [DocumentStatusResolver.Builder](index.md)<br>Sets the ETSI trust configuration for status list token signers |
| [withVerifyCwtSignature](with-verify-cwt-signature.md) | [release]<br>fun [withVerifyCwtSignature](with-verify-cwt-signature.md)(verifySignature: VerifyStatusListTokenCwtSignature): [DocumentStatusResolver.Builder](index.md)<br>Sets the function to verify the CWT status list token signature |
| [withVerifyJwtSignature](with-verify-jwt-signature.md) | [release]<br>fun [withVerifyJwtSignature](with-verify-jwt-signature.md)(verifySignature: VerifyStatusListTokenJwtSignature): [DocumentStatusResolver.Builder](index.md)<br>Sets the function to verify the JWT status list token signature |