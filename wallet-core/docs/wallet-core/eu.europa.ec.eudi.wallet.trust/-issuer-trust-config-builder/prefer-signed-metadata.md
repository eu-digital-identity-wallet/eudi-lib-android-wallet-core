//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[IssuerTrustConfigBuilder](index.md)/[preferSignedMetadata](prefer-signed-metadata.md)

# preferSignedMetadata

[release]\
fun [preferSignedMetadata](prefer-signed-metadata.md)()

Prefers signed issuer metadata for OpenID4VCI operations.

The wallet will prefer signed JWT metadata from credential issuers but will fall back to unsigned metadata if signed metadata is not available. Use this to relax the default [requireSignedMetadata](require-signed-metadata.md) behaviour.

Not recommended for production: the issuer's registration certificate is not validated, even when the issuer returns signed metadata, and the wallet instance attestation and key attestations can be sent to a credential issuer that returns unsigned metadata, without verifying it.

Requires an IsChainTrustedForEUDIW trust source (set via [trustSource](trust-source.md)).