//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci](../index.md)/[Offer](index.md)

# Offer

[release]\
data class [Offer](index.md)(val credentialOffer: CredentialOffer, val issuerRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null)

Represents an offer of credentials from an issuer.

## Constructors

| | |
|---|---|
| [Offer](-offer.md) | [release]<br>constructor(credentialOffer: CredentialOffer, issuerRegistration: [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)? = null) |

## Types

| Name | Summary |
|---|---|
| [OfferedDocument](-offered-document/index.md) | [release]<br>data class [OfferedDocument](-offered-document/index.md)(val offer: [Offer](index.md), val configurationIdentifier: CredentialConfigurationIdentifier, val configuration: CredentialConfiguration)<br>Represents an offered document part of an [Offer](index.md). |

## Properties

| Name | Summary |
|---|---|
| [credentialOffer](credential-offer.md) | [release]<br>val [credentialOffer](credential-offer.md): CredentialOffer<br>credential offer |
| [issuerMetadata](issuer-metadata.md) | [release]<br>val [issuerMetadata](issuer-metadata.md): CredentialIssuerMetadata<br>issuer metadata |
| [issuerRegistration](issuer-registration.md) | [release]<br>val [issuerRegistration](issuer-registration.md): [RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md)?<br>the outcome of validating the credential issuer's registration certificate (`issuer_info`, ETSI TS 119 472-3) for this offer, or null when issuer registration validation is disabled, signed issuer metadata is not required, or the evaluation could not be performed. The wallet may present it to the user before the issuance starts. |
| [offeredDocuments](offered-documents.md) | [release]<br>val [offeredDocuments](offered-documents.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[Offer.OfferedDocument](-offered-document/index.md)&gt;<br>offered documents |
| [txCodeSpec](tx-code-spec.md) | [release]<br>val [txCodeSpec](tx-code-spec.md): TxCode?<br>offered documents |