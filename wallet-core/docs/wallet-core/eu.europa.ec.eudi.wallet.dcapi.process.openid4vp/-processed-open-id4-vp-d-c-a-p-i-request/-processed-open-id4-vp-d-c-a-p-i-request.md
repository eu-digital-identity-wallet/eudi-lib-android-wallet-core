//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet.dcapi.process.openid4vp](../index.md)/[ProcessedOpenId4VpDCAPIRequest](index.md)/[ProcessedOpenId4VpDCAPIRequest](-processed-open-id4-vp-d-c-a-p-i-request.md)

# ProcessedOpenId4VpDCAPIRequest

[release]\
constructor(inner: [ProcessedDcqlRequest](../../eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql/-processed-dcql-request/index.md), openId4Vp: OpenId4Vp.OverDcAPI, origin: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), protocol: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), logger: [Logger](../../eu.europa.ec.eudi.wallet.logging/-logger/index.md)? = null)

#### Parameters

release

| | |
|---|---|
| inner | the underlying DCQL request that builds the VP token. |
| openId4Vp | the OpenID4VP Digital Credential API channel used to assemble the response. |
| origin | the resolved verifier origin, used to bind the response to this request. |
| protocol | the resolved protocol identifier, echoed back in the response. |
| logger | optional logger. |