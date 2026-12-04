//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[wrpRegistrationEvaluator](wrp-registration-evaluator.md)

# wrpRegistrationEvaluator

[release]\
var [wrpRegistrationEvaluator](wrp-registration-evaluator.md): [WrpRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-evaluator/index.md)?

A custom evaluator for the relying party's registration, applied once the registration certificate has been authenticated. It receives the described registration, the requester's access certificate and the requested attestations, and returns a [eu.europa.ec.eudi.wallet.registration.RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md).

This is the recommended extension point for customizing the registration checks: the same evaluator governs every transport, since the wallet applies it after authenticating the certificate on the proximity and DC-API paths and supplies it to the OpenID4VP library on the remote path. When null, the built-in evaluator is used (validity, binding, revocation and over-asking).

#### See also

| |
|---|
| [WrpRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-evaluator/index.md) |