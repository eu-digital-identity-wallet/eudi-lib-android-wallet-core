//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trust](../index.md)/[EtsiTrustConfig](index.md)

# EtsiTrustConfig

[release]\
data class [EtsiTrustConfig](index.md)(val loteLocations: SupportedLists&lt;Uri&gt;, val classifications: AttestationClassifications, val fileCacheExpiration: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_FILE_CACHE_EXPIRATION, val cacheTtl: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_CACHE_TTL, val relaxCertificateProfiles: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = false, val pkixRevocationPolicy: [PkixRevocationPolicy](../-pkix-revocation-policy/index.md) = PkixRevocationPolicy.CRLPriority, val customJwtSignatureVerifier: VerifyJwtSignature? = null, val loteConstraints: LoadLoTEAndPointers.Constraints = LoadLoTEAndPointers.Constraints.DoNotLoadOtherPointers, val loteSignerTrustAnchors: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = emptyList())

Configuration for the ETSI LoTE (List of Trusted Entities) trust infrastructure.

This centralizes the LoTE pipeline parameters so that the core can build the eu.europa.ec.eudi.etsi1196x2.consultation.IsChainTrustedForEUDIW trust source internally, eliminating the need for consumers to construct the ETSI library plumbing themselves.

## Constructors

| | |
|---|---|
| [EtsiTrustConfig](-etsi-trust-config.md) | [release]<br>constructor(loteLocations: SupportedLists&lt;Uri&gt;, classifications: AttestationClassifications, fileCacheExpiration: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_FILE_CACHE_EXPIRATION, cacheTtl: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = DEFAULT_CACHE_TTL, relaxCertificateProfiles: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = false, pkixRevocationPolicy: [PkixRevocationPolicy](../-pkix-revocation-policy/index.md) = PkixRevocationPolicy.CRLPriority, customJwtSignatureVerifier: VerifyJwtSignature? = null, loteConstraints: LoadLoTEAndPointers.Constraints = LoadLoTEAndPointers.Constraints.DoNotLoadOtherPointers, loteSignerTrustAnchors: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = emptyList()) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [cacheTtl](cache-ttl.md) | [release]<br>val [cacheTtl](cache-ttl.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)<br>how long the in-memory trust anchor cache is valid (default: 20 minutes) |
| [classifications](classifications.md) | [release]<br>val [classifications](classifications.md): AttestationClassifications<br>attestation classifications mapping credential types to verification contexts |
| [customJwtSignatureVerifier](custom-jwt-signature-verifier.md) | [release]<br>val [customJwtSignatureVerifier](custom-jwt-signature-verifier.md): VerifyJwtSignature?<br>optional custom JWT signature verifier for LoTE JWTs; when null, the core uses its built-in LoteJwtVerifier |
| [fileCacheExpiration](file-cache-expiration.md) | [release]<br>val [fileCacheExpiration](file-cache-expiration.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)<br>how long downloaded LoTE files are cached on disk (default: 24 hours) |
| [loteConstraints](lote-constraints.md) | [release]<br>val [loteConstraints](lote-constraints.md): LoadLoTEAndPointers.Constraints<br>controls whether additional LoTE pointers are followed |
| [loteLocations](lote-locations.md) | [release]<br>val [loteLocations](lote-locations.md): SupportedLists&lt;Uri&gt;<br>the LoTE download locations (e.g., PID, PubEAA, WRPAC provider URLs) |
| [loteSignerTrustAnchors](lote-signer-trust-anchors.md) | [release]<br>val [loteSignerTrustAnchors](lote-signer-trust-anchors.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;<br>the trust anchors of the LoTE signers, used by the built-in LoteJwtVerifier |
| [pkixRevocationPolicy](pkix-revocation-policy.md) | [release]<br>val [pkixRevocationPolicy](pkix-revocation-policy.md): [PkixRevocationPolicy](../-pkix-revocation-policy/index.md)<br>PKIX revocation checking policy for certificate chain validation (default: CRLPriority) |
| [relaxCertificateProfiles](relax-certificate-profiles.md) | [release]<br>val [relaxCertificateProfiles](relax-certificate-profiles.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether to strip end-entity profile constraints (for DEV/testing) |