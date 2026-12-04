//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../index.md)/[ReaderAuthPolicy](../index.md)/[AlwaysRequire](index.md)

# AlwaysRequire

[release]\
data class [AlwaysRequire](index.md)(val readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) : [ReaderAuthPolicy](../index.md)

Always require verified reader authentication. The request is rejected and no document is shared unless the verifier's certificate chain is present and successfully validated against the readerTrustStore.

For an ISO 18013-5 request without `readerAuthAll`, every DocRequest must carry a `readerAuth` whose certificate chain is trusted.

## Constructors

| | |
|---|---|
| [AlwaysRequire](-always-require.md) | [release]<br>constructor(readerTrustStore: [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) |

## Properties

| Name | Summary |
|---|---|
| [readerTrustStore](reader-trust-store.md) | [release]<br>open override val [readerTrustStore](reader-trust-store.md): [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)<br>The trust store used to validate verifier certificate chains. Null only for [DoNotEnforce](../-do-not-enforce/index.md) without a trust source, which performs no trust evaluation. |