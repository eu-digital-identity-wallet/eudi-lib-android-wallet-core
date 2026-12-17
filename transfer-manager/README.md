# EUDI ISO 18013-5 Wallet Transfer library for Android

:heavy_exclamation_mark: **Important!** Before you proceed, please read
the [EUDI Wallet Reference Implementation project description](https://github.com/eu-digital-identity-wallet/.github/blob/main/profile/reference-implementation.md)

## Overview

This library provides a set of classes to manage the transfer of documents in an EUDI ISO 18013-5
Android Wallet.

It defines the `TransferManager` interface and provides a standard implementation of it.

Currently, the library supports the following devices engagement methods:

- [x] QR
- [x] NFC tag

and the transfer of the documents is done using Bluetooth Low Energy (BLE).

Additionally, Transfer Manager incorporates reader authentication, ensuring the trustworthiness of
the verifier (reader) device.

Reader authentication is accomplished by verifying the following:

- Certificate **path validation**: Verifying the certificate path from the device's certificate to a
  trusted root certificate
- Certificate's **profile validation**: Examines the attributes and constraints defined in the
  certificate profile to ensure that they meet the predefined criteria for a trusted certificate
- **Revocation checking**: Certificate revocation checking via CRL, configurable through
  `RevocationPolicy` (defaults to strict `HardFail`).
- **Signature verification**: Verifying the signature by generating the `ReaderAuthentication` structure and validating it 
  against the certificate.

The library is written in Kotlin and is available for Android.

## Requirements

- Android 8 (API level 26) or higher

### Dependencies

To use snapshot versions, add the following to your project's settings.gradle file:

```groovy
dependencyResolutionManagement {
    repositories {
        // ...
        maven {
            url = uri("https://central.sonatype.com/repository/maven-snapshots/")
            mavenContent { snapshotsOnly() }
        }
        // ...
    }
}
```

To include the library in your project, add the following dependencies to your app's build.gradle
file.

```groovy
dependencies {
    implementation "eu.europa.ec.eudi:eudi-lib-android-iso18013-data-transfer:2.0.0-SNAPSHOT"
}
```

## How to Use

Below is a quick overview of how to use the library.

For source code documentation, see in the [docs](docs/index.md) directory.

### Instantiating the TransferManager

The library provides a `TransferManager` implementation that can be used to present documents
using the ISO 18013-5 for proximity presentation.

To create a new instance of the `TransferManager`, you can use the `TransferManager.getDefault`
method.

The following example demonstrates how to create a new instance of the `TransferManager`

```kotlin
val documentManager: DocumentManager =
    TODO("The document manager to retrieve the requested documents")

val readerTrustStore = ReaderTrustStore.getDefault(
    trustedCertificates = listOf(
        // trustedReaderCertificate1,
        // trustedReaderCertificate2
    )
)

val transferManager = TransferManager.getDefault(
    context = context,
    documentManager = documentManager,
    retrievalMethods = listOf(
        BleRetrievalMethod(
            peripheralServerMode = true,
            centralClientMode = false,
            clearBleCache = true,
        )
    ),
    readerAuthPolicy = ReaderAuthPolicy.EnforceIfPresent(readerTrustStore),
)
``` 

### Attaching a TransferEvent.Listener

The transfer process is event-driven. To receive events, you need to attach a
`TransferEvent.Listener` to the `TransferManager`.

The available events are:

1. `TransferEvent.QrEngagementReady`:
   The QR code is ready to be displayed. Get the QR code from
   `TransferEvent.QrEngagementReady.qrCode`.
2. `TransferEvent.Connecting`: The devices are connecting. Use this event to display a progress
   indicator.
3. `TransferEvent.Connected`: the devices are connected.
4. `TransferEvent.RequestReceived`: A request is received. Get the processed request with the
   `TransferEvent.RequestReceived.processedRequest` and the initial raw request as received
   `TransferEvent.RequestReceived.request`.
5. `TransferEvent.ResponseSent`: A response is sent.
6. `TransferEvent.Redirect`: This event prompts to redirect the user to the given Redirect URI. Get
   the Redirect URI with `TransferEvent.Redirect.redirectUri`.
7. `TransferEvent.IntentToSend`: This event indicates that an intent is ready to be sent. Get the
   intent with `TransferEvent.IntentToSend.intent`. This is used mainly for Digital Credential API
   implementation.
8. `TransferEvent.Rejected`: The verifier rejected the wallet's response. Get the optional redirect
   URI with `TransferEvent.Rejected.redirectUri`. When non-null, the application should redirect
   the user to the verifier's page. This is used for the OpenId4VP protocol.
9. `TransferEvent.Disconnected`: The devices are disconnected.
10. `TransferEvent.Error`: An error occurred. Get the `Throwable` error with
    `TransferEvent.Error.error`.

The following example demonstrates how to attach a `TransferEvent.Listener` to the
`TransferManager`.
It also demonstrates how to handle the different events. `generateResponse` is a suspend function,
so the example calls it from a coroutine (`scope`, e.g. `lifecycleScope`).

```kotlin
transferManager.addTransferEventListener { event ->
    when (event) {
        is TransferEvent.QrEngagementReady -> {
            // Qr code is ready to be displayed
            val qrCodeBitmap = event.qrCode.asBitmap(size = 800)
            // or
            val qrCodeView = event.qrCode.asView(context, size = 800)
        }

        TransferEvent.Connecting -> {
            // Informational event that devices are connecting
        }

        TransferEvent.Connected -> {
            // Informational event that the transfer has been connected
        }

        is TransferEvent.RequestReceived -> scope.launch {
            try {
                // Assuming DeviceRequest is the request type (ISO 18013-5).
                val processedRequest = event.processedRequest.getOrThrow() as ProcessedDeviceRequest

                // Verifier identity & trust verdict — single source of truth.
                val verifierName = processedRequest.trustMetadata?.displayName
                val verifierIsTrusted = processedRequest.trustMetadata != null

                // Take the ready-to-use selection — it already gathers every match the
                // wallet holds for the request. For selective (per-claim) disclosure, see
                // the "Building the disclosure selection" section.
                val selection = processedRequest.presentmentSelections.single()

                // Generate and send the response.
                val response = processedRequest.generateResponse(selection, emptyMap())
                    .getOrThrow() as DeviceResponse
                transferManager.sendResponse(response)

            } catch (e: Throwable) {
                // An error occurred
                // handle the error
            }
        }

        TransferEvent.ResponseSent -> {
            // Informational event that the response has been sent
        }
        is TransferEvent.Redirect -> {
            // A redirect is needed. Used mainly for the OpenId4VP implementation
            val redirectUri = event.redirectUri // the redirect URI
        }
        is TransferEvent.Rejected -> {
            // The verifier rejected the wallet's response (OpenId4VP)
            val redirectUri = event.redirectUri // optional redirect URI
            if (redirectUri != null) {
                // redirect the user to the verifier's page
            }
        }
        is TransferEvent.IntentToSend -> {
            // An intent is ready to be sent
            // Used mainly for the DCAPI implementation
            val intent = event.intent // the intent to send.
        }
        TransferEvent.Disconnected -> {
            // Informational event that device has been disconnected
        }
        is TransferEvent.Error -> {
            // An error occurred
            val cause = event.error
        }
    }
}
```

### Initiating transfer

Transfer Manager provides the following methods for enabling device engagement and initiating the
transfer:

1. Scanning QR code
2. Using NFC

These engagement methods offer seamless device pairing and data transfer initiation.

#### Using QR Code

With the `TransferManager` instance created, you can initiate the transfer with QR code by calling
the `TransferManager.startQrEngagement()` method. The method initiates the transfer process and
triggers the `TransferEvent.QrEngagementReady` event when the QR code is ready to be displayed.

#### Using NFC

To use NFC, you must create a service that extends the abstract `NfcEngagementService` and override
the `NfcEngagementService.transferManager` property.

For example:

```kotlin
package com.example.myapp

import eu.europa.ec.eudi.iso18013.transfer.engagement.NfcEngagementService

class NfcEngagementServiceImpl : NfcEngagementService() {
    override val transferManager: TransferManager
        get() = TODO("Return the transfer manager here")
}
```

Then add the service to your application's manifest file, like shown below:

```xml

<application>
    <!-- rest of manifest -->
    <service android:exported="true" android:label="@string/nfc_engagement_service_desc"
        android:name="com.example.myapp.NfcEngagementServiceImpl"
        android:permission="android.permission.BIND_NFC_SERVICE">
        <intent-filter>
            <action android:name="android.nfc.action.NDEF_DISCOVERED" />
            <action android:name="android.nfc.cardemulation.action.HOST_APDU_SERVICE" />
        </intent-filter>

        <!-- the following "@xml/nfc_engagement_apdu_service" in meta-data is provided by the library -->
        <meta-data android:name="android.nfc.cardemulation.host_apdu_service"
            android:resource="@xml/nfc_engagement_apdu_service" />
    </service>

</application>
```

You can enable or disable the NFC device engagement in your app by calling the
`NfcEngagementService.enable()` and `NfcEngagementService.disable()` methods.

In the example below, the NFC device engagement is enabled when activity is resumed and disabled
when the activity is paused.

```kotlin
import androidx.appcompat.app.AppCompatActivity
import eu.europa.ec.eudi.iso18013.transfer.engagement.NfcEngagementService

class MainActivity : AppCompatActivity() {

    override fun onResume() {
        super.onResume()
        NfcEngagementService.enable(this)
    }

    override fun onPause() {
        super.onPause()
        NfcEngagementService.disable(this)
    }
}
```

Optionally, in the `NfcEngagementService.enable()` method you can define your class that implements
the abstract `NfcEngagementService`.

For example:

```kotlin
 NfcEngagementService.enable(this, NfcEngagementServiceImpl::class.java)
```

This way, you can define the `NfcEngagementServiceImpl` service to be preferred while this activity
is in the foreground.

### Receiving a request and sending a response

When a request is received, the `TransferManager` triggers `TransferEvent.RequestReceived`.
The event carries the processed request and the original raw request bytes.

A successful `ProcessedDeviceRequest` exposes five pieces of state that drive consent and
response generation:

- **`presentmentData: PresentmentData`** — the candidate credentials that satisfy the
  verifier's request, as one use case per `DocRequest`. The wallet UI typically lets the
  user pick and confirm what to share.
- **`presentmentSelections: List<PresentmentSelection>`** — ready-to-use
  selection variants the consent UI can render directly. Each entry is one disclosable
  combination. Currently, for ISO 18013-5 the list has a single entry that contains
  every match the wallet holds for the request; the consent UI typically lets the user
  select which credentials to share before the selection is passed to `generateResponse`.
- **`requester: Requester`** — who is asking (`requesterIdentities`, each with the X.509
  certificate chain of a reader signer).
- **`trustMetadata: TrustMetadata?`** — `null` when the requester isn't trust-verified;
  otherwise carries `displayName` (the common name of the trusted reader certificate) for the UI.
  `trustMetadata != null` means that the requester is trusted.
- **`wrpRegistration: WrpRegistrationInfo?`** — the relying party registration information
  resolved for the request; `null` when no `WrpRegistrationValidator` is configured.

The response is produced via
`ProcessedDeviceRequest.generateResponse(selection, keyUnlockData)`:

- `selection: PresentmentSelection` — the user's confirmed picks. Each entry is
  a `PresentmentCredentialMatch` whose `claims` map carries the (filtered)
  data elements to disclose.
- `keyUnlockData: Map<String, KeyUnlockData>` — per-credential unlock data, keyed by
  `match.credential.identifier`. Pass an empty map when no key unlock is required.

Finally, the wire response is sent with `TransferManager.sendResponse(response)`.

> **Note:** Each session supports a single request-response cycle. Sending a response
> terminates the presentation session; start a new session to perform another exchange.
> This is conformant with ISO/IEC 18013-5:2021 §9.1.1.4, which makes additional exchanges optional, not required.

#### Inspecting the request

```kotlin
val processedRequest = event.processedRequest.getOrThrow() as ProcessedDeviceRequest

// Verifier identity & trust
val verifierName = processedRequest.trustMetadata?.displayName     // null if not trusted
val verifierIsTrusted = processedRequest.trustMetadata != null
val requesterCertChains = processedRequest.requester.requesterIdentities
    .map { it.certChain }                                          // empty if no reader auth

// Get every match the wallet has for the request. For ISO 18013-5 the list contains
// a single choice that already gathers them all.
val matches: List<PresentmentCredentialMatch> =
    processedRequest.presentmentSelections.single().matches
```

> **ℹ️ Soft matching**: a candidate credential appears in the matches list if it has
> **at least one** of the verifier's requested data elements. Missing elements are silently
> omitted from `match.claims`. The response may therefore be a partial disclosure.
>
> For an mDL (`org.iso.18013.5.1.mDL`), a requested `age_over_NN` element is matched with the
> age attestation that ISO/IEC 18013-5 §7.2.5 selects, and `match.claims` has the name of that
> attestation. For example, for `age_over_20`, an mDL with `age_over_18` and `age_over_21` set to
> true gives `age_over_21`. When two requested elements give the same attestation, `match.claims`
> has it once.

#### Building the disclosure selection

The simplest path is to use `processedRequest.presentmentSelections.single()` directly —
it already gathers every match the wallet has for the request. Walk `presentmentData`
yourself only when you need fine-grained per-match decisions before building the selection.

For full disclosure (the user agrees to share everything that matched), just wrap the
chosen match in a selection:

```kotlin
val fullDisclosure = PresentmentSelection(matches = listOf(matches.first()))
```

For **selective disclosure** (the user picks a subset of the matched claims), narrow the
`match.claims` map with `match.copy`:

```kotlin
val userPickedElements = setOf("given_name", "family_name")
val narrowedMatch = matches.first().copy(
    claims = matches.first().claims.filterKeys { req ->
        req is MdocRequestedClaim && req.dataElementName in userPickedElements
    }
)
val selectiveDisclosure = PresentmentSelection(matches = listOf(narrowedMatch))
```

The response generator will only sign over the claims that survive this filter.

#### Handling locked credentials

If the credential's signing key requires unlocking (e.g. PIN-protected), provide a
`KeyUnlockData` keyed by `match.credential.identifier`:

```kotlin
val match = matches.first()
val credential = match.credential as SecureAreaBoundCredential
val keyUnlockData: Map<String, KeyUnlockData> = mapOf(
    credential.identifier to SoftwareKeyUnlockData(
        secureArea = credential.secureArea as SoftwareSecureArea,
        alias = credential.alias,
        passphrase = "1234"
    )
)
val selection = PresentmentSelection(matches = listOf(match))

val response = processedRequest.generateResponse(selection, keyUnlockData)
    .getOrThrow() as DeviceResponse
```

When no key unlock is needed, pass `emptyMap()`.

#### Sending the response

```kotlin
val response = processedRequest.generateResponse(selection, emptyMap())
    .getOrThrow() as DeviceResponse
transferManager.sendResponse(response)
```

#### Error handling

`generateResponse(...)` can fail when the inputs or wallet state don't satisfy the contract.
The failure is wrapped in `ResponseResult.Failure`; common causes:

| Throwable                       | When it is raised                                                                                                                          |
|---------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------|
| `IllegalArgumentException`      | ISO 18013-5 mDL constraint violated — e.g. more than two `age_over_NN` claims selected for disclosure from the `org.iso.18013.5.1` namespace. |
| `KeyLockedException`            | The credential's signing key is locked and the matching entry in `keyUnlockData` is missing or its passphrase is wrong.                    |
| `IllegalStateException`         | Internal invariant violated — typically credential data that could not be decoded, or a multipaz API contract not met.                     |

Use `result.toKotlinResult()` to convert the result to Kotlin's `Result<ResponseResult.Success>`
if you prefer the standard fold/onSuccess plumbing.

#### End-to-end example

```kotlin
transferManager.addTransferEventListener { event ->
    when (event) {
        is TransferEvent.RequestReceived -> scope.launch {
            try {
                // DeviceRequest assumed is received
                val processedRequest = event.processedRequest.getOrThrow() as ProcessedDeviceRequest

                // Display verifier info to the user before consent.
                val verifierName = processedRequest.trustMetadata?.displayName

                // Get every match the wallet has and surface them to the consent UI.
                val matches = processedRequest.presentmentSelections.single().matches

                // After the user confirms (here: a single match, locked key, software unlock).
                val match = matches.first()
                val selection = PresentmentSelection(matches = listOf(match))
                val credential = match.credential as SecureAreaBoundCredential
                val keyUnlockData = mapOf(
                    credential.identifier to SoftwareKeyUnlockData(
                        secureArea = credential.secureArea as SoftwareSecureArea,
                        alias = credential.alias,
                        passphrase = "passphrase_from_ui"
                    )
                )

                val response = processedRequest.generateResponse(selection, keyUnlockData)
                    .getOrThrow() as DeviceResponse
                transferManager.sendResponse(response)

            } catch (e: Throwable) {
                // Handle the error — see "Error handling" above for the common types.
            }
        }

        else -> {
            // ... rest of the events
        }
    }
}
```

### Reader authentication

Reader authentication is a critical security component that verifies the authenticity and trustworthiness of the verifier (reader) device before sharing any personal data. It ensures that only legitimate and authorized entities can request and receive sensitive document information.

The library performs three key verification steps:

1. **Certificate Path Validation**: Validates the complete certificate chain from the reader's certificate up to a trusted root certificate, ensuring a chain of trust is established.

2. **Certificate Profile Validation**: Examines multiple attributes and constraints defined in the certificate to ensure it meets predefined security criteria, including:
   - Key Usage validation
   - Extended Key Usage validation
   - Validity period verification
   - Critical extensions check
   - Mandatory extensions verification
   - Authority Key Identifier validation
   - Subject Key Identifier validation
   - Common Name verification
   - Signature algorithm verification

3. **Certificate Revocation Checking**: The library checks if certificates in the chain have been revoked using CRL distribution points. Revocation checking uses Java's `PKIXRevocationChecker` which verifies CRL signatures, rejects expired CRLs, and checks all certificates in the chain (not just the leaf). The default policy is strict `HardFail`, which rejects certificates when they are revoked or when the revocation status cannot be determined. This can be configured via `RevocationPolicy`.

#### Default Implementation

By default, the library provides a standard implementation of the `ReaderTrustStore` interface through `ReaderTrustStoreImpl`, which performs certificate path and profile validation. Revocation checking defaults to `HardFail` unless explicitly configured:

```kotlin
// Create a default ReaderTrustStore with your trusted certificates
val readerTrustStore = ReaderTrustStore.getDefault(
    trustedCertificates = listOf(
        // List your trusted root certificates here
        trustedRootCertificate1,
        trustedRootCertificate2
    )
)

// Pass the trust store in the reader authentication policy
transferManager = TransferManager.getDefault(
    context = context,
    documentManager = documentManager,
    retrievalMethods = retrievalMethods,
    readerAuthPolicy = ReaderAuthPolicy.EnforceIfPresent(readerTrustStore)
)
```

To override the default revocation policy, pass a `RevocationPolicy`:

```kotlin
// NoCheck: skip revocation checking entirely
val readerTrustStore = ReaderTrustStore.getDefault(
    trustedCertificates = trustedCertificates,
    revocationPolicy = RevocationPolicy.NoCheck
)

// SoftFail: reject if certificate is revoked, but tolerate CRL unavailability
val readerTrustStore = ReaderTrustStore.getDefault(
    trustedCertificates = trustedCertificates,
    revocationPolicy = RevocationPolicy.SoftFail
)
```

To supply the CRLs instead of downloading them on every validation, for example from a cache,
create `ReaderTrustStoreImpl` with a `CrlSource`. A missing CRL is then not downloaded: under
`HardFail` the path is rejected, and under `SoftFail` it is accepted only when the signer is the only
certificate without a CRL and no supplied CRL of its issuer lists it as revoked. See
`validateCertificationPath` for the details.

```kotlin
val readerTrustStore = ReaderTrustStoreImpl(
    trustedCertificates = trustedCertificates,
    profileValidation = ProfileValidation.DEFAULT,
    revocationPolicy = RevocationPolicy.HardFail,
    crlSource = CrlSource { certificationPath, trustAnchor, trustedCertificates ->
        // The app's own CRLs for the path, for example from its own cache
        appCrlsFor(certificationPath)
    },
)
```

The library's `CrlCache` is a `CrlSource` that downloads the CRLs from the certificates' distribution
points and keeps them, in memory or in a `CrlStore`. It serves only the CRLs that the platform would
use, by the same rules as `validateCertificationPath`. See `CrlCache` for the details.

```kotlin
val readerTrustStore = ReaderTrustStoreImpl(
    trustedCertificates = trustedCertificates,
    profileValidation = ProfileValidation.DEFAULT,
    revocationPolicy = RevocationPolicy.HardFail,
    crlSource = CrlCache(),
)
```

To bound the time of a validation, pass `revocationCheckTimeout`. The validation then runs on a
worker thread; at most four validations run at once, across all trust stores, and the others wait
within their bound. When the bound is exceeded, it fails, except under `SoftFail` without a
`CrlSource`, where a path that is valid without revocation checking is accepted as with an
unavailable CRL. See `ReaderTrustStoreImpl` for the details.

```kotlin
val readerTrustStore = ReaderTrustStoreImpl(
    trustedCertificates = trustedCertificates,
    profileValidation = ProfileValidation.DEFAULT,
    revocationPolicy = RevocationPolicy.SoftFail,
    crlSource = null,
    revocationCheckTimeout = 10.seconds,
)
```

#### Reader Authentication Enforcement Policy

The `ReaderAuthPolicy` controls how reader-authentication results gate response generation in
`ProcessedDeviceRequest.generateResponse()`. The enforcing policies carry the `ReaderTrustStore`
used to validate the reader certificate chains. The verdict is **all-or-nothing per request**: when a
policy is violated, the response is an empty `DeviceResponse` with status `STATUS_GENERAL_ERROR`
and no signed documents.

An ISO 18013-5 request is authenticated in one of two ways:

- **`readerAuthAll`** (2nd edition): one or more signatures, each covering the whole request. The
  request is trust-verified when every signature verifies and at least one of them is trusted. The
  `readerAuth` of each `DocRequest` is then only checked to verify.
- **`readerAuth` on each `DocRequest`**: each signature covers only its own `DocRequest`. The
  request is trust-verified only when every `DocRequest` is signed, every signature verifies and
  every signer is trusted. Reader authentication fails when a signer is not trusted, wherever that
  `DocRequest` is in the request.

Every reader signature must verify: when one does not, `process()` returns
`ProcessedRequest.Failure` with `SignatureVerificationException`, under every policy.

`trustMetadata != null` means that the request is trust-verified. `requester.requesterIdentities`
contains one identity for each `readerAuthAll` signature or, without `readerAuthAll`, one for each
distinct `DocRequest` signer. The registration certificate is checked against the access
certificate of a trusted reader that signs the whole request; without one, it is not bound to the
requester. See [READER_AUTHENTICATION.md](../READER_AUTHENTICATION.md) for examples.

Three policies are available:

| Policy | Behavior |
|---|---|
| `ReaderAuthPolicy.DoNotEnforce()` | The response is always produced regardless of reader-auth state. An optional `ReaderTrustStore` can be provided for trust evaluation without gating disclosure. |
| `ReaderAuthPolicy.EnforceIfPresent(readerTrustStore)` | When reader authentication is present but not trusted, an empty `STATUS_GENERAL_ERROR` response is returned. Requests without any reader auth, or with only some `DocRequest`s signed by trusted readers, are allowed through with `trustMetadata == null`. |
| `ReaderAuthPolicy.AlwaysRequire(readerTrustStore)` | The request must be trust-verified (`trustMetadata != null`); otherwise an empty `STATUS_GENERAL_ERROR` response is returned. |

The policy is required when creating the `TransferManager`:

```kotlin
val transferManager = TransferManager.getDefault(
    context = context,
    documentManager = documentManager,
    readerAuthPolicy = ReaderAuthPolicy.AlwaysRequire(readerTrustStore), // strictest mode
)
```

Or using the builder:

```kotlin
val transferManager = TransferManagerImpl.Builder(context)
    .documentManager(documentManager)
    .readerAuthPolicy(ReaderAuthPolicy.AlwaysRequire(readerTrustStore))
    .build()
```

#### Custom Implementation

For advanced use cases, you can create your own custom implementation of the `ReaderTrustStore` interface:

```kotlin
class CustomReaderTrustStore(
    private val trustedCertificates: List<X509Certificate>
) : ReaderTrustStore {

    override fun createCertificationTrustPath(chain: List<X509Certificate>): List<X509Certificate>? {
        // Your custom implementation for creating trust path
        // Return the certification path or null if no path can be created
    }

    override fun validateCertificationTrustPath(chainToDocumentSigner: List<X509Certificate>): Boolean {
        // Your custom validation logic
        // Return true if the certification path is valid, false otherwise
    }
}

// Use your custom implementation
val customTrustStore = CustomReaderTrustStore(trustedCertificates)
val readerAuthPolicy = ReaderAuthPolicy.EnforceIfPresent(customTrustStore) // pass it to TransferManager.getDefault(...)
```

You can also implement custom profile validations by implementing the `ProfileValidation` interface and providing it to the `ReaderTrustStoreImpl`:

```kotlin
class CustomProfileValidation : ProfileValidation {
    override fun validate(chain: List<X509Certificate>, trustCA: X509Certificate): Boolean {
        // Your custom validation logic
        return true
    }
}

// Create a ReaderTrustStoreImpl with custom profile validation
val customValidation = CustomProfileValidation()
val readerTrustStore = ReaderTrustStoreImpl(
    trustedCertificates = trustedCertificates,
    profileValidation = customValidation
)
```

Reader-authentication state is exposed on `ProcessedDeviceRequest` through two complementary
properties:

- **`requester: Requester`** — identifies who is asking. `requester.requesterIdentities` contains
  the reader identities, each with the X.509 chain the verifier presented (empty if no reader auth
  was provided); `requester.appId` and `requester.origin` are not set for ISO 18013-5 requests.
- **`trustMetadata: TrustMetadata?`** — present (non-null) when the request is fully trust-verified.
  Carries `displayName` (the common name of the trusted reader certificate) for the consent UI.

```kotlin
is TransferEvent.RequestReceived -> {
    val processedRequest = event.processedRequest.getOrThrow() as ProcessedDeviceRequest

    val requester = processedRequest.requester
    val trustMetadata = processedRequest.trustMetadata

    when {
        trustMetadata != null -> {
            // Trusted reader — display name
            val verifierName = trustMetadata.displayName
            // Proceed with the trusted reader
        }
        requester.requesterIdentities.isNotEmpty() -> {
            // Reader auth was provided but the request is not trust-verified
            // (untrusted signer, or not every DocRequest signed).
            // Handle as untrusted — typically warn the user before disclosing.
        }
        else -> {
            // Anonymous request — no reader auth attempted.
            // Treat as untrusted; some deployments may still allow disclosure here.
        }
    }
}
```

### Zero-Knowledge Proof Support

The library supports Zero-Knowledge Proof (ZKP) systems for selective disclosure. When configured,
the wallet can generate ZK proofs instead of disclosing raw document data, providing enhanced privacy.

To enable ZKP support, provide a `ZkSystemRepository` and optionally configure the `ZkResponsePolicy`:

```kotlin
val transferManager = TransferManager.getDefault(
    context = context,
    documentManager = documentManager,
    readerAuthPolicy = ReaderAuthPolicy.EnforceIfPresent(readerTrustStore),
    zkSystemRepository = zkSystemRepository,
    zkResponsePolicy = ZkResponsePolicy.Strict,
)
```

The `ZkResponsePolicy` determines behavior when ZK proof generation fails:

| Policy | Behavior |
|--------|----------|
| `ZkResponsePolicy.Strict` | Response generation fails with `ResponseResult.Failure` (default). |
| `ZkResponsePolicy.FallbackToFullDisclosure` | Falls back to sending the full document. |

Integrators using `EudiWalletConfig` can set the policy via `configureZkp(zkSystemRepository, zkResponsePolicy)`.

When a ZK proof is successfully generated, the credential is **not consumed** — the credential policy
(e.g., one-time-use limits) is not applied, since the actual credential key is never sent to the
verifier. Credential consumption only occurs when the full document is disclosed (regular path or
fallback).

## How to contribute

We welcome contributions to this project. To ensure that the process is smooth for everyone
involved, follow the guidelines found in [CONTRIBUTING.md](../CONTRIBUTING.md).

## License

### Third-party component licenses

See [licenses.md](../licenses.md) for details.

### License details

Copyright (c) 2023 European Commission

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
