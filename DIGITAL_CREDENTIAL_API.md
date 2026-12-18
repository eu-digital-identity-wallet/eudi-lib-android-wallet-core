# Digital Credential API

The **EUDI Wallet Core** library includes support for the [Digital Credential API](https://w3c-fedid.github.io/digital-credentials/).

DCAPI supports two protocol families:

- **`org-iso-mdoc`** — ISO mdoc presentation, according to the [ISO/IEC TS 18013-7:2025](https://www.iso.org/standard/91154.html) **Annex C** (MSO mdoc documents).
- **[OpenID4VP 1.0 over the Digital Credential API](https://openid.net/specs/openid-4-verifiable-presentations-1_0.html#appendix-A)** — `openid4vp-v1-signed` and `openid4vp-v1-unsigned` (MSO mdoc and SD-JWT VC documents).

You choose which protocols the wallet accepts through the configuration described below.

> **Note:** DCAPI is **disabled by default**. You can enable it in your application by following the steps below.

## Enabling the Digital Credential API

### Add the runtime dependency

To enable DCAPI, add the following dependency to your app:

```groovy
dependencies {
    // Required only if DCAPI is enabled
    implementation "androidx.credentials.registry:registry-provider-play-services:1.0.0-alpha04"
}
```

Without this dependency, DCAPI registration fails at runtime
with the error `"no provider dependencies found - please ensure the desired provider dependencies are added"`.

#### Why you need to add this dependency

DCAPI registration relies on the AndroidX Credentials Registry, and the
`registry-provider-play-services` artifact is currently the only runtime
provider available — without it, DCAPI cannot function.

This artifact pulls in Google Play Services (GMS), which is not available
on every Android device.

For this reason `eudi-lib-android-wallet-core` does **not** bundle the
provider as a transitive dependency. Each consuming wallet is free to
decide whether to support DCAPI based on its target distribution:

- **GMS-enabled distributions** (e.g., apps shipped via Google Play): add
  the dependency to enable DCAPI alongside all other wallet-core features.
- **Non-GMS distributions** (e.g., **GrapheneOS**, AOSP-based government
  builds): omit the dependency. DCAPI will not function,
  but every other wallet-core capability — OpenID4VCI issuance, OpenID4VP
  remote presentation, BLE/NFC proximity presentation —
  continues to work normally.

### Register the Intent

In the application's `AndroidManifest.xml` file define an Activity to listen the
`androidx.credentials.registry.provider.action.GET_CREDENTIAL` intent filter:

```xml
<activity
    android:name=".MainActivity"
    android:exported="true">

    <intent-filter>
        <action android:name="android.intent.action.MAIN" />
        <category android:name="android.intent.category.LAUNCHER" />
    </intent-filter>

    <!--Required for DCAPI -->
    <intent-filter>
        <action android:name="androidx.credentials.registry.provider.action.GET_CREDENTIAL" />
        <action android:name="androidx.identitycredentials.action.GET_CREDENTIALS" />

        <category android:name="android.intent.category.DEFAULT" />
    </intent-filter>

</activity>
```

### Configure the EudiWallet

Configure and initialize the `EudiWallet` with DCAPI enabled. At least one supported protocol must
be declared via `withSupportedProtocols(...)`:

```kotlin
val config = EudiWalletConfig()
    .configureDCAPI {
        withEnabled(true) // Enable DCAPI, by default it is disabled
        withSupportedProtocols(DCAPIProtocol.ISO_MDOC) // at least one protocol is required
    }
// ... Rest of your configurations


// Initialize the EudiWallet with the configuration
val eudiWallet = EudiWallet(context, config)
```

#### Supported protocols

The DCAPI protocols the wallet processes are declared with `withSupportedProtocols(...)`, using the
`DCAPIProtocol` enum:

- `DCAPIProtocol.ISO_MDOC` — ISO mdoc (`org-iso-mdoc`).
- `DCAPIProtocol.OPENID4VP_V1_SIGNED` — OpenID4VP 1.0, signed request.
- `DCAPIProtocol.OPENID4VP_V1_UNSIGNED` — OpenID4VP 1.0, unsigned request.

> **Note:** Declaring at least one protocol is mandatory when DCAPI is enabled. Enabling DCAPI
> without `withSupportedProtocols(...)` fails at configuration time. A request for a protocol that
> is not declared here is rejected.

Enabling an OpenID4VP protocol additionally requires the wallet's OpenID4VP configuration to be set
via `configureOpenId4Vp { ... }` (see [Initialize the library](README.md#initialize-the-library));
otherwise configuration fails. OpenID4VP over the DCAPI reuses that configuration.

Document formats follow the enabled protocols:

- **MSO mdoc** documents are presented over `org-iso-mdoc` and OpenID4VP.
- **SD-JWT VC** documents are presented over OpenID4VP only, so they are offered to verifiers only
  when an OpenID4VP protocol is enabled.

Example enabling both ISO mdoc and OpenID4VP:

```kotlin
val config = EudiWalletConfig()
    .configureOpenId4Vp {
        // OpenID4VP configuration — required when an OpenID4VP protocol is enabled
    }
    .configureDCAPI {
        withEnabled(true)
        withSupportedProtocols(
            DCAPIProtocol.ISO_MDOC,
            DCAPIProtocol.OPENID4VP_V1_SIGNED,
            DCAPIProtocol.OPENID4VP_V1_UNSIGNED,
        )
    }
```

In the `DCAPIConfig` you can also set up your own allowlist of privileged user agents
(typically web browsers) that the wallet trusts to deliver a website's origin on its
behalf. This allowlist is **not** for native verifier apps — those are handled
separately via the [App origin](#app-origin-native-android-verifiers) mechanism
described below.

The allowlist is provided as a JSON file in the following format:

```json
{"apps": [
  {
    "type": "android",
    "info": {
      "package_name": "com.example.app",
      "signatures" : [
        {"build": "release",
          "cert_fingerprint_sha256": "59:0D:2D:7B:33:6A:BD:FB:54:CD:3D:8B:36:8C:5C:3A:7D:22:67:5A:9A:85:9A:6A:65:47:FD:4C:8A:7C:30:32"
        },
        {"build": "userdebug",
          "cert_fingerprint_sha256": "59:0D:2D:7B:33:6A:BD:FB:54:CD:3D:8B:36:8C:5C:3A:7D:22:67:5A:9A:85:9A:6A:65:47:FD:4C:8A:7C:30:32"
        }]
    }
  }
]}
```

You can provide it as a JSON String in the `DCAPIConfig`:

```kotlin
val config = EudiWalletConfig()
    .configureDCAPI {
        withEnabled(true) // Enable DCAPI
        withSupportedProtocols(DCAPIProtocol.ISO_MDOC) // at least one protocol is required
        withPrivilegedAllowlist(customAllowListJson) // Override the bundled default allowlist
    }
```

Optionally, you can provide your own implementation of `DCAPIRegistration` to handle the
registration of credentials:

```kotlin
val customWallet = EudiWallet(context, config) {
    // custom DCAPIRegistration implementation
    withDCAPIRegistration(myCustomDCAPIRegistration())
}
```

#### Data registered with Credential Manager

The wallet registers its documents with Android Credential Manager, which runs a matcher over this
registration to decide which documents the credential picker offers for a request. The library
includes this matcher, from multipaz v0.103.0.
`withRegisteredData(...)` selects what is registered for each document. It has two values:

| `DCAPIRegisteredData` | What is registered for each document | What the picker offers | What the picker shows |
|---|---|---|---|
| `TYPES_ONLY` | The document type (`docType` or `vct`), the document name, the issuer logo, and the claim names that the issuer declares for the document type. No claims of the document and no values. | Every document of the requested type, also when it does not have a requested claim or value. | The requested claims by name, without values. |
| `TYPES_AND_ATTRIBUTES` (default) | The document type, the document name, the issuer logo, and every claim of the document with its value. | Only the documents that have the requested claims and match the requested `values`. For an `org-iso-mdoc` request of version 1.0, one requested element is enough. | The requested claims with their values. |

With both values, the registration also has the protocols each document is offered over and the
signature algorithms of its credentials, which the picker compares with the `vp_formats_supported` of
the verifier.

**`TYPES_AND_ATTRIBUTES` is the default**, so that the picker offers only the documents that have the
requested claims and values. It does not follow OIDFVP-HAIP-ADD-API-01 and ISO/IEC 18013-ADD-API-01 of
Commission Implementing Regulation (EU) 2026/1731. These requirements state that the wallet discloses
the types of the stored attestations to the mediating API, but "shall not disclose the attributes and
their values". **A wallet that follows these requirements sets `TYPES_ONLY`.** With `TYPES_ONLY` the
picker can offer a document that does not satisfy the request, see
[When the selected document does not satisfy the request](#when-the-selected-document-does-not-satisfy-the-request).

With `TYPES_ONLY`, the claim names come from the claim metadata that the issuer published for the
document type (`IssuerMetadata.claims`): every claim the issuer declares for the type, whether the
document has it or not. They do not show which claims a document has. When the issuer published no
claim metadata, the picker shows the claim identifiers of the request (for example `family_name`).

To register only the types:

```kotlin
val config = EudiWalletConfig()
    .configureDCAPI {
        withEnabled(true)
        withSupportedProtocols(DCAPIProtocol.OPENID4VP_V1_SIGNED)
        withRegisteredData(DCAPIRegisteredData.TYPES_ONLY) // default: TYPES_AND_ATTRIBUTES
    }
```

#### When the selected document does not satisfy the request

With `TYPES_ONLY` the picker knows the type of each document, but not its claims. **A document can
therefore appear in the picker and still not satisfy the request**, because it does not have a
requested claim, or because its value is not one of the requested `values`. The wallet checks this
only after the user selects the document.

For example, a verifier requests the `birthdate` of a PID over OpenID4VP. The wallet has two PIDs, and
only the second has a `birthdate`:

| The user selects | `TYPES_ONLY` | `TYPES_AND_ATTRIBUTES` |
|---|---|---|
| the first PID | It is in the picker. After the selection, the request fails with an error that carries the second PID as an alternative. | It is not in the picker. |
| the second PID | It is in the picker. The wallet continues with it. | It is in the picker. The wallet continues with it. |

The wallet does not replace the selected document by itself. `TransferEvent.RequestReceived` then has
a `RequestProcessor.ProcessedRequest.Failure`, which `event.processedRequest.getOrThrow()` throws, and
no response is created. A request with `transaction_data` can also fail with an
`OpenId4VpRequestException`, when no matching document of the wallet can authorize the transaction.

- When other documents of the wallet satisfy the request, the error is a
  `SelectedDocumentMismatchException`, a subclass of `DCAPIException`. Its `alternatives` is the
  request processed with all the documents of the wallet that match it. The app can show the error, or
  ask the user whether to continue with another document and then show `alternatives` on its consent
  screen, like any processed request.
- Otherwise the error is a `DCAPIException`. The app tells the user that the selected document cannot
  be used for this request.

```kotlin
val error = (event.processedRequest as? RequestProcessor.ProcessedRequest.Failure)?.error
if (error is SelectedDocumentMismatchException) {
    // Ask the user whether to continue with another document, then show
    // error.alternatives?.presentmentSelections on the consent screen.
}
```

When the error is a `SelectedDocumentMismatchException`, the transaction log records the request as
not completed, with the error as the reason. When the app continues with `alternatives` and sends the
response, the entry becomes completed.

If the app returns the error with `DCAPIException.toIntent()`, the verifier receives its message and
learns that the user has a document of the requested type that does not satisfy the request.

The request fails in these cases:

- **OpenID4VP:** a required credential of the request is not satisfied by the selected documents, or
  none of the selected documents matches the request. A selected document that does not match is left
  out when the others satisfy the request, for example when it is for an optional `credential_sets`
  entry.
- **ISO mdoc (`org-iso-mdoc`):** none of the selected documents has a requested element. When a
  document has only some of the requested elements, the wallet continues with those.

With `TYPES_AND_ATTRIBUTES` the same check applies, but it rarely fails, because the picker has already
compared the claims. It fails, for example, when the selected document expired after it was
registered.

#### Updating the registration

The library registers the documents again only when a document is stored, for example after an
issuance or a reissuance, or deleted. After an app update, or a change of `withRegisteredData(...)`
or `withSupportedProtocols(...)`, the registration stays the same until a document is stored or
deleted. For example, after an update from a version that registered the claims, Credential Manager
still has the claims with their values, also when the setting is now `TYPES_ONLY`.

If the app wants to update the registration before that, it calls `registerCredentials()` from a
coroutine:

```kotlin
suspend fun updateDCAPIRegistration(context: Context, wallet: EudiWallet) {
    val dcapiConfig = wallet.config.dcapiConfig?.takeIf { it.enabled } ?: return
    DefaultDCAPIRegistration(
        context = context,
        documentManager = wallet,
        supportedProtocols = dcapiConfig.supportedProtocols.toList(),
        registeredData = dcapiConfig.registeredData,
    ).registerCredentials()
}
```

An app that sets its own `DCAPIRegistration` with `withDCAPIRegistration(...)` calls
`registerCredentials()` of that one instead.

### Verifier Origin Handling

When the wallet receives a DCAPI request, it must determine the **origin** of the verifier and bind
it into the session transcript: for `org-iso-mdoc` according to ISO/IEC TS 18013-7:2025 **Annex C**,
and for OpenID4VP according to [OpenID4VP 1.0, §B.2.6](https://openid.net/specs/openid-4-verifiable-presentations-1_0.html#appendix-B.2.6), where the session transcript applies to **mdoc** documents only.

#### Web origin (privileged user agents)

When the request is delivered through a privileged user agent — typically a trusted
web browser acting on behalf of a website — the user agent provides the website's
origin via the Android Credential Manager API. The wallet retrieves it through
`CallingAppInfo.getOrigin(privilegedAllowlist)`, which returns the web origin
(e.g. `https://verifier.example.com`) only when the caller's package name and
signing certificate match an entry in the configured allowlist.

To register additional privileged user agents, provide a custom allowlist JSON via
`DCAPIConfig.withPrivilegedAllowlist(...)` as shown above.

#### App origin (native Android verifiers)

For native Android verifier apps, the wallet derives the origin from the calling app's
signing certificate, `CallingAppInfo.signingInfoCompat.signingCertificateHistory[0]`, in
the following form:

```
android:apk-key-hash:<encoded SHA 256 fingerprint>
```

See for more details [here](https://developer.android.com/identity/digital-credentials/credential-holder/credential-holder#check-verifier-origin).

**Note:** For interoperability, a native Android verifier app must use the same origin value in its
session transcript.

### Starting the DCAPI Presentation

Call the `startDCAPIPresentation` by passing the `Intent`, e.g.:

```kotlin
fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

    // Initialize EudiWallet
    val eudiWallet = EudiWallet(context, config)

    // Handle the intent for Digital Credential API
    eudiWallet.startDCAPIPresentation(intent)

}
```
This method will handle the intent and start the DCAPI presentation process, if it contains a valid DCAPI Request.

### Handling the Transfer Events

Attach a `TransferEvent.Listener` to handle the events during the DCAPI presentation:

```kotlin
eudiWallet.addTransferEventListener { event ->
    when (event) {
        is TransferEvent.RequestReceived -> try {
            // get the processed request — Success carries presentmentData / requester /
            // trustMetadata; Failure carries the error
            val success = event.processedRequest.getOrThrow()
                as RequestProcessor.ProcessedRequest.Success

            // `success.presentmentSelections` contains the choices the consent UI can
            // render. They use only documents that the user selected in the OS picker.
            val choices = success.presentmentSelections

            // The index the user picked in the consent UI.
            val userSelectedIndex = 0
            val selection = choices[userSelectedIndex]
            val matches = selection.matches

            // Unlock data for the key of each matched credential, keyed by
            // `match.credential.identifier`.
            val keyUnlockData: Map<String, KeyUnlockData> = matches.mapNotNull { match ->
                val credential = match.credential as SecureAreaBoundCredential
                getDefaultKeyUnlockData(credential.secureArea, credential.alias)
                    ?.let { match.credential.identifier to it }
            }.toMap()

            // generate the response
            val response = success.generateResponse(
                selection = selection,
                keyUnlockData = keyUnlockData,
            ).getOrThrow()

            wallet.sendResponse(response)

        } catch (e: Throwable) {
            // An error occurred — handle the error
        }

        TransferEvent.IntentToSend -> {
            // The response intent is ready
            // You can send the response intent and finish the activity
            setResult(RESULT_OK, event.intent)
            finish()
        }

        is TransferEvent.Error -> {
            // An error has occurred during the Digital Credential API presentation
            // If the error is a DCAPIException, you can handle it
            // by sending the error intent and finishing the activity
            val error = event.error
            if(error is DCAPIException) {
                setResult(RESULT_OK, error.toIntent())
                finish()
            }
        }

        else -> { }
    }
}
```

During the DCAPI presentation, the application will receive various events that indicate the state
of the transfer process:

`TransferEvent.RequestReceived`: Indicates that a request has been received and processed.
The processed request can be accessed through `event.processedRequest`. On success, the
`RequestProcessor.ProcessedRequest.Success` carries `presentmentSelections` (the choices the
consent UI renders), `presentmentData` (the underlying use cases), `requester`, and `trustMetadata`.
The application picks a `PresentmentSelection` from `presentmentSelections` and
calls `success.generateResponse(...)` to produce the response. See more details in
[README](README.md#receiving-a-request-and-sending-a-response).

There can be more than one choice, for example when an OpenID4VP request has an optional
`credential_sets` entry (`"required": false`). The consent UI shows them, so that the user can leave
the optional credential out:

| The request | The user selects in the picker | `presentmentSelections` |
|---|---|---|
| a PID, and optionally an mDL | the PID and the mDL | 1. PID and mDL<br>2. PID |
| the `family_name` of a PID, and optionally its `birth_date` | the PID | 1. `family_name`<br>2. `family_name` and `birth_date` |

The choices with the most selected documents come first. In the second example both choices use the
same document. The picker may show them as two entries, but it returns only the id of the document, so
the wallet cannot tell which one the user selected. The choice without the optional credential is
then first.

`TransferEvent.IntentToSend`: Indicates that the response intent `event.intent` is ready. Then you
can send the response intent and finish the activity, as follows:

```kotlin
setResult(RESULT_OK, event.intent)
finish()
```

`TransferEvent.Error`: Indicates that an error has occurred during the DCAPI presentation.
If the `event.error` is a `DCAPIException` you can handle it by sending the error
intent `event.error.toIntent()` and finishing the activity:

```kotlin
val error = event.error
if (error is DCAPIException) {
    setResult(RESULT_OK, error.toIntent())
    finish()
}
```

## Limitations

- **Not supported:** `openid4vp-v1-multisigned` requests, and DCQL `trusted_authorities`. The picker
  offers no document for a Credential Query that has `trusted_authorities`.
- **Documents without a usable credential.** The picker does not offer a document that had no usable
  credential when it was registered, for example because all its credentials had expired or all its
  one-time credentials were used.
- **`vp_formats_supported` (OpenID4VP).** The picker does not offer a document when the
  `vp_formats_supported` of the verifier does not have its format, or has signature algorithms that
  none of its credentials uses.
- **Claims that the wallet does not send.** The picker offers the document, but the wallet does not
  send the claim when:
  - with SD-JWT VC, the request selects one element of an array or one claim of an object, and the
    issuer put the whole array or object in one Disclosure, because the wallet would also disclose
    the parts that were not requested;
  - with an mDL over `org-iso-mdoc`, the document does not have the requested `age_over_NN` element,
    also when another `age_over_NN` element gives the answer.

  When the request cannot be satisfied without the claim, it fails. See
  [When the selected document does not satisfy the request](#when-the-selected-document-does-not-satisfy-the-request).
- **What the picker shows with `TYPES_ONLY`.** The picker knows the type of each document, but not
  its claims, so it can show other claims than those in `presentmentSelections`:
  - It offers every document of the requested type, also one that does not have a requested claim
    or value. The wallet checks the claims after the selection, and the request can fail.
  - For a request with `claim_sets`, it shows the claims of the first set. After the selection, the
    wallet takes the first set that the document satisfies, which can be a later one. For example,
    the request asks for `["age_equal_or_over", "18"]`, or else for `["birthdate"]`. For a PID that
    has a `birthdate` but no `age_equal_or_over`, the picker shows the claim of the first set, and
    `presentmentSelections` has the `birthdate`.

  The app shows the user the claims of `presentmentSelections` before it sends the response.
