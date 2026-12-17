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

package eu.europa.ec.eudi.wallet.dcapi.registration

import eu.europa.ec.eudi.wallet.dcapi.internal.*

import android.content.Context
import android.graphics.BitmapFactory
import androidx.credentials.registry.provider.digitalcredentials.DigitalCredentialRegistry
import com.upokecenter.cbor.CBORObject
import eu.europa.ec.eudi.wallet.dcapi.DCAPIProtocol
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRegisteredData
import com.upokecenter.cbor.CBORType
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.document.format.MsoMdocData
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcClaim
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcData
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import eu.europa.ec.eudi.wallet.document.metadata.IssuerMetadata
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.internal.e
import eu.europa.ec.eudi.wallet.logging.Logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.io.bytestring.decodeToString
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonPrimitive
import org.multipaz.cbor.Cbor
import org.multipaz.cose.Cose
import org.multipaz.cose.toCoseLabel
import org.multipaz.mdoc.credential.KeyBoundMdocCredential
import org.multipaz.openid.OpenID4VPVpFormatsSupported
import org.multipaz.sdjwt.SdJwt
import org.multipaz.sdjwt.credential.KeyBoundSdJwtVcCredential
import java.net.HttpURLConnection
import java.net.URL
import kotlin.time.Clock

/**
 * Registers the wallet's issued documents with the Credential Manager, for the Digital Credential
 * API (DCAPI).
 *
 * It registers both MSO mdoc and SD-JWT VC documents, encoding the data that [DCAPIRegisteredData]
 * selects so they can be matched against and presented to verifiers, and advertises the protocols the
 * wallet supports. Each document also carries the exchange protocols it can be presented over, so a
 * document is only offered for a request whose protocol it supports (for example, SD-JWT VC
 * documents are offered over OpenID4VP but not over the ISO mdoc protocol).
 *
 * ```
 * val registry = DCAPICredentialRegistry(
 *     context = context,
 *     documents = issuedDocuments,
 *     id = "eudi-credential-registry-v1",
 *     protocols = supportedProtocols,
 *     registeredData = DCAPIRegisteredData.TYPES_ONLY,
 * )
 * registryManager.registerCredentials(registry)
 * ```
 */
internal class DCAPICredentialRegistry private constructor(
    id: String,
    credentials: ByteArray,
    matcher: ByteArray
) : DigitalCredentialRegistry(id, credentials, matcher) {

    companion object {
        private const val TAG = "DCAPICredentialRegistry"
        // Digital Credentials API matcher from the multipaz project (v0.103.0), bundled
        // unmodified — byte-identical to the one multipaz ships in `multipaz-dcapi-credman`.
        // Keep it in step with the `multipaz` version in libs.versions.toml: this binary parses
        // the credential database written by [toCredentialBytes] and has to understand the same
        // wire identifiers (e.g. the SD-JWT VC format string) as the verifiers of its era.
        private const val DEFAULT_MATCHER_FILE = "identitycredentialmatcher.wasm"
        private const val PROTOCOLS = "protocols"
        private const val CREDENTIALS = "credentials"
        private const val TITLE = "title"
        private const val SUBTITLE = "subtitle"
        private const val BITMAP = "bitmap"
        private const val MDOC = "mdoc"
        private const val SDJWT = "sdjwt"
        private const val DOCUMENT_ID = "documentId"
        private const val DOC_TYPE = "docType"
        private const val NAMESPACES = "namespaces"
        private const val VCT = "vct"
        private const val CLAIMS = "claims"
        private const val WILDCARD_PATHS = "wildcardPaths"
        private const val OMIT_CLAIMS = "omitClaims"
        private const val CLAIM_DISPLAY_NAMES = "claimDisplayNames"
        private const val CREDENTIAL_PROFILES = "credentialProfiles"
        private const val ISSUER_ALGS = "issuerAlgs"
        private const val DEVICE_ALGS = "deviceAlgs"
        private const val KB_ALGS = "kbAlgs"

        /**
         * Creates a new [DCAPICredentialRegistry] for the given documents.
         *
         * @param context application context
         * @param documents the issued documents to register (MSO mdoc and SD-JWT VC).
         * @param id unique registry identifier, at most 64 characters.
         * @param protocols the protocols to advertise for the registered documents.
         * @param registeredData the data of each document to register.
         * @param logger optional logger.
         * @param ioDispatcher dispatcher used for network I/O (logo download) and asset reading.
         */
        suspend operator fun invoke(
            context: Context,
            documents: List<IssuedDocument>,
            id: String,
            protocols: List<DCAPIProtocol>,
            registeredData: DCAPIRegisteredData,
            logger: Logger? = null,
            ioDispatcher: CoroutineDispatcher = Dispatchers.IO,
        ): List<DCAPICredentialRegistry> = withContext(ioDispatcher) {
            val credentials = documents.toCredentialBytes(context, logger, ioDispatcher, protocols, registeredData)
            val matcher = context.getMatcher(DEFAULT_MATCHER_FILE)
            listOf(DCAPICredentialRegistry(id, credentials, matcher))
        }

        /**
         * Serializes the documents into the CBOR structure the registry expects: a top-level map
         * `{ protocols: [...], credentials: [ { title, subtitle, bitmap, protocols, mdoc | sdjwt } ] }`.
         * The exchange protocols are set per document: MSO mdoc documents over all supported protocols,
         * SD-JWT VC documents over the supported OpenID4VP protocols only. The top-level `protocols` is
         * the fallback for a document that carries none and is intentionally left empty, so any such
         * document is hidden rather than offered over every protocol. Each data element or claim is a
         * 3-element array `[displayName, value, matchValue]`, where `matchValue` is the value used to
         * match the document against a request. Each `mdoc` and `sdjwt` entry also has
         * `credentialProfiles`, the algorithms of each credential that
         * [IssuedDocument.getCredentials] returns and that has not expired, which are matched against
         * the `vp_formats_supported` of the verifier. When it is empty, the matcher does not show the
         * document for any request. With [DCAPIRegisteredData.TYPES_ONLY] an entry has no claims, see
         * [addClaimDisplayNames]. A document that cannot be serialized is left out.
         */
        private suspend fun List<IssuedDocument>.toCredentialBytes(
            context: Context,
            logger: Logger?,
            ioDispatcher: CoroutineDispatcher,
            protocols: List<DCAPIProtocol>,
            registeredData: DCAPIRegisteredData,
        ): ByteArray {
            val credentialsArray = CBORObject.NewArray()
            forEach { document ->
                try {
                    // Issuer-provided logo, or an empty placeholder when none is available.
                    val bitmapBytes = document.issuerMetadata?.let {
                        getBitmapBytes(it, context, ioDispatcher, logger)
                    } ?: byteArrayOf(0)

                    val credential = CBORObject.NewMap().apply {
                        Add(TITLE, document.name)
                        Add(SUBTITLE, context.getAppName())
                        Add(BITMAP, bitmapBytes)
                    }

                    when (val format = document.format) {
                        is MsoMdocFormat -> {
                            logger?.d(TAG, "Adding mdoc credential id=${document.id}, docType=${format.docType}")
                            // MSO mdoc can be presented over every supported protocol.
                            credential.Add(PROTOCOLS, protocols.toProtocolsCbor())
                            credential.Add(MDOC, document.toMdocEntry(format, context, registeredData))
                        }

                        is SdJwtVcFormat -> {
                            logger?.d(TAG, "Adding SD-JWT VC credential id=${document.id}, vct=${format.vct}")
                            // SD-JWT VC can be presented over OpenID4VP.
                            credential.Add(PROTOCOLS, protocols.filter { it.isOpenId4Vp }.toProtocolsCbor())
                            credential.Add(SDJWT, document.toSdJwtEntry(format, context, registeredData))
                        }
                    }
                    credentialsArray.Add(credential)
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Throwable) {
                    logger?.e(TAG, "Document id=${document.id} is not registered: ${e::class.simpleName}", e)
                }
            }

            val database = CBORObject.NewMap().apply {
                // Intentionally empty: exchange protocols are set per document.
                Add(PROTOCOLS, CBORObject.NewArray())
                Add(CREDENTIALS, credentialsArray)
            }
            return database.EncodeToBytes()
        }

        /** Encodes a list of protocols as a CBOR array of their on-the-wire identifiers. */
        private fun List<DCAPIProtocol>.toProtocolsCbor(): CBORObject =
            CBORObject.NewArray().apply { forEach { Add(it.identifier) } }

        /**
         * Builds the `mdoc` entry: docType + credential profiles + claims grouped by namespace, or no
         * claims with [DCAPIRegisteredData.TYPES_ONLY].
         */
        private suspend fun IssuedDocument.toMdocEntry(
            format: MsoMdocFormat,
            context: Context,
            registeredData: DCAPIRegisteredData,
        ): CBORObject = CBORObject.NewMap().apply {
            Add(DOCUMENT_ID, id)
            Add(DOC_TYPE, format.docType)
            Add(CREDENTIAL_PROFILES, mdocCredentialProfiles())
            when (registeredData) {
                DCAPIRegisteredData.TYPES_ONLY ->
                    addClaimDisplayNames(issuerMetadata, context.getLocale().language)

                DCAPIRegisteredData.TYPES_AND_ATTRIBUTES ->
                    Add(NAMESPACES, (data as MsoMdocData).toNamespacesCbor(context.getLocale().language))
            }
        }

        private fun MsoMdocData.toNamespacesCbor(localeLanguage: String): CBORObject =
            CBORObject.NewMap().apply {
                claims.groupBy { it.nameSpace }
                    .forEach { (nameSpace, elements) ->
                        val namespaceBuilder = CBORObject.NewMap()
                        elements.forEach { element ->
                            val displayName = element.issuerMetadata?.display?.find {
                                it.locale?.language == localeLanguage
                            }?.name ?: element.dataElementName
                            val displayedValue =
                                if (Cbor.toDiagnostics(element.rawValue).startsWith("h'")) {
                                    "${element.rawValue.size} bytes"
                                } else {
                                    Cbor.toDiagnostics(element.rawValue)
                                }
                            namespaceBuilder.Add(
                                element.dataElementName,
                                CBORObject.NewArray().apply {
                                    Add(displayName)
                                    Add(displayedValue)
                                    Add(element.rawValue.toMatchValue())
                                }
                            )
                        }
                        Add(nameSpace, namespaceBuilder)
                    }
            }

        /**
         * Builds the `sdjwt` entry: vct + credential profiles + claims. Claims are flattened to
         * dot-joined path keys (e.g. `age_equal_or_over`, `age_equal_or_over.18`), because a
         * requested claim path is looked up by its full dot-joined path, so a nested claim must be
         * registered under its full path. Each entry is a 3-element
         * `[displayName, value, matchValue]` array. `wildcardPaths` lists the keys in which `null` is
         * the `null` of a claims path pointer and not the name of an object key. With
         * [DCAPIRegisteredData.TYPES_ONLY] the entry has no claims.
         */
        private suspend fun IssuedDocument.toSdJwtEntry(
            format: SdJwtVcFormat,
            context: Context,
            registeredData: DCAPIRegisteredData,
        ): CBORObject = CBORObject.NewMap().apply {
            Add(DOCUMENT_ID, id)
            Add(VCT, format.vct)
            Add(CREDENTIAL_PROFILES, sdJwtCredentialProfiles())
            when (registeredData) {
                DCAPIRegisteredData.TYPES_ONLY ->
                    addClaimDisplayNames(issuerMetadata, context.getLocale().language)

                DCAPIRegisteredData.TYPES_AND_ATTRIBUTES -> {
                    val claims = CBORObject.NewMap()
                    val wildcardPaths = CBORObject.NewArray()
                    (data as SdJwtVcData).claims.forEach {
                        claims.addSdJwtClaim(it, parentKey = null, parentName = null, context.getLocale().language, wildcardPaths)
                    }
                    Add(CLAIMS, claims)
                    Add(WILDCARD_PATHS, wildcardPaths)
                }
            }
        }

        /**
         * Adds `omitClaims` and `claimDisplayNames` to [this] entry. With `omitClaims` the matcher
         * takes every requested claim as present and the picker shows its name without a value. The
         * names are those that the issuer declares for the document type in [issuerMetadata], whether
         * the document has the claim or not, under their dot-joined path.
         */
        private fun CBORObject.addClaimDisplayNames(issuerMetadata: IssuerMetadata?, localeLanguage: String) {
            Add(OMIT_CLAIMS, true)
            Add(CLAIM_DISPLAY_NAMES, CBORObject.NewMap().apply {
                issuerMetadata?.claims.orEmpty().forEach { claim ->
                    val key = claim.path.joinToString(".")
                    val name = claim.display.find { it.locale?.language == localeLanguage }?.name
                    if (name != null && !ContainsKey(key)) Add(key, name)
                }
            })
        }

        /**
         * The COSE algorithms of each credential that has not expired: those that
         * `issuerauth_alg_values` and `deviceauth_alg_values` can name for it (OpenID4VP Appendix B.2.2).
         */
        private suspend fun IssuedDocument.mdocCredentialProfiles(): CBORObject =
            CBORObject.NewArray().apply {
                val now = Clock.System.now()
                val credentials = getCredentials().filterIsInstance<KeyBoundMdocCredential>()
                    .filter { now <= it.validUntil }
                credentials.forEach { credential ->
                    val issuerAlg = credential.issuerAuth.protectedHeaders.getValue(Cose.COSE_LABEL_ALG.toCoseLabel)
                    val key = credential.secureArea.getKeyInfo(credential.alias)
                    val issuerAlgs = OpenID4VPVpFormatsSupported.compatibleMdocIssuerAlgorithms(
                        wireAlgId = issuerAlg.asNumber.toInt(),
                        publicKey = credential.issuerCertChain.certificates.first().publicKey,
                    )
                    val deviceAlgs = OpenID4VPVpFormatsSupported.compatibleMdocDeviceAlgorithms(
                        keyAlgorithm = key.algorithm,
                        publicKey = key.publicKey,
                    )
                    Add(CBORObject.NewMap().apply {
                        Add(ISSUER_ALGS, CBORObject.NewArray().apply { issuerAlgs.forEach { Add(it) } })
                        Add(DEVICE_ALGS, CBORObject.NewArray().apply { deviceAlgs.forEach { Add(it) } })
                    })
                }
            }

        /**
         * The JOSE algorithms of each credential that has not expired: those that `sd-jwt_alg_values`
         * and `kb-jwt_alg_values` can name for it (OpenID4VP Appendix B.3.4).
         */
        private suspend fun IssuedDocument.sdJwtCredentialProfiles(): CBORObject =
            CBORObject.NewArray().apply {
                val now = Clock.System.now()
                val credentials = getCredentials().filterIsInstance<KeyBoundSdJwtVcCredential>()
                    .filter { now <= it.validUntil }
                credentials.forEach { credential ->
                    val sdJwt = SdJwt.fromCompactSerialization(credential.issuerProvidedData.decodeToString())
                    val key = credential.secureArea.getKeyInfo(credential.alias)
                    val issuerAlgs = OpenID4VPVpFormatsSupported.compatibleSdJwtIssuerAlgorithms(
                        wireAlg = sdJwt.jwtHeader.getValue("alg").jsonPrimitive.content,
                        publicKey = sdJwt.x5c?.certificates?.first()?.publicKey,
                    )
                    val kbAlgs = OpenID4VPVpFormatsSupported.compatibleSdJwtKbAlgorithms(
                        keyAlgorithm = key.algorithm,
                        publicKey = key.publicKey,
                    )
                    Add(CBORObject.NewMap().apply {
                        Add(ISSUER_ALGS, CBORObject.NewArray().apply { issuerAlgs.forEach { Add(it) } })
                        Add(KB_ALGS, CBORObject.NewArray().apply { kbAlgs.forEach { Add(it) } })
                    })
                }
            }

        /**
         * Adds [claim] and (recursively) its children to [this] map under their dot-joined keys. An
         * array element has its index in the key (`nationalities.0`) and the display name of the
         * array. A non-empty array also has the keys of [addSdJwtWildcardClaims].
         */
        private fun CBORObject.addSdJwtClaim(
            claim: SdJwtVcClaim,
            parentKey: String?,
            parentName: String?,
            localeLanguage: String,
            wildcardPaths: CBORObject,
        ) {
            val element = claim.claimName ?: claim.arrayIndex?.toString() ?: return
            val key = if (parentKey == null) element else "$parentKey.$element"
            val displayName = claim.displayName(localeLanguage) ?: parentName ?: element
            val matchValue = when (val v = claim.value) {
                is JsonPrimitive -> v.content
                else -> v?.toString() ?: claim.rawValue
            }.truncatedForMatch()
            Add(key, claimEntry(displayName, claim.displayedValue(), matchValue))
            claim.children.forEach { addSdJwtClaim(it, key, displayName, localeLanguage, wildcardPaths) }

            val elements = claim.children.filter { it.arrayIndex != null }
            if (elements.isNotEmpty()) {
                addSdJwtWildcardClaims("$key.null", displayName, elements, localeLanguage, wildcardPaths)
            }
        }

        /**
         * Adds [selected], the claims that a claims path pointer with a `null` selects, to [this] map
         * under [key] (`addresses.null`), and (recursively) their object keys
         * (`addresses.null.city`). The object keys are added only when every selected claim is an
         * object (OpenID4VP Section 7.1.1). The value for matching is empty: a request with `values`
         * for such a path does not match. A second `null`, or an index after the `null`, is not added.
         */
        private fun CBORObject.addSdJwtWildcardClaims(
            key: String,
            displayName: String,
            selected: List<SdJwtVcClaim>,
            localeLanguage: String,
            wildcardPaths: CBORObject,
        ) {
            Add(key, claimEntry(displayName, selected.map { it.displayedValue() }.toString(), matchValue = ""))
            wildcardPaths.Add(key)
            if (selected.all { it.value is Map<*, *> }) {
                selected.flatMap { it.children }.groupBy { it.claimName }.forEach { (name, claims) ->
                    val claimDisplayName = claims.first().displayName(localeLanguage) ?: displayName
                    addSdJwtWildcardClaims("$key.$name", claimDisplayName, claims, localeLanguage, wildcardPaths)
                }
            }
        }

        private fun claimEntry(displayName: String, displayedValue: String, matchValue: String): CBORObject =
            CBORObject.NewArray().apply {
                Add(displayName)
                Add(displayedValue)
                Add(matchValue)
            }

        private fun SdJwtVcClaim.displayName(localeLanguage: String): String? =
            issuerMetadata?.display?.find { it.locale?.language == localeLanguage }?.name ?: claimName

        private fun SdJwtVcClaim.displayedValue(): String = value?.toString() ?: rawValue

        /**
         * String form of a CBOR-encoded mdoc element value, used to match the element against a
         * request. A text string matches as its raw content (without surrounding JSON quotes),
         * while booleans, numbers and complex values match as their JSON form. Large values
         * (e.g. portrait bytes) are dropped.
         */
        private fun ByteArray.toMatchValue(): String =
            runCatching {
                val cbor = CBORObject.DecodeFromBytes(this)
                if (cbor.type == CBORType.TextString) cbor.AsString() else cbor.ToJSONString()
            }
                .getOrElse { "" }
                .truncatedForMatch()

        /** Values of 128 characters or more are not used for matching. */
        private fun String.truncatedForMatch(): String = if (length < 128) this else ""

        private suspend fun getBitmapBytes(
            issuerMetadata: IssuerMetadata,
            context: Context,
            ioDispatcher: CoroutineDispatcher,
            logger: Logger?
        ): ByteArray {
            return try {
                issuerMetadata.display.find {
                    it.locale?.language == context.getLocale().language
                }?.logo?.uri?.let { uri ->
                    getLogo(uri.toURL(), ioDispatcher, logger)?.let { logoBytes ->
                        BitmapFactory.decodeByteArray(logoBytes, 0, logoBytes.size).getIconBytes()
                    }
                } ?: byteArrayOf(0)
            } catch (_: Exception) {
                byteArrayOf(0)
            }
        }

        private suspend fun getLogo(
            url: URL,
            ioDispatcher: CoroutineDispatcher,
            logger: Logger?
        ): ByteArray? = withContext(ioDispatcher) {
            try {
                (url.openConnection() as? HttpURLConnection)?.run {
                    connectTimeout = 5_000
                    readTimeout = 10_000
                    requestMethod = "GET"
                    doInput = true
                    connect()
                    inputStream.use { it.readBytes() }
                }
            } catch (e: Exception) {
                logger?.e(TAG, "Failed to download logo from URL: $url", e)
                null
            }
        }
    }
}
