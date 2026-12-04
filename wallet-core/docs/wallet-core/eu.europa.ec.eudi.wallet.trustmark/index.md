//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [TrustMark](-trust-mark/index.md) | [release]<br>data class [TrustMark](-trust-mark/index.md)(val information: [TrustMarkInformation](-trust-mark-information/index.md), val resource: [TrustMarkResource](-trust-mark-resource/index.md))<br>Combined Trust Mark data containing both the configuration information and the fetched resource (logo and localised text). |
| [TrustMarkInformation](-trust-mark-information/index.md) | [release]<br>@Serializable<br>data class [TrustMarkInformation](-trust-mark-information/index.md)(val trustMarkResourceURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val listOfCertifiedWalletsURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val walletSolutionInfoPageURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val listOfCertifiedWalletsQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val walletSolutionInfoPageQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val walletVerifierToolURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)<br>Data model for the EUDI Wallet Trust Mark Information as defined in EC TS01 v1.2 (2026-06) — Specification of EUDI Wallet Trust Mark. |
| [TrustMarkManager](-trust-mark-manager/index.md) | [release]<br>fun interface [TrustMarkManager](-trust-mark-manager/index.md)<br>Manager for EUDI Wallet Trust Mark operations. |
| [TrustMarkProvider](-trust-mark-provider/index.md) | [release]<br>fun interface [TrustMarkProvider](-trust-mark-provider/index.md)<br>Provider interface for EUDI Wallet Trust Mark information. |
| [TrustMarkResource](-trust-mark-resource/index.md) | [release]<br>@Serializable<br>data class [TrustMarkResource](-trust-mark-resource/index.md)(val image: [TrustMarkResource.Image](-trust-mark-resource/-image/index.md), val text: [TrustMarkResource.Text](-trust-mark-resource/-text/index.md))<br>Data model for the EUDI Wallet Trust Mark Resource as defined in EC TS01 v1.2 (2026-06) — Specification of EUDI Wallet Trust Mark. |
| [TrustMarkSource](-trust-mark-source/index.md) | [release]<br>sealed interface [TrustMarkSource](-trust-mark-source/index.md)<br>Sealed hierarchy representing how Trust Mark information is sourced. |