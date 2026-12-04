//[transfer-manager](../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.response](../index.md)/[ReaderAuthPolicy](index.md)

# ReaderAuthPolicy

sealed interface [ReaderAuthPolicy](index.md)

Policy for how reader authentication results are enforced during response generation.

Each enforcing variant carries its own [ReaderTrustStore](../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md) so that enforcement intent and enforcement means are always bundled together. This prevents misconfiguration where a policy is set without a trust store, or vice versa.

#### Inheritors

| |
|---|
| [DoNotEnforce](-do-not-enforce/index.md) |
| [EnforceIfPresent](-enforce-if-present/index.md) |
| [AlwaysRequire](-always-require/index.md) |

## Types

| Name | Summary |
|---|---|
| [AlwaysRequire](-always-require/index.md) | [release]<br>data class [AlwaysRequire](-always-require/index.md)(val readerTrustStore: [ReaderTrustStore](../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) : [ReaderAuthPolicy](index.md)<br>Always require verified reader authentication. The request is rejected and no document is shared unless the verifier's certificate chain is present and successfully validated against the readerTrustStore. |
| [DoNotEnforce](-do-not-enforce/index.md) | [release]<br>data class [DoNotEnforce](-do-not-enforce/index.md)(val readerTrustStore: [ReaderTrustStore](../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)? = null) : [ReaderAuthPolicy](index.md)<br>Do not enforce reader authentication results. Documents are always included in the response regardless of trust status. |
| [EnforceIfPresent](-enforce-if-present/index.md) | [release]<br>data class [EnforceIfPresent](-enforce-if-present/index.md)(val readerTrustStore: [ReaderTrustStore](../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)) : [ReaderAuthPolicy](index.md)<br>Enforce reader authentication when present. The request is rejected and no document is shared when reader authentication is present but not trusted against the readerTrustStore. Requests with no certificate chain (e.g. unsigned OpenID4VP requests) are still allowed through. |

## Properties

| Name | Summary |
|---|---|
| [readerTrustStore](reader-trust-store.md) | [release]<br>open val [readerTrustStore](reader-trust-store.md): [ReaderTrustStore](../../eu.europa.ec.eudi.iso18013.transfer.readerauth/-reader-trust-store/index.md)?<br>The trust store used to validate verifier certificate chains. Null only for [DoNotEnforce](-do-not-enforce/index.md) without a trust source, which performs no trust evaluation. |