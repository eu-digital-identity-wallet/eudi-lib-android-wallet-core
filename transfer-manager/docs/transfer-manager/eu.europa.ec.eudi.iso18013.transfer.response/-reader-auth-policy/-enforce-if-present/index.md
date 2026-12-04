//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../index.md)/[ReaderAuthPolicy](../index.md)/[EnforceIfPresent](index.md)

# EnforceIfPresent

[release]\
data class [EnforceIfPresent](index.md)(val readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) : [ReaderAuthPolicy](../index.md)

Enforce reader authentication when present. The request is rejected and no document is shared when reader authentication is present but not trusted against the readerTrustStore. Requests with no certificate chain (e.g. unsigned OpenID4VP requests) are still allowed through.

For an ISO 18013-5 request with `readerAuthAll`, one trusted `readerAuthAll` signature is enough. Without `readerAuthAll`, the `readerAuth` of every DocRequest is checked, and the request is rejected when a signer is not trusted. A request in which only some DocRequests are signed is allowed through, but its requester is not reported as trusted.

## Constructors

| | |
|---|---|
| [EnforceIfPresent](-enforce-if-present.md) | [release]<br>constructor(readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [readerTrustStore](reader-trust-store.md) | [release]<br>open override val [readerTrustStore](reader-trust-store.md): [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)<br>The trust store used to validate verifier certificate chains. Null only for [DoNotEnforce](../-do-not-enforce/index.md) without a trust source, which performs no trust evaluation. |