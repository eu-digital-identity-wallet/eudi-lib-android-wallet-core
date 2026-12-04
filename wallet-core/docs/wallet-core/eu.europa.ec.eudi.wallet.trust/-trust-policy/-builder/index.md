//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../../index.md)/[TrustPolicy](../index.md)/[Builder](index.md)

# Builder

[release]\
class [Builder](index.md)

DSL builder for constructing a [TrustPolicy](../index.md) with layered override rules.

Resolution order (highest priority first):

1. 
   Per-attestation overrides (added via [forAttestation](for-attestation.md), [forDocType](for-doc-type.md), or [forVct](for-vct.md))
2. 
   Per-context overrides (added via [forContext](for-context.md))
3. 
   Default action (set via [default](default.md), defaults to [Action.ENFORCE](../-action/-e-n-f-o-r-c-e/index.md))

## Constructors

| | |
|---|---|
| [Builder](-builder.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [build](build.md) | [release]<br>fun [build](build.md)(): [TrustPolicy](../index.md)<br>Builds the [TrustPolicy](../index.md) with the configured overrides. |
| [default](default.md) | [release]<br>fun [default](default.md)(action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)<br>Sets the default action when no specific override matches. |
| [forAttestation](for-attestation.md) | [release]<br>fun [forAttestation](for-attestation.md)(identifier: AttestationIdentifier, action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)<br>Adds an override for a specific AttestationIdentifier. |
| [forContext](for-context.md) | [release]<br>fun [forContext](for-context.md)(context: VerificationContext, action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)<br>Adds an override for a specific VerificationContext. |
| [forDocType](for-doc-type.md) | [release]<br>fun [forDocType](for-doc-type.md)(docType: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)<br>Convenience method to add an override for an MDoc document type. |
| [forVct](for-vct.md) | [release]<br>fun [forVct](for-vct.md)(vct: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), action: [TrustPolicy.Action](../-action/index.md)): [TrustPolicy.Builder](index.md)<br>Convenience method to add an override for an SD-JWT VC type. |