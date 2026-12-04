//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureEtsiTrust](configure-etsi-trust.md)

# configureEtsiTrust

[release]\
fun [configureEtsiTrust](configure-etsi-trust.md)(block: [EtsiTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-etsi-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)

Configure the ETSI LoTE (List of Trusted Entities) trust infrastructure.

This centralizes the trust source configuration so it can be shared across all trust verification areas (issuer trust, status list trust, reader authentication). The core builds the underlying trust pipeline internally from the provided parameters.

When this is configured, [configureIssuerTrust](configure-issuer-trust.md), [configureDocumentStatusResolver](configure-document-status-resolver.md), and [configureReaderTrustStore](configure-reader-trust-store.md) no longer require explicit `trustSource()` and `classifications()` calls — they default to the central ETSI trust source.

Issuer trust and reader authentication use this trust source by default; status list trust is enabled by calling [configureDocumentStatusResolver](configure-document-status-resolver.md).

Example:

```kotlin
configureEtsiTrust {
    loteLocations(SupportedLists(
        pidProviders = Uri("https://trustedlist.../PIDProviders.jwt"),
        wrpacProviders = Uri("https://trustedlist.../WRPACProviders.jwt"),
        wrprcProviders = Uri("https://trustedlist.../WRPRCProviders.jwt"),
    ))
    classifications(AttestationClassifications(
        pids = AttestationIdentifierPredicate.any(setOf(
            AttestationIdentifier.MDoc("eu.europa.ec.eudi.pid.1"),
        )),
    ))
    loteSignerTrustAnchors(loteSignerCertificate)
    // Optional:
    relaxCertificateProfiles()
}
configureIssuerTrust {
    policy { default(TrustPolicy.Action.INFORM) }
}
configureDocumentStatusResolver { }
configureReaderTrustStore()
```

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to the [EtsiTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-etsi-trust-config-builder/index.md) |

#### See also

| |
|---|
| [EtsiTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-etsi-trust-config-builder/index.md) |