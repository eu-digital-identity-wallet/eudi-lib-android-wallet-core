//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[relaxCertificateProfiles](relax-certificate-profiles.md)

# relaxCertificateProfiles

[release]\
fun [relaxCertificateProfiles](relax-certificate-profiles.md)()

Relaxes certificate profile checks for all provider types.

When enabled, `endEntityProfile` constraints are stripped from all verification contexts. Use this for DEV/testing environments where certificates may not fully conform to ETSI profile requirements.