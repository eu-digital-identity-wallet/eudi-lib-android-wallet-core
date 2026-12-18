//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[crlSource](crl-source.md)

# crlSource

[release]\
var [crlSource](crl-source.md): CrlSource?

Supplies the CRLs for the revocation checking, for example from a cache, so that they are not downloaded from the distribution points for every validation, or `null` (the default) to let the platform download every CRL. See CrlSource and eu.europa.ec.eudi.iso18013.transfer.readerauth.validateCertificationPath for what happens when a certificate has no supplied CRL.

This applies to the trust stores built from trusted certificates: reader authentication ([configureReaderAuthentication](configure-reader-authentication.md) with `trustedCertificates`) and the registration certificate and status list signers ([configureWrpRegistrationTrust](configure-wrp-registration-trust.md), [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md)). It also applies to the PKIX validation of [configureEtsiTrust](configure-etsi-trust.md), as its `pkixRevocationPolicy` says:

- 
   `CRLOnly` and `SoftFail`: as for the trust stores, with RevocationPolicy.HardFail and RevocationPolicy.SoftFail.
- 
   `CRLPriority` and `OCSPPriority`: the supplied CRLs are added, and what is not found in them is downloaded or asked from OCSP as without a source; with `OCSPPriority`, OCSP is asked first.
- 
   `Disabled`: the source is not called.

It does not apply to a custom ReaderTrustStore or to a trust source that the application builds.

#### See also

| |
|---|
| [configureCrlSource](configure-crl-source.md) |