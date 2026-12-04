//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[revocationPolicy](revocation-policy.md)

# revocationPolicy

[release]\
var [revocationPolicy](revocation-policy.md): RevocationPolicy

The certificate revocation checking policy used during reader authentication trust path validation.

This applies only when the ReaderTrustStore is built from static trusted certificates (via [configureReaderTrustStore](configure-reader-trust-store.md) with certificate lists or raw resources). ETSI/LoTE-based trust stores handle revocation internally via [configureEtsiTrust](configure-etsi-trust.md) with `pkixRevocationPolicy(...)`.

Set this through the `revocationPolicy` parameter of the certificate-based [configureReaderTrustStore](configure-reader-trust-store.md) overloads.

The available policies are:

- 
   RevocationPolicy.NoCheck: No revocation checking is performed.
- 
   RevocationPolicy.HardFail: Validation fails if a certificate is revoked **or** if the CRL/OCSP responder cannot be reached (default).
- 
   RevocationPolicy.SoftFail: Validation fails if a certificate is revoked, but tolerates CRL/OCSP unavailability.

The default is RevocationPolicy.HardFail.

#### See also

| |
|---|
| RevocationPolicy |
| [configureReaderTrustStore](configure-reader-trust-store.md) |