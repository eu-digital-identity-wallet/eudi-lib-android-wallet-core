//[wallet-core](../../../index.md)/[eu.europa.ec.eudi.wallet](../index.md)/[EudiWalletConfig](index.md)

# EudiWalletConfig

class [EudiWalletConfig](index.md)

Eudi wallet config. This config is used to configure the default settings of the Eudi wallet.

Custom configuration and implementations of the various components can be provided using the [EudiWallet.Builder](../-eudi-wallet/-builder/index.md) class.

Example usage:

```kotlin
val storageFile = File(applicationContext.noBackupFilesDir.path, "main.db")
val config = EudiWalletConfig()
    .configureDocumentManager(storageFile.absolutePath)
    .configureLogging(
        // set log level to info
        level = Logger.LEVEL_INFO
    )
    .configureDocumentKeyCreation(
        // require user authentication; building the wallet fails if the device is not secured
        userAuthentication = KeyProtectionPolicy.Required,
        // use the device's StrongBox if available to store the keys
        strongBox = KeyProtectionPolicy.IfSupported,
        // set userAuthenticationTimeout to 30 seconds
        userAuthenticationTimeout = 30.seconds,
    )
    .configureReaderTrustStore(
        // set the reader trusted certificates for the reader trust store
        listOf(readerCertificate)
    )
    .configureReaderAuthPolicy(
        // set the reader authentication enforcement policy
        // default is EnforceIfPresent
        ReaderAuthPolicy.EnforceIfPresent
    )
    .configureOpenId4Vci {
        withClientAuthenticationType(OpenId4VciManager.ClientAuthenticationType.None("client-id"))
        withAuthFlowRedirectionURI("eudi-openid4ci://authorize")
        withParUsage(OpenId4VciManager.Config.ParUsage.Companion.IF_SUPPORTED)
    }
    .configureProximityPresentation(
        enableBlePeripheralMode = true,
        enableBleCentralMode = false,
        clearBleCache = true,
    )
    .configureOpenId4Vp {
        withEncryptionAlgorithms(
            EncryptionAlgorithm.ECDH_ES
        )
        withEncryptionMethods(
            EncryptionMethod.A256GCM,
            EncryptionMethod.A128GCM
        )
        withClientIdSchemes(
            ClientIdScheme.X509SanDns
        )
        withSchemes(
            "openid4vp",
            "eudi-openid4vp",
            "mdoc-openid4vp"
        )
    }
    .configureDCAPI {
        withEnabled(true) // Enable DCAPI, by default it is disabled
        withPrivilegedAllowlist("allowlist") // your own allowlist of privileged browsers/apps that you trust
        withSupportedProtocols(
            DCAPIProtocol.ISO_MDOC,
            DCAPIProtocol.OPENID4VP_V1_SIGNED,
            DCAPIProtocol.OPENID4VP_V1_UNSIGNED
        )
    }
    .configureZkp(
        // To enable ZKP Support provide a ZkSystemRepository, for example:
        zkSystemRepository = LongfellowZkSystemRepository(LongfellowCircuits.get(context)).build()
     )
```

#### See also

| |
|---|
| [EudiWallet.Builder](../-eudi-wallet/-builder/index.md) |

## Constructors

| | |
|---|---|
| [EudiWalletConfig](-eudi-wallet-config.md) | [release]<br>constructor() |

## Types

| Name | Summary |
|---|---|
| [Companion](-companion/index.md) | [release]<br>object [Companion](-companion/index.md) |

## Properties

| Name | Summary |
|---|---|
| [clearBleCache](clear-ble-cache.md) | [release]<br>var [clearBleCache](clear-ble-cache.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether to clear the BLE cache |
| [dcapiConfig](dcapi-config.md) | [release]<br>var [dcapiConfig](dcapi-config.md): [DCAPIConfig](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-config/index.md)?<br>Configuration for the Digital Credential API (DCAPI). |
| [documentManagerIdentifier](document-manager-identifier.md) | [release]<br>var [documentManagerIdentifier](document-manager-identifier.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)<br>the document manager identifier |
| [documentsStoragePath](documents-storage-path.md) | [release]<br>var [documentsStoragePath](documents-storage-path.md): [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)?<br>the documents storage path |
| [documentStatusResolverClockSkew](document-status-resolver-clock-skew.md) | [release]<br>var [documentStatusResolverClockSkew](document-status-resolver-clock-skew.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)<br>the clock skew for the document status resolver |
| [enableBleCentralMode](enable-ble-central-mode.md) | [release]<br>var [enableBleCentralMode](enable-ble-central-mode.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether to enable BLE central mode |
| [enableBlePeripheralMode](enable-ble-peripheral-mode.md) | [release]<br>var [enableBlePeripheralMode](enable-ble-peripheral-mode.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>whether to enable BLE peripheral mode |
| [issuerRegistrationEvaluator](issuer-registration-evaluator.md) | [release]<br>var [issuerRegistrationEvaluator](issuer-registration-evaluator.md): [IssuerRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-evaluator/index.md)?<br>A custom evaluator applied to an authenticated issuer registration certificate during issuance. When null, the built-in evaluator is used (validity, binding, revocation and over-providing). |
| [issuerRegistrationPolicy](issuer-registration-policy.md) | [release]<br>var [issuerRegistrationPolicy](issuer-registration-policy.md): [IssuerRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/index.md)<br>The issuer registration certificate policy applied during OpenID4VCI issuance; [IssuerRegistrationPolicy.Enabled](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/-enabled/index.md) by default. |
| [logLevel](log-level.md) | [release]<br>var [logLevel](log-level.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>the log level |
| [logSizeLimit](log-size-limit.md) | [release]<br>var [logSizeLimit](log-size-limit.md): [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)<br>the log size limit |
| [nfcEngagementServiceClass](nfc-engagement-service-class.md) | [release]<br>var [nfcEngagementServiceClass](nfc-engagement-service-class.md): [Class](https://developer.android.com/reference/kotlin/java/lang/Class.html)&lt;out NfcEngagementService&gt;? |
| [openId4VciConfig](open-id4-vci-config.md) | [release]<br>var [openId4VciConfig](open-id4-vci-config.md): [OpenId4VciManager.Config](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-config/index.md)?<br>Configuration for OpenID4VCI operations. This can be set using [configureOpenId4Vci](configure-open-id4-vci.md) methods. When null, OpenID4VCI functionality requires configuration to be passed directly to methods that use it, such as [EudiWallet.createOpenId4VciManager](../-eudi-wallet/create-open-id4-vci-manager.md). |
| [openId4VpConfig](open-id4-vp-config.md) | [release]<br>var [openId4VpConfig](open-id4-vp-config.md): [OpenId4VpConfig](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md)?<br>the OpenID4VP configuration |
| [readerAuthPolicy](reader-auth-policy.md) | [release]<br>var [~~readerAuthPolicy~~](reader-auth-policy.md): ReaderAuthPolicy?<br>The reader authentication enforcement policy for proximity and DCAPI presentations. This determines how the wallet handles reader authentication results when generating device responses. |
| [readerTrustedCertificates](reader-trusted-certificates.md) | [release]<br>var [readerTrustedCertificates](reader-trusted-certificates.md): [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;?<br>the reader trusted certificates |
| [revocationPolicy](revocation-policy.md) | [release]<br>var [revocationPolicy](revocation-policy.md): RevocationPolicy<br>The certificate revocation checking policy used during reader authentication trust path validation. |
| [strongBoxPolicy](strong-box-policy.md) | [release]<br>var [strongBoxPolicy](strong-box-policy.md): [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md)<br>whether the document keys are created in StrongBox |
| [userAuthenticationPolicy](user-authentication-policy.md) | [release]<br>var [userAuthenticationPolicy](user-authentication-policy.md): [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md)<br>whether the document keys require user authentication |
| [userAuthenticationRequired](user-authentication-required.md) | [release]<br>val [~~userAuthenticationRequired~~](user-authentication-required.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether user authentication was requested for the document keys. The value that applies to the keys is [EudiWallet.keyProtectionState](../-eudi-wallet/key-protection-state.md). |
| [userAuthenticationTimeout](user-authentication-timeout.md) | [release]<br>var [userAuthenticationTimeout](user-authentication-timeout.md): [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html)<br>the user authentication timeout |
| [useStrongBoxForKeys](use-strong-box-for-keys.md) | [release]<br>val [~~useStrongBoxForKeys~~](use-strong-box-for-keys.md): [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html)<br>Whether StrongBox was requested for the document keys. The value that applies to the keys is [EudiWallet.keyProtectionState](../-eudi-wallet/key-protection-state.md). |
| [wrpRegistrationEvaluator](wrp-registration-evaluator.md) | [release]<br>var [wrpRegistrationEvaluator](wrp-registration-evaluator.md): [WrpRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-evaluator/index.md)?<br>A custom evaluator for the relying party's registration, applied once the registration certificate has been authenticated. It receives the described registration, the requester's access certificate and the requested attestations, and returns a [eu.europa.ec.eudi.wallet.registration.RegistrationCertificateResult](../../eu.europa.ec.eudi.wallet.registration/-registration-certificate-result/index.md). |
| [wrpRegistrationPolicy](wrp-registration-policy.md) | [release]<br>var [wrpRegistrationPolicy](wrp-registration-policy.md): [WrpRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/index.md)<br>The policy for handling the relying party's registration certificate during presentation requests. |
| [zkResponsePolicy](zk-response-policy.md) | [release]<br>var [zkResponsePolicy](zk-response-policy.md): ZkResponsePolicy<br>The policy that determines behavior when ZK proof generation fails during response generation. |
| [zkSystemRepository](zk-system-repository.md) | [release]<br>var [zkSystemRepository](zk-system-repository.md): ZkSystemRepository?<br>the Zero-Knowledge Proofs (ZKP) system repository |

## Functions

| Name | Summary |
|---|---|
| [configureDCAPI](configure-d-c-a-p-i.md) | [release]<br>fun [configureDCAPI](configure-d-c-a-p-i.md)(dcapiConfig: [DCAPIConfig](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-config/index.md)): [EudiWalletConfig](index.md)<br>Configure the DCAPI.<br>[release]<br>fun [configureDCAPI](configure-d-c-a-p-i.md)(dcapiConfig: [DCAPIConfig.Builder](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-config/-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure the DCAPI using a [DCAPIConfig.Builder](../../eu.europa.ec.eudi.wallet.dcapi/-d-c-a-p-i-config/-builder/index.md) as a lambda with receiver. |
| [configureDocumentKeyCreation](configure-document-key-creation.md) | [release]<br>fun [configureDocumentKeyCreation](configure-document-key-creation.md)(userAuthentication: [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md), strongBox: [KeyProtectionPolicy](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/index.md), userAuthenticationTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = 0.milliseconds): [EudiWalletConfig](index.md)<br>Configure the protection of the keys created with [eu.europa.ec.eudi.wallet.document.DocumentExtensions.getDefaultCreateKeySettings](../../eu.europa.ec.eudi.wallet.document/-document-extensions/get-default-create-key-settings.md) and [eu.europa.ec.eudi.wallet.document.DocumentExtensions.getDefaultCreateDocumentSettings](../../eu.europa.ec.eudi.wallet.document/-document-extensions/get-default-create-document-settings.md). These methods create the keys in org.multipaz.securearea.AndroidKeystoreSecureArea. Keys in other secure areas, or created with a `configure` block, use the settings given by the app.<br>[release]<br>fun [~~configureDocumentKeyCreation~~](configure-document-key-creation.md)(userAuthenticationRequired: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, userAuthenticationTimeout: [Duration](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.time/-duration/index.html) = 0.milliseconds, useStrongBoxForKeys: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true): [EudiWalletConfig](index.md)<br>Configure the document key creation. `userAuthenticationRequired = true` maps to [KeyProtectionPolicy.Required](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-required/index.md), `useStrongBoxForKeys = true` to [KeyProtectionPolicy.IfSupported](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-if-supported/index.md), and `false` to [KeyProtectionPolicy.Disabled](../../eu.europa.ec.eudi.wallet.document/-key-protection-policy/-disabled/index.md). |
| [configureDocumentManager](configure-document-manager.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureDocumentManager](configure-document-manager.md)(storagePath: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html), identifier: [String](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-string/index.html)? = null): [EudiWalletConfig](index.md)<br>Configure the built-in document manager. |
| [configureDocumentStatusResolver](configure-document-status-resolver.md) | [release]<br>fun [configureDocumentStatusResolver](configure-document-status-resolver.md)(block: [DocumentStatusResolverConfigBuilder](../../eu.europa.ec.eudi.wallet.statium/-document-status-resolver-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure the document status resolver with clock skew and optional ETSI trust verification for status list token signers.<br>[release]<br>fun [configureDocumentStatusResolver](configure-document-status-resolver.md)(clockSkewInMinutes: [Long](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-long/index.html)): [EudiWalletConfig](index.md)<br>Configure the document status resolver clock skew. This allows to configure the clock skew for the provided document status resolver. |
| [configureEtsiTrust](configure-etsi-trust.md) | [release]<br>fun [configureEtsiTrust](configure-etsi-trust.md)(block: [EtsiTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-etsi-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure the ETSI LoTE (List of Trusted Entities) trust infrastructure. |
| [configureIssuerRegistrationEvaluator](configure-issuer-registration-evaluator.md) | [release]<br>fun [configureIssuerRegistrationEvaluator](configure-issuer-registration-evaluator.md)(evaluator: [IssuerRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-evaluator/index.md)): [EudiWalletConfig](index.md)<br>Configure a custom issuer registration evaluator. |
| [configureIssuerRegistrationPolicy](configure-issuer-registration-policy.md) | [release]<br>fun [configureIssuerRegistrationPolicy](configure-issuer-registration-policy.md)(policy: [IssuerRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/index.md)): [EudiWalletConfig](index.md)<br>Configure whether the wallet validates a credential issuer's registration certificate during issuance. Enabled by default; call with [IssuerRegistrationPolicy.Disabled](../../eu.europa.ec.eudi.wallet.registration.issuer/-issuer-registration-policy/-disabled/index.md) to opt out. |
| [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureIssuerRegistrationTrust](configure-issuer-registration-trust.md)(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedStatusListCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = trustedCertificates, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)<br>Configure the trust anchors — the certificate authority certificates of the registration certificate providers — for credential issuer registration certificates and for the status lists that carry their revocation status. They take precedence over the ETSI Trusted Lists set with [configureEtsiTrust](configure-etsi-trust.md). |
| [configureIssuerTrust](configure-issuer-trust.md) | [release]<br>fun [configureIssuerTrust](configure-issuer-trust.md)(block: [IssuerTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-issuer-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure issuer trust verification for credentials issued via OpenID4VCI. Trust verification occurs after issuance, before storage. |
| [configureLogging](configure-logging.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureLogging](configure-logging.md)(level: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), sizeLimit: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html)? = null): [EudiWalletConfig](index.md)<br>Configure the built-in logging. This allows to configure the log level and the log size limit. |
| [configureOpenId4Vci](configure-open-id4-vci.md) | [release]<br>fun [configureOpenId4Vci](configure-open-id4-vci.md)(openId4VciConfig: [OpenId4VciManager.Config](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-config/index.md)): [EudiWalletConfig](index.md)<br>Configure OpenID for Verifiable Credential Issuance (OpenID4VCI). This configuration is used by [EudiWallet.createOpenId4VciManager](../-eudi-wallet/create-open-id4-vci-manager.md) when no specific config is provided.<br>[release]<br>fun [configureOpenId4Vci](configure-open-id4-vci.md)(openId4VciConfig: [OpenId4VciManager.Config.Builder](../../eu.europa.ec.eudi.wallet.issue.openid4vci/-open-id4-vci-manager/-config/-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure OpenID for Verifiable Credential Issuance (OpenID4VCI) using a builder pattern. This configuration is used by [EudiWallet.createOpenId4VciManager](../-eudi-wallet/create-open-id4-vci-manager.md) when no specific config is provided. |
| [configureOpenId4Vp](configure-open-id4-vp.md) | [release]<br>fun [configureOpenId4Vp](configure-open-id4-vp.md)(openId4VpConfig: [OpenId4VpConfig](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/index.md)): [EudiWalletConfig](index.md)<br>Configure OpenID4VP.<br>[release]<br>fun [configureOpenId4Vp](configure-open-id4-vp.md)(openId4VpConfig: [OpenId4VpConfig.Builder](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure OpenID4VP using a [OpenId4VpConfig.Builder](../../eu.europa.ec.eudi.wallet.transfer.openId4vp/-open-id4-vp-config/-builder/index.md) as a lambda with receiver. |
| [configureProximityPresentation](configure-proximity-presentation.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureProximityPresentation](configure-proximity-presentation.md)(enableBlePeripheralMode: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, enableBleCentralMode: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = false, clearBleCache: [Boolean](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-boolean/index.html) = true, nfcEngagementServiceClass: [Class](https://developer.android.com/reference/kotlin/java/lang/Class.html)&lt;out NfcEngagementService&gt;? = null): [EudiWalletConfig](index.md)<br>Configure the proximity presentation. This allows to configure the BLE peripheral mode, the BLE central mode and whether to clear the BLE cache. Also, it allows to set the NFC engagement service class an implementation of NfcEngagementService, which is used to handle the NFC engagement. |
| [configureReaderAuthentication](configure-reader-authentication.md) | [release]<br>fun [configureReaderAuthentication](configure-reader-authentication.md)(block: [ReaderAuthenticationConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-authentication-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure reader authentication using the unified DSL. |
| [configureReaderAuthPolicy](configure-reader-auth-policy.md) | [release]<br>fun [~~configureReaderAuthPolicy~~](configure-reader-auth-policy.md)(readerAuthPolicy: ReaderAuthPolicy): [EudiWalletConfig](index.md)<br>Configure the reader authentication enforcement policy. This policy controls how reader authentication results affect document disclosure during proximity and DCAPI presentations. |
| [configureReaderTrustStore](configure-reader-trust-store.md) | [release]<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(isChainTrusted: IsChainTrustedForEUDIW&lt;[List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, [TrustAnchor](https://developer.android.com/reference/kotlin/java/security/cert/TrustAnchor.html)&gt;): [EudiWalletConfig](index.md)<br>Configure the ReaderTrustStore with an ETSI-backed trust source.<br>[release]<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(readerTrustStore: ReaderTrustStore): [EudiWalletConfig](index.md)<br>Configure the ReaderTrustStore with a custom implementation.<br>[release]<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(block: [ReaderTrustConfigBuilder](../../eu.europa.ec.eudi.wallet.trust/-reader-trust-config-builder/index.md).() -&gt; [Unit](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-unit/index.html)): [EudiWalletConfig](index.md)<br>Configure the ReaderTrustStore using the ETSI trust source from [configureEtsiTrust](configure-etsi-trust.md).<br>[release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(readerTrustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)<br>Configure the built-in ReaderTrustStore with a list of trusted certificates.<br>[release]<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(vararg readerTrustedCertificates: [X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html), revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)<br>Configure the built-in ReaderTrustStore with trusted certificates.<br>[release]<br>fun [~~configureReaderTrustStore~~](configure-reader-trust-store.md)(context: [Context](https://developer.android.com/reference/kotlin/android/content/Context.html), @[RawRes](https://developer.android.com/reference/kotlin/androidx/annotation/RawRes.html)vararg certificateRes: [Int](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin/-int/index.html), revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)<br>Configure the built-in ReaderTrustStore with certificates loaded from raw resources. |
| [configureWrpRegistrationEvaluator](configure-wrp-registration-evaluator.md) | [release]<br>fun [configureWrpRegistrationEvaluator](configure-wrp-registration-evaluator.md)(evaluator: [WrpRegistrationEvaluator](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-evaluator/index.md)): [EudiWalletConfig](index.md)<br>Configure a custom relying party registration evaluator. |
| [configureWrpRegistrationPolicy](configure-wrp-registration-policy.md) | [release]<br>fun [configureWrpRegistrationPolicy](configure-wrp-registration-policy.md)(wrpRegistrationPolicy: [WrpRegistrationPolicy](../../eu.europa.ec.eudi.wallet.registration.relyingparty/-wrp-registration-policy/index.md)): [EudiWalletConfig](index.md)<br>Configure the relying party registration policy. |
| [configureWrpRegistrationTrust](configure-wrp-registration-trust.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureWrpRegistrationTrust](configure-wrp-registration-trust.md)(trustedCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt;, trustedStatusListCertificates: [List](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.collections/-list/index.html)&lt;[X509Certificate](https://developer.android.com/reference/kotlin/java/security/cert/X509Certificate.html)&gt; = trustedCertificates, revocationPolicy: RevocationPolicy = RevocationPolicy.HardFail): [EudiWalletConfig](index.md)<br>Configure the trust anchors — the certificate authority certificates of the registration certificate providers — for relying party registration certificates and for the status lists that carry their revocation status. They take precedence over the ETSI Trusted Lists set with [configureEtsiTrust](configure-etsi-trust.md). |
| [configureZkp](configure-zkp.md) | [release]<br>@[JvmOverloads](https://kotlinlang.org/api/core/kotlin-stdlib/kotlin.jvm/-jvm-overloads/index.html)<br>fun [configureZkp](configure-zkp.md)(zkSystemRepository: ZkSystemRepository, zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict): [EudiWalletConfig](index.md)<br>Configure Zero-Knowledge Proofs (ZKP) support. This allows you to enable ZKP support by providing a ZkSystemRepository and optionally set the ZkResponsePolicy that determines behavior when ZK proof generation fails. The default policy is ZkResponsePolicy.Strict. |