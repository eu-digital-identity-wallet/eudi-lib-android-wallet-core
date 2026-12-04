//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[IssuerTrustConfigBuilder](index.md)/[requireSignedMetadata](require-signed-metadata.md)

# requireSignedMetadata

[release]\
fun [requireSignedMetadata](require-signed-metadata.md)()

Requires signed issuer metadata for OpenID4VCI operations.

When set, the wallet will only accept signed JWT metadata from credential issuers. The signing certificate chain from the JWT `x5c` header is validated against the configured ETSI trust source using VerificationContext.WalletRelyingPartyAccessCertificate.

Requires an IsChainTrustedForEUDIW trust source (set via [trustSource](trust-source.md)).