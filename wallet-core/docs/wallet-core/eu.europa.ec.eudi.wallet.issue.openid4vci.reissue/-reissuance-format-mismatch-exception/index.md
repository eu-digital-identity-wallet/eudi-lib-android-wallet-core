//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.issue.openid4vci.reissue](../index.md)/[ReissuanceFormatMismatchException](index.md)

# ReissuanceFormatMismatchException

[release]\
class [ReissuanceFormatMismatchException](index.md)(val documentFormat: DocumentFormat, val configurationFormat: DocumentFormat?) : [Exception](https://developer.android.com/reference/kotlin/java/lang/Exception.html)

Thrown when the credential configuration of a document to re-issue now has a different format than the document, for example another docType or vct. The re-issuance stops before the credential is requested, and the document is kept. A deferred re-issuance started before this check existed is checked when its credential is issued; that credential is then not stored.

A credential of the new format can be obtained with a new issuance.

## Constructors

| | |
|---|---|
| [ReissuanceFormatMismatchException](-reissuance-format-mismatch-exception.md) | [release]<br>constructor(documentFormat: DocumentFormat, configurationFormat: DocumentFormat?) |

## Properties

| Name | Summary |
|---|---|
| [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593) | [release]<br>open val [cause](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#-654012527%2FProperties%2F-946843593): [Throwable](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-throwable/index.html)? |
| [configurationFormat](configuration-format.md) | [release]<br>val [configurationFormat](configuration-format.md): DocumentFormat?<br>the format of the credential configuration, or null when the wallet does not support it |
| [documentFormat](document-format.md) | [release]<br>val [documentFormat](document-format.md): DocumentFormat<br>the format of the document to re-issue |
| [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593) | [release]<br>open val [message](../../eu.europa.ec.eudi.wallet.trust/-issuer-not-trusted-exception/index.md#1824300659%2FProperties%2F-946843593): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? |