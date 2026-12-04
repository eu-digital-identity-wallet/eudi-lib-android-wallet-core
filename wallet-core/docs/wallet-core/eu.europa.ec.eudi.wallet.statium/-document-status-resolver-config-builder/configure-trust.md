//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.statium](../index.md)/[DocumentStatusResolverConfigBuilder](index.md)/[configureTrust](configure-trust.md)

# configureTrust

[release]\
fun [configureTrust](configure-trust.md)(block: [StatusListTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html))

Configures ETSI trust verification for status list token signers.

When configured, the signer's certificate chain will be evaluated against ETSI trusted lists before accepting the status list token.

#### Parameters

release

| | |
|---|---|
| block | configuration block applied to the [StatusListTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-status-list-trust-config-builder/index.md) |