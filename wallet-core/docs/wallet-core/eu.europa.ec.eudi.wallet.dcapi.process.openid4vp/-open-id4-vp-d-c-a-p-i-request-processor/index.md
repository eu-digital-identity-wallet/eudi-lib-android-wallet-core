//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.openid4vp](../index.md)/[OpenId4VpDCAPIRequestProcessor](index.md)

# OpenId4VpDCAPIRequestProcessor

class [OpenId4VpDCAPIRequestProcessor](index.md)(openId4VpConfig: [OpenId4VpConfig](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md), dcqlRequestProcessor: [DcqlRequestProcessor](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md), privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registrationCertificatePolicy: RegistrationCertificatePolicy? = null) : RequestProcessor

Processes OpenID4VP requests for the Digital Credential API (DCAPI), for the `openid4vp-v1-unsigned` and `openid4vp-v1-signed` protocols.

It resolves the request through the OpenID4VP library's Digital Credential API channel and reuses [DcqlRequestProcessor](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md) for credential matching, since the resolved request carries a DCQL query.

When the user selected documents in the credential picker, only those are offered. When they do not satisfy the request, the result is a RequestProcessor.ProcessedRequest.Failure with a [SelectedDocumentMismatchException](../../eu.europa.ec.eudi.wallet.dcapi/-selected-document-mismatch-exception/index.md) when other documents satisfy it, otherwise with a [DCAPIException](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-exception/index.md).

#### Parameters

release

| | |
|---|---|
| openId4VpConfig | the wallet's OpenID4VP configuration. |
| dcqlRequestProcessor | the processor that matches the DCQL query against stored documents. |
| privilegedAllowlist | allowlist of privileged callers permitted to set the request origin. |
| supportedProtocols | the OpenID4VP protocols this processor will accept. |
| logger | optional logger. |

## Constructors

| | |
|---|---|
| [OpenId4VpDCAPIRequestProcessor](-open-id4-vp-d-c-a-p-i-request-processor.md) | [release]<br>constructor(openId4VpConfig: [OpenId4VpConfig](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md), dcqlRequestProcessor: [DcqlRequestProcessor](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md), privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registrationCertificatePolicy: RegistrationCertificatePolicy? = null) |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Functions

| Name | Summary |
|---|---|
| [process](process.md) | [release]<br>open suspend override fun [process](process.md)(request: Request): RequestProcessor.ProcessedRequest |