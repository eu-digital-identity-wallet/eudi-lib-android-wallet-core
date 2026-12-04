//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfigBuilder](index.md)

# EtsiTrustConfigBuilder

[release]\
class [EtsiTrustConfigBuilder](index.md)

DSL builder for constructing an [EtsiTrustConfig](../-etsi-trust-config/index.md).

[loteLocations](lote-locations.md), [classifications](classifications.md) and [loteSignerTrustAnchors](lote-signer-trust-anchors.md) are required; [loteSignerTrustAnchors](lote-signer-trust-anchors.md) is not needed when [jwtSignatureVerifier](jwt-signature-verifier.md) is set. All other settings have sensible defaults.

Example:

```kotlin
configureEtsiTrust {
    loteLocations(SupportedLists(
        pidProviders = Uri("https://trustedlist.../PIDProviders.jwt"),
        wrpacProviders = Uri("https://trustedlist.../WRPACProviders.jwt"),
        wrprcProviders = Uri("https://trustedlist.../WRPRCProviders.jwt"),
    ))
    classifications(AttestationClassifications(
        pids = AttestationIdentifierPredicate.any(setOf(
            AttestationIdentifier.MDoc("eu.europa.ec.eudi.pid.1"),
        )),
    ))
    loteSignerTrustAnchors(loteSignerCertificate)
    // Optional:
    relaxCertificateProfiles()
    fileCacheExpiration(12.hours)
    cacheTtl(10.minutes)
}
```

## Constructors

| | |
|---|---|
| [EtsiTrustConfigBuilder](-etsi-trust-config-builder.md) | [release]<br>constructor() |

## Functions

| Name | Summary |
|---|---|
| [cacheTtl](cache-ttl.md) | [release]<br>fun [cacheTtl](cache-ttl.md)(duration: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html))<br>Sets how long the in-memory trust anchor cache is valid. |
| [classifications](classifications.md) | [release]<br>fun [classifications](classifications.md)(classifications: AttestationClassifications)<br>Sets the attestation classifications mapping credential types to verification contexts. |
| [fileCacheExpiration](file-cache-expiration.md) | [release]<br>fun [fileCacheExpiration](file-cache-expiration.md)(duration: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html))<br>Sets how long downloaded LoTE files are cached on disk. |
| [jwtSignatureVerifier](jwt-signature-verifier.md) | [release]<br>fun [jwtSignatureVerifier](jwt-signature-verifier.md)(verifier: VerifyJwtSignature)<br>Sets a custom JWT signature verifier for LoTE JWTs. |
| [loteConstraints](lote-constraints.md) | [release]<br>fun [loteConstraints](lote-constraints.md)(constraints: LoadLoTEAndPointers.Constraints)<br>Controls whether additional LoTE pointers are followed when loading. |
| [loteLocations](lote-locations.md) | [release]<br>fun [loteLocations](lote-locations.md)(locations: SupportedLists&lt;Uri&gt;)<br>Sets the LoTE download locations. |
| [loteSignerTrustAnchors](lote-signer-trust-anchors.md) | [release]<br>fun [loteSignerTrustAnchors](lote-signer-trust-anchors.md)(vararg certificates: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html))<br>Sets the trust anchors of the LoTE signers. |
| [pkixRevocationPolicy](pkix-revocation-policy.md) | [release]<br>fun [pkixRevocationPolicy](pkix-revocation-policy.md)(policy: [PkixRevocationPolicy](../-pkix-revocation-policy/index.md))<br>Sets the PKIX revocation checking policy for certificate chain validation. |
| [relaxCertificateProfiles](relax-certificate-profiles.md) | [release]<br>fun [relaxCertificateProfiles](relax-certificate-profiles.md)()<br>Relaxes certificate profile checks for all provider types. |
| [relaxPkixRevocation](relax-pkix-revocation.md) | [release]<br>fun [~~relaxPkixRevocation~~](relax-pkix-revocation.md)()<br>Disables PKIX revocation checking during certificate chain validation. |