//[wallet-core](../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.openid4vp](index.md)

# Package-level declarations

## Types

| Name | Summary |
|---|---|
| [OpenId4VpDCAPIRequestProcessor](-open-id4-vp-d-c-a-p-i-request-processor/index.md) | [release]<br>class [OpenId4VpDCAPIRequestProcessor](-open-id4-vp-d-c-a-p-i-request-processor/index.md)(openId4VpConfig: [OpenId4VpConfig](../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md), dcqlRequestProcessor: [DcqlRequestProcessor](../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-dcql-request-processor/index.md), privilegedAllowlist: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), supportedProtocols: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[DCAPIProtocol](../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-protocol/index.md)&gt;, logger: [Logger](../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null, registrationCertificatePolicy: RegistrationCertificatePolicy? = null) : RequestProcessor<br>Processes OpenID4VP requests for the Digital Credential API (DCAPI), for the `openid4vp-v1-unsigned` and `openid4vp-v1-signed` protocols. |
| [ProcessedOpenId4VpDCAPIRequest](-processed-open-id4-vp-d-c-a-p-i-request/index.md) | [release]<br>class [ProcessedOpenId4VpDCAPIRequest](-processed-open-id4-vp-d-c-a-p-i-request/index.md) : RequestProcessor.ProcessedRequest.Success<br>Generates the response for an OpenID4VP request over the Digital Credential API. |