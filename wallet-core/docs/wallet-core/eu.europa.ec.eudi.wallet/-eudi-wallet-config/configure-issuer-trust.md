//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureIssuerTrust](configure-issuer-trust.md)

# configureIssuerTrust

[release]\
fun [configureIssuerTrust](configure-issuer-trust.md)(block: [IssuerTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-issuer-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)

Configure issuer trust verification for credentials issued via OpenID4VCI. Trust verification occurs after issuance, before storage.

Issuer trust is verified by default. Without this call, the trust source and classifications of [configureEtsiTrust](configure-etsi-trust.md) are used with the `TrustPolicy.Action.ENFORCE` policy, and building the wallet fails when no trust source is available. Call `doNotVerify()` to turn verification off.

When [configureEtsiTrust](configure-etsi-trust.md) is also called, `trustSource()` and `classifications()` are optional — they default to the centrally configured ETSI trust source. Explicit calls override the defaults.

Example with [configureEtsiTrust](configure-etsi-trust.md) (trust source inherited):

```kotlin
configureIssuerTrust {
    policy {
        default(TrustPolicy.Action.ENFORCE)
    }
    // requireSignedMetadata() is the default — verifies signed issuer metadata JWTs
    // ignoreSignedMetadata() to skip metadata signature checks
}
```

Example with explicit trust source:

```kotlin
configureIssuerTrust {
    trustSource(myComposeChainTrust)
    classifications(myClassifications)
    policy {
        default(TrustPolicy.Action.INFORM)
        forContext(VerificationContext.PID, TrustPolicy.Action.ENFORCE)
    }
}
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to the [IssuerTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-issuer-trust-config-builder/index.md) |

#### See also

| |
|---|
| [IssuerTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-issuer-trust-config-builder/index.md) |
| [configureEtsiTrust](configure-etsi-trust.md) |