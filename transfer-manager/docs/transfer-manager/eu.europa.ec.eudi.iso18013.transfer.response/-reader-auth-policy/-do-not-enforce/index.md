//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../index.md)/[ReaderAuthPolicy](../index.md)/[DoNotEnforce](index.md)

# DoNotEnforce

[release]\
data class [DoNotEnforce](index.md)(val readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)? = null) : [ReaderAuthPolicy](../index.md)

Do not enforce reader authentication results. Documents are always included in the response regardless of trust status.

Trust evaluation may still be performed (e.g. for OpenID4VP signed requests) when a readerTrustStore is provided, but the result never gates document disclosure. Signed OpenID4VP requests are rejected without a trusted certificate chain; outside the DC API, OpenID4VP 1.0 clause 5.9.3 requires this for `x509_san_dns` and `x509_hash`. Without a readerTrustStore no reader is trusted, so the registration certificate of an ISO 18013-5 request is not bound to the requester.

## Constructors

| | |
|---|---|
| [DoNotEnforce](-do-not-enforce.md) | [release]<br>constructor(readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)? = null) |

## Properties

| Name | Summary |
|---|---|
| [readerTrustStore](reader-trust-store.md) | [release]<br>open override val [readerTrustStore](reader-trust-store.md): [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)?<br>The trust store used to validate verifier certificate chains. Null only for [DoNotEnforce](index.md) without a trust source, which performs no trust evaluation. |