//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../../index.md)/[ReaderAuthPolicy](../index.md)/[EnforceIfPresent](index.md)/[readerTrustStore](reader-trust-store.md)

# readerTrustStore

[release]\
open override val [readerTrustStore](reader-trust-store.md): [ReaderTrustStore](../../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)

The trust store used to validate verifier certificate chains. Null only for [DoNotEnforce](../-do-not-enforce/index.md) without a trust source, which performs no trust evaluation.