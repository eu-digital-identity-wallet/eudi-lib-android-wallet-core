//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.trustmark](../index.md)/[TrustMarkInformation](index.md)

# TrustMarkInformation

[release]\
@Serializable

data class [TrustMarkInformation](index.md)(val trustMarkResourceURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val listOfCertifiedWalletsURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val walletSolutionInfoPageURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), val listOfCertifiedWalletsQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val walletSolutionInfoPageQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, val walletVerifierToolURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null)

Data model for the EUDI Wallet Trust Mark Information as defined in EC TS01 v1.2 (2026-06) — Specification of EUDI Wallet Trust Mark.

This object combines the information required for configuring the EUDI Wallet Trust Mark in a certified Wallet Solution. It is delivered by the European Commission to the Wallet Provider after certification.

JSON schema: `http://data.europa.eu/eudi/trustmarkinformation.json`

## Constructors

| | |
|---|---|
| [TrustMarkInformation](-trust-mark-information.md) | [release]<br>constructor(trustMarkResourceURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), listOfCertifiedWalletsURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), walletSolutionInfoPageURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), listOfCertifiedWalletsQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, walletSolutionInfoPageQRCode: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null, walletVerifierToolURL: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null) |

## Properties

| Name | Summary |
|---|---|
| [listOfCertifiedWalletsQRCode](list-of-certified-wallets-q-r-code.md) | [release]<br>@SerialName(value = &quot;ListOfCertifiedWalletsQRCode&quot;)<br>val [listOfCertifiedWalletsQRCode](list-of-certified-wallets-q-r-code.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>Base64-encoded QR code containing the listOfCertifiedWalletsURL (ISO-8859-1 byte mode). Optional. |
| [listOfCertifiedWalletsURL](list-of-certified-wallets-u-r-l.md) | [release]<br>@SerialName(value = &quot;ListOfCertifiedWalletsURL&quot;)<br>val [listOfCertifiedWalletsURL](list-of-certified-wallets-u-r-l.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>URL of the public list of certified EUDI Wallet Solutions in EU. |
| [trustMarkResourceURL](trust-mark-resource-u-r-l.md) | [release]<br>@SerialName(value = &quot;TrustMarkResourceURL&quot;)<br>val [trustMarkResourceURL](trust-mark-resource-u-r-l.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>URL of the official EUDI Wallet Trust Mark graphics and user info resources for rendering in the Wallet user interface. |
| [walletSolutionInfoPageQRCode](wallet-solution-info-page-q-r-code.md) | [release]<br>@SerialName(value = &quot;WalletSolutionInfoPageQRCode&quot;)<br>val [walletSolutionInfoPageQRCode](wallet-solution-info-page-q-r-code.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>Base64-encoded QR code containing the walletSolutionInfoPageURL (ISO-8859-1 byte mode). Optional. |
| [walletSolutionInfoPageURL](wallet-solution-info-page-u-r-l.md) | [release]<br>@SerialName(value = &quot;WalletSolutionInfoPageURL&quot;)<br>val [walletSolutionInfoPageURL](wallet-solution-info-page-u-r-l.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>URL to the certified Wallet Solution's own information page under the list of certified EUDI Wallet Solutions page. Constructed from the listOfCertifiedWalletsURL appended with `?` + the WalletSolutionID identifier. |
| [walletVerifierToolURL](wallet-verifier-tool-u-r-l.md) | [release]<br>@SerialName(value = &quot;WalletVerifierToolURL&quot;)<br>val [walletVerifierToolURL](wallet-verifier-tool-u-r-l.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>URL pointing to the official EUDI Wallet Verification Tool's `/.well-known/openid-credential-issuer` endpoint. Optional; verification tool functionality may be specified in a future version of the specification. |