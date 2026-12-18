//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)/[pkixRevocationPolicy](pkix-revocation-policy.md)

# pkixRevocationPolicy

[release]\
fun [pkixRevocationPolicy](pkix-revocation-policy.md)(policy: [PkixRevocationPolicy](../-pkix-revocation-policy/index.md))

Sets the PKIX revocation checking policy for certificate chain validation.

Controls how CRL and OCSP revocation data is fetched and validated during ETSI LoTE trust anchor provisioning. It applies too when a LoTE signer chains to a CA certificate passed to [loteSignerTrustAnchors](lote-signer-trust-anchors.md).

**IMPORTANT**: The platform uses an `http://` CRL or OCSP endpoint only if the app's network security configuration permits cleartext traffic to its host; for apps that target Android 9 (API level 28) or higher, it is not permitted by default.

Available policies:

- 
   [PkixRevocationPolicy.Disabled](../-pkix-revocation-policy/-disabled/index.md) - No revocation checking
- 
   [PkixRevocationPolicy.SoftFail](../-pkix-revocation-policy/-soft-fail/index.md) - CRL only, no OCSP, tolerate network errors
- 
   [PkixRevocationPolicy.CRLPriority](../-pkix-revocation-policy/-c-r-l-priority/index.md) - CRL→OCSP fallback (default)
- 
   [PkixRevocationPolicy.CRLOnly](../-pkix-revocation-policy/-c-r-l-only/index.md) - CRL only, no OCSP
- 
   [PkixRevocationPolicy.OCSPPriority](../-pkix-revocation-policy/-o-c-s-p-priority/index.md) - OCSP→CRL fallback (Java default)

#### Parameters

release

| | |
|---|---|
| policy | the revocation checking policy (default: [PkixRevocationPolicy.CRLPriority](../-pkix-revocation-policy/-c-r-l-priority/index.md)) |