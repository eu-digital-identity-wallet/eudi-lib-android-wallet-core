//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[IssuerTrustConfigBuilder](index.md)/[ignoreSignedMetadata](ignore-signed-metadata.md)

# ignoreSignedMetadata

[release]\
fun [ignoreSignedMetadata](ignore-signed-metadata.md)()

Disables signed issuer metadata verification.

When set, the wallet will ignore signed metadata and use only unsigned metadata. Use this to explicitly opt out of the default [requireSignedMetadata](require-signed-metadata.md) behaviour.

Not recommended for production: the wallet instance attestation and key attestations can then be sent to a credential issuer that has not been verified.