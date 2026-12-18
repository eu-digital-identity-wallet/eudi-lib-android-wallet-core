//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)/[configureIssuerRegistrationTrust](configure-issuer-registration-trust.md)

# configureIssuerRegistrationTrust

[release]\

@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)

fun [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md)(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedStatusListCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = trustedCertificates, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)

Configure the trust anchors — the certificate authority certificates of the registration certificate providers — for credential issuer registration certificates and for the status lists that carry their revocation status. They take precedence over the ETSI Trusted Lists set with [configureEtsiTrust](configure-etsi-trust.md).

When not configured, the registration certificate signer and the status list signer are validated against the ETSI Trusted Lists; without them, building the wallet fails while [issuerRegistrationPolicy](issuer-registration-policy.md) is [IssuerRegistrationPolicy.Enabled](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/-enabled/index.md) and signed metadata is required.

The registration certificate is carried in the signed issuer metadata, so it is validated only when signed metadata is required ([configureIssuerTrust](configure-issuer-trust.md), whose default is `requireSignedMetadata()`).

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| trustedCertificates | the trust anchors for the registration certificate signer chain |
| trustedStatusListCertificates | the trust anchors for the status list signer chain; defaults to [trustedCertificates](configure-issuer-registration-trust.md). Set it when the status lists are signed under a different certificate authority, otherwise their revocation status cannot be confirmed (`REVOCATION_STATUS_UNKNOWN`). |
| revocationPolicy | the certificate revocation checking policy (default RevocationPolicy.HardFail) |

#### See also

| | |
|---|---|
| [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md) | the overload with an upper bound for each validation |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if [trustedCertificates](configure-issuer-registration-trust.md) or [trustedStatusListCertificates](configure-issuer-registration-trust.md) is empty |

[release]\
fun [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md)(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedStatusListCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = trustedCertificates, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail, revocationCheckTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)?): [EudiWalletConfig](index.md)

Configure the trust anchors for credential issuer registration certificates and for their status lists, as the overload without `revocationCheckTimeout`, with an upper bound for each validation of the registration certificate signer chain and of the status list signer chain. When it is exceeded, the validation fails, except under RevocationPolicy.SoftFail without a [crlSource](crl-source.md), where a chain that is valid without revocation checking is accepted.

#### Return

the [EudiWalletConfig](index.md) instance

#### Parameters

release

| | |
|---|---|
| trustedCertificates | the trust anchors for the registration certificate signer chain |
| trustedStatusListCertificates | the trust anchors for the status list signer chain; defaults to [trustedCertificates](configure-issuer-registration-trust.md) |
| revocationPolicy | the certificate revocation checking policy (default RevocationPolicy.HardFail) |
| revocationCheckTimeout | the upper bound, or `null` for no bound |

#### Throws

| | |
|---|---|
| [IllegalArgumentException](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-illegal-argument-exception/index.html) | if [trustedCertificates](configure-issuer-registration-trust.md) or [trustedStatusListCertificates](configure-issuer-registration-trust.md) is empty, or if [revocationCheckTimeout](configure-issuer-registration-trust.md) is not positive |