//[wallet-core](../../../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../../../index.md)/[OpenId4VciManager](../../index.md)/[Config](../index.md)/[Builder](index.md)/[withSupportedProofTypes](with-supported-proof-types.md)

# withSupportedProofTypes

[release]\
fun [~~withSupportedProofTypes~~](with-supported-proof-types.md)(proofTypes: [OpenId4VciManager.SupportedProofTypes](../../-supported-proof-types/index.md)): [OpenId4VciManager.Config.Builder](index.md)

---

### Deprecated

Use withIssuanceProofProfile instead

#### Replace with

```kotlin
withIssuanceProofProfile(proofTypes.toIssuanceProofProfile())
```
---

Sets the supported proof types and their signing algorithms.

#### Return

This builder instance for method chaining

#### Parameters

release

| | |
|---|---|
| proofTypes | The supported proof types configuration |