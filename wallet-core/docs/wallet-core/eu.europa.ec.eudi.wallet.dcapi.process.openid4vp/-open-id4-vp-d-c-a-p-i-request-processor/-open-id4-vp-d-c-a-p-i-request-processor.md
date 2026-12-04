//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.openid4vp](../index.md)/[OpenId4VpDCAPIRequestProcessor](index.md)/[OpenId4VpDCAPIRequestProcessor](-open-id4-vp-d-c-a-p-i-request-processor.md)

# OpenId4VpDCAPIRequestProcessor

[release]\
constructor(openId4VpConfig: [OpenId4VpConfig](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md), dcqlRequestProcessor: [DcqlRequestProcessor](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md), privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registrationCertificatePolicy: RegistrationCertificatePolicy? = null)

#### Parameters

release

| | |
|---|---|
| openId4VpConfig | the wallet's OpenID4VP configuration. |
| dcqlRequestProcessor | the processor that matches the DCQL query against stored documents. |
| privilegedAllowlist | allowlist of privileged callers permitted to set the request origin. |
| supportedProtocols | the OpenID4VP protocols this processor will accept. |
| logger | optional logger. |