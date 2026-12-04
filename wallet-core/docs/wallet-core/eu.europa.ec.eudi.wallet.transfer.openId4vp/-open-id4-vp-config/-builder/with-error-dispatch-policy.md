//[wallet-core](../../../../index.md)/[eu.europa.ec.eudi.wallet.transfer.openId4vp](../../index.md)/[OpenId4VpConfig](../index.md)/[Builder](index.md)/[withErrorDispatchPolicy](with-error-dispatch-policy.md)

# withErrorDispatchPolicy

[release]\
fun [withErrorDispatchPolicy](with-error-dispatch-policy.md)(errorDispatchPolicy: [OpenId4VpConfig.ErrorDispatchPolicy](../-error-dispatch-policy/index.md)): [OpenId4VpConfig.Builder](index.md)

Sets the [ErrorDispatchPolicy](../-error-dispatch-policy/index.md) that decides to which verifiers a protocol-level error response is sent when an authorization request is rejected. Defaults to [ErrorDispatchPolicy.OnlyAuthenticatedClients](../-error-dispatch-policy/-only-authenticated-clients/index.md). Use [ErrorDispatchPolicy.AllClients](../-error-dispatch-policy/-all-clients/index.md) to also report errors to verifiers that failed authentication, e.g. to help relying parties debug their access certificate setup in non-production environments.

#### Parameters

release

| | |
|---|---|
| errorDispatchPolicy | the policy to apply. |