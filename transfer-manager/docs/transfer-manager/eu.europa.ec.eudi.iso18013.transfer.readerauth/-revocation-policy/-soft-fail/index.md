//[transfer-manager](../../../../index.md)/[eu.europa.ec.eudi.iso18013.transfer.readerauth](../../index.md)/[RevocationPolicy](../index.md)/[SoftFail](index.md)

# SoftFail

[release]\
data object [SoftFail](index.md) : [RevocationPolicy](../index.md)

Validation fails if a certificate is revoked, but tolerates CRL unavailability. With a [CrlSource](../../-crl-source/index.md), only a missing CRL of the signer is tolerated; see [validateCertificationPath](../../validate-certification-path.md). Without a source, a revocation check that exceeds the `revocationCheckTimeout` of [ReaderTrustStoreImpl](../../-reader-trust-store-impl/index.md) is tolerated as an unavailable CRL.