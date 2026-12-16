/*
 * Copyright (c) 2024-2025 European Commission
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

@file:JvmMultifileClass
package eu.europa.ec.eudi.wallet.dcapi.internal

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import androidx.core.graphics.scale
import androidx.credentials.DigitalCredential
import androidx.credentials.ExperimentalDigitalCredentialApi
import androidx.credentials.GetCredentialResponse
import androidx.credentials.GetDigitalCredentialOption
import androidx.credentials.provider.PendingIntentHandler
import androidx.credentials.provider.ProviderGetCredentialRequest
import androidx.credentials.registry.provider.selectedCredentialSet
import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentUseCaseSolution
import java.io.ByteArrayOutputStream
import java.security.MessageDigest
import java.util.Locale
import kotlin.io.encoding.ExperimentalEncodingApi
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import org.json.JSONObject
import org.multipaz.util.toBase64

private const val SHA_256_ALGORITHM = "SHA-256"

/**
 * Utility functions for DCAPI.
 */

internal fun Context.getAppName(): String = this.applicationContext.applicationInfo.loadLabel(packageManager).toString()

internal fun Context.getLocale(): Locale = this.resources.configuration.locales[0]

internal fun Context.getMatcher(fileName: String): ByteArray {
    return this.assets.open(fileName).use { stream ->
        ByteArray(stream.available()).apply {
            stream.read(this)
        }
    }
}

internal fun Context.getDefaultPrivilegedUserAgents(): String {
    return this.assets.open("privilegedUserAgents.json").use { stream ->
        stream.readBytes().decodeToString()
    }
}

internal fun Bitmap.getIconBytes(): ByteArray {
    val scaledIcon = this.scale(48, 48)
    return ByteArrayOutputStream().use { stream ->
        scaledIcon.compress(Bitmap.CompressFormat.PNG, 100, stream)
        stream.toByteArray()
    }
}

@OptIn(ExperimentalEncodingApi::class)
internal fun String.fromBase64(): ByteArray = kotlin.io.encoding.Base64.UrlSafe.withPadding(kotlin.io.encoding.Base64.PaddingOption.ABSENT_OPTIONAL).decode(this)

@OptIn(ExperimentalEncodingApi::class)
internal fun ByteArray.toBase64():  String = kotlin.io.encoding.Base64.UrlSafe.encode(this).trimEnd('=')

/**
 * Generates a session transcript for the protocol `org-iso-mdoc`,
 * according to the ISO/IEC TS 18013-7:2025 Annex C.
 *
 * SessionTranscript = [
 *    null,
 *    null,
 *    [
 *       "dcapi",
 *       dcapiInfoHash
 *     ]
 * ]
 * dcapiInfo = [Base64EncryptionInfo, SerializedOrigin]
 * SerializedOrigin = tstr
 * dcapiInfoHash = bstr
 *
 * @param encryptionInfoBase64 Base64 encoded encryption information.
 * @param origin Serialized origin of the request.
 * @return ByteArray representing the session transcript.
 */

internal fun getDCAPIIsoMdocSessionTranscript(encryptionInfoBase64: String, origin: String) : ByteArray {
    val dcapiInfo =
        CBORObject.NewArray().apply {
            Add(encryptionInfoBase64)
            Add(origin)
        }.EncodeToBytes()
    val dcapiInfoHash = MessageDigest.getInstance(SHA_256_ALGORITHM).digest(dcapiInfo)
    val dcapiIsoMdocHandover = CBORObject.NewArray().apply {
        Add(DCAPI)
        Add(dcapiInfoHash)
    }
    val sessionTranscript = CBORObject.NewArray().apply {
        Add(CBORObject.Null)
        Add(CBORObject.Null)
        Add(dcapiIsoMdocHandover)
    }
    return sessionTranscript.EncodeToBytes()
}

/**
 * Calculates the origin for a native Android app,
 * in the form "android:apk-key-hash:<encoded SHA 256 fingerprint>"
 * https://developer.android.com/identity/digital-credentials/credential-holder/credential-holder#check-verifier-origin
 *
 * @param appSigningInfo the signing information for the native Android app
 * @return the origin as a string
 */
internal fun getAppOrigin(appSigningInfo: ByteArray): String {
    val digest = MessageDigest.getInstance(SHA_256_ALGORITHM)
    val appSigningInfoHash = digest.digest(appSigningInfo).toBase64()
    return "android:apk-key-hash:$appSigningInfoHash"
}

/**
 * Resolves the verifier origin for a DC API request, per
 * https://developer.android.com/identity/digital-credentials/credential-holder/credential-holder#check-verifier-origin
 *
 * A privileged caller (e.g. a trusted browser) may act on behalf of another verifier by
 * setting an origin; [CallingAppInfo.getOrigin] returns it only when the caller's package
 * and signature match [privilegedAllowlist]. Otherwise, the request is from a native app and
 * the origin is derived from the signing certificate as `android:apk-key-hash:<sha256>`.
 */
internal fun ProviderGetCredentialRequest.resolveOrigin(privilegedAllowlist: String): String =
    callingAppInfo.getOrigin(privilegedAllowlist)
        ?: getAppOrigin(callingAppInfo.signingInfoCompat.signingCertificateHistory[0].toByteArray())

/**
 * The raw request JSON of this DC API request (the platform-provided
 * [GetDigitalCredentialOption.requestJson]), or null when the request carries no such option.
 * Intended for debug logging.
 */
@OptIn(ExperimentalDigitalCredentialApi::class)
internal fun ProviderGetCredentialRequest.requestJsonOrNull(): String? =
    (credentialOptions.firstOrNull() as? GetDigitalCredentialOption)?.requestJson

/**
 * The document ids the OS credential picker selected for this request.
 *
 * The selection is reported on [selectedCredentialSet]. Each selected entry id has the form
 * `"<credentialSetId> <documentId>"`; removing the shared [credentialSetId] prefix yields the
 * registered document id. Returns every selected id, since a single selection may cover more than
 * one document, and an empty set when nothing was selected.
 */
internal fun ProviderGetCredentialRequest.selectedDocumentIds(): Set<String> {
    val set = selectedCredentialSet ?: return emptySet()
    val prefix = set.credentialSetId
    return set.credentials
        .map { it.credentialId.removePrefix(prefix).trim() }
        .filter { it.isNotEmpty() }
        .toSet()
}

/**
 * The protocol the OS credential picker selected for this request.
 *
 * It is encoded in [selectedCredentialSet].credentialSetId as `"<credentialSetId> <protocol>"`
 * (for example `"0 openid4vp-v1-signed"`). Returns null when nothing was selected.
 */
internal fun ProviderGetCredentialRequest.selectedProtocol(): String? =
    selectedCredentialSet?.credentialSetId?.split(" ")?.getOrNull(1)?.takeIf { it.isNotEmpty() }

/**
 * The position in `requests[]` of the entry the OS credential picker selected for this request.
 *
 * The matcher adds it to the first part of [selectedCredentialSet].credentialSetId, except for the
 * first entry: `"0@1 openid4vp-v1-signed"` is the entry at position 1. Returns null when there is no
 * position.
 *
 * @throws IllegalStateException when the position is not a number.
 */
internal fun ProviderGetCredentialRequest.selectedRequestIndex(): Int? {
    val combination = selectedCredentialSet?.credentialSetId?.substringBefore(" ") ?: return null
    if ('@' !in combination) return null
    return combination.substringAfter('@').toIntOrNull()
        ?: error("Invalid position in the selected credential set: '$combination'")
}

/**
 * The `requests[]` entry the wallet will process: its [protocol] and its [index] in the
 * `requests[]` array, so the caller can read the matching `data` at `requests[index]`.
 */
internal data class ResolvedDcApiRequest(val protocol: String, val index: Int)

/**
 * Resolves which entry of the request's `requests[]` array the wallet will process, returned as a
 * [ResolvedDcApiRequest] (the chosen protocol and its index): the entry at the position the OS
 * picker selected ([selectedRequestIndex]), or without a position the first entry with the selected
 * protocol ([selectedProtocol]).
 *
 * @throws IllegalStateException when nothing was selected, the request has no
 *   `GetDigitalCredentialOption` or no `requests[]` array, the selected protocol is not in
 *   [supportedProtocols] or not in `requests[]`, the selected position is not a number, or the entry
 *   at that position has another protocol.
 */
@OptIn(ExperimentalDigitalCredentialApi::class)
internal fun ProviderGetCredentialRequest.resolveDcApiRequest(
    supportedProtocols: List<DCAPIProtocol>,
): ResolvedDcApiRequest {
    val chosen = selectedProtocol()
        ?: error("No protocol selected by the OS picker (selectedCredentialSet is missing/empty)")
    val option = credentialOptions.firstOrNull() as? GetDigitalCredentialOption
        ?: error("DC API request has no GetDigitalCredentialOption")
    val requests = JSONObject(option.requestJson).optJSONArray(REQUESTS)
        ?: error("DC API request has no requests[] array")
    val protocols = (0 until requests.length()).map { requests.getJSONObject(it).optString(PROTOCOL) }
    // Boundary: compare the on-the-wire protocol strings against the supported set's identifiers.
    val supportedIds = supportedProtocols.map { it.identifier }

    check(chosen in supportedIds) { "Selected protocol '$chosen' is not supported" }
    // The matcher of a registration made with multipaz 0.101.0 does not write the position.
    val index = selectedRequestIndex() ?: protocols.indexOf(chosen)
    check(protocols.getOrNull(index) == chosen) {
        "Selected entry '${selectedCredentialSet?.credentialSetId}' is not in requests[]: $protocols"
    }
    return ResolvedDcApiRequest(chosen, index)
}

/**
 * Keeps only the solutions whose matches all have their underlying
 * `Credential.document.identifier` in [credentialIds]. Use cases without solutions are
 * pruned, so the result contains exactly the requested document(s). An optional use case stays
 * optional.
 */
internal fun PresentmentData.filterByCredentialIds(
    credentialIds: Set<String>,
): PresentmentData {
    val useCases = useCases.mapNotNull { useCase ->
        val solutions = useCase.solutions.filter { it.usesOnly(credentialIds) }
        if (solutions.isEmpty()) null
        else useCase.copy(solutions = solutions)
    }
    return PresentmentData(useCases = useCases)
}

/** Whether every required use case has a solution that uses only the documents in [credentialIds]. */
internal fun PresentmentData.isSatisfiedBy(credentialIds: Set<String>): Boolean =
    useCases.filterNot { it.optional }.all { useCase -> useCase.solutions.any { it.usesOnly(credentialIds) } }

private fun PresentmentUseCaseSolution.usesOnly(credentialIds: Set<String>): Boolean =
    matches.all { it.credential.document.identifier in credentialIds }

/**
 * Wraps a DC API response payload as `{ "protocol": <protocol>, "data": <data> }` inside a
 * [DigitalCredential] result [Intent].
 */
@OptIn(ExperimentalDigitalCredentialApi::class)
internal fun createDcApiResponseIntent(protocol: String, data: JsonObject): Intent {
    val credentialJson = buildJsonObject {
        put(PROTOCOL, protocol)
        put(DATA, data)
    }
    val resultData = Intent()
    PendingIntentHandler.setGetCredentialResponse(
        resultData,
        GetCredentialResponse(DigitalCredential(credentialJson.toString()))
    )
    return resultData
}