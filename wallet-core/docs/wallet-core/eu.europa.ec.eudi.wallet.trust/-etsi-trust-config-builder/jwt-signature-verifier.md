//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[jwtSignatureVerifier](jwt-signature-verifier.md)

# jwtSignatureVerifier

[release]\
fun [jwtSignatureVerifier](jwt-signature-verifier.md)(verifier: VerifyJwtSignature)

Sets a custom JWT signature verifier for LoTE JWTs.

When not set, the core uses its built-in LoteJwtVerifier that verifies the LoTE signer against [loteSignerTrustAnchors](lote-signer-trust-anchors.md).

#### Parameters

release

| | |
|---|---|
| verifier | the custom JWT signature verifier |