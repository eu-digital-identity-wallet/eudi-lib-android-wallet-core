//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[wrpRegistrationPolicy](wrp-registration-policy.md)

# wrpRegistrationPolicy

[release]\
var [wrpRegistrationPolicy](wrp-registration-policy.md): [WrpRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/index.md)

The policy for handling the relying party's registration certificate during presentation requests.

- 
   [WrpRegistrationPolicy.Disabled](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/-disabled/index.md): the registration certificate is not validated or surfaced.
- 
   [WrpRegistrationPolicy.Enabled](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/-enabled/index.md) (default): the registration certificate is validated and the user is informed of the outcome — warned when it could not be validated and when requested attributes fall outside the registered scope — without blocking the presentation. On the OpenID4VP path, the OpenID4VP library also applies its own checks to the registration certificate and may reject the request.

The registration certificate is validated against the certificates set through [configureWrpRegistrationTrust](configure-wrp-registration-trust.md), else against the ETSI Trusted Lists of [configureEtsiTrust](configure-etsi-trust.md). The reader authentication trust ([configureReaderAuthentication](configure-reader-authentication.md)) is not used. With the policy enabled and neither [configureWrpRegistrationTrust](configure-wrp-registration-trust.md) nor [configureEtsiTrust](configure-etsi-trust.md) called, building the wallet fails with an [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html). When the ETSI Trusted Lists are the source and the Wallet-Relying Party registration certificate provider list (`wrprcProviders`) is not configured, the wallet builds and registration certificates fail with [eu.europa.ec.eudi.wallet.registration.RegistrationFailureReason.UNTRUSTED_PROVIDER](../../eu.europa.ec.eudi.wallet.registration/-registration-failure-reason/-u-n-t-r-u-s-t-e-d_-p-r-o-v-i-d-e-r/index.md).

#### See also

| |
|---|
| [WrpRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/index.md) |