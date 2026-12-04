//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[loteSignerTrustAnchors](lote-signer-trust-anchors.md)

# loteSignerTrustAnchors

[release]\
fun [loteSignerTrustAnchors](lote-signer-trust-anchors.md)(vararg certificates: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html))

Sets the trust anchors of the LoTE signers.

A LoTE is trusted only when its signing certificate, the first certificate of its `x5c` header, is one of these certificates or chains to one of them. Not used when [jwtSignatureVerifier](jwt-signature-verifier.md) is set.

#### Parameters

release

| | |
|---|---|
| certificates | the signing certificates of the LoTEs, or the CA certificates that issue them |