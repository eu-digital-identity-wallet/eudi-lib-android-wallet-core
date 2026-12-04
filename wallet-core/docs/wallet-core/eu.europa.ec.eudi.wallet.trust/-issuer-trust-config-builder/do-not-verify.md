//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[IssuerTrustConfigBuilder](index.md)/[doNotVerify](do-not-verify.md)

# doNotVerify

[release]\
fun [doNotVerify](do-not-verify.md)()

Turns issuer trust verification off.

A received credential is then checked only for its integrity (issuer signature, binding to the device key and, for mdoc, the digests and `docType`); the issuer's certificate chain is not verified and signed issuer metadata is not used. The other settings of this builder are ignored.

Not recommended for production: the wallet instance attestation and key attestations can then be sent to a credential issuer that has not been verified.