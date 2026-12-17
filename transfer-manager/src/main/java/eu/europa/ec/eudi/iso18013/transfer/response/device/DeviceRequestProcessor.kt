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

package eu.europa.ec.eudi.iso18013.transfer.response.device

import eu.europa.ec.eudi.iso18013.transfer.internal.cn
import eu.europa.ec.eudi.iso18013.transfer.internal.getValidIssuedMsoMdocDocuments
import eu.europa.ec.eudi.iso18013.transfer.response.EU_WRPRC_REQUEST_INFO_KEY
import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.iso18013.transfer.response.WrpRegistrationValidator
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.RequestedDocument
import eu.europa.ec.eudi.iso18013.transfer.zkp.ZkResponsePolicy
import eu.europa.ec.eudi.iso18013.transfer.zkp.matchZkSystem
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import kotlinx.coroutines.CancellationException
import org.multipaz.cbor.Cbor
import org.multipaz.cbor.DataItem
import org.multipaz.cbor.Simple
import org.multipaz.claim.Claim
import org.multipaz.claim.MdocClaim
import org.multipaz.claim.findMatchingClaim
import org.multipaz.cose.Cose
import org.multipaz.cose.toCoseLabel
import org.multipaz.crypto.javaX509Certificates
import org.multipaz.mdoc.credential.MdocCredential
import org.multipaz.mdoc.request.DocRequest
import org.multipaz.mdoc.zkp.ZkSystemRepository
import org.multipaz.presentment.PresentmentCredentialMatchSourceIso18013
import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentUseCase
import org.multipaz.presentment.PresentmentUseCaseSolution
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.request.Iso18013RequesterIdentity
import org.multipaz.request.MdocRequestedClaim
import org.multipaz.request.RequestedClaim
import org.multipaz.request.Requester
import org.multipaz.request.RequesterIdentity
import org.multipaz.trustmanagement.TrustMetadata
import kotlin.collections.component1
import kotlin.collections.component2
import org.multipaz.mdoc.request.DeviceRequest as MultipazDeviceRequest

/**
 * Implementation of [RequestProcessor] for [DeviceRequest] (ISO 18013-5).
 *
 * Builds a [PresentmentData] directly from the matched documents, one [PresentmentUseCase]
 * per parsed [DocRequest]. Each use case has one solution per candidate credential that has
 * **at least one** of the verifier's requested data elements (soft matching). Missing elements are simply omitted
 * from the resulting [PresentmentCredentialMatch.claims] map; the disclosure
 * phase will produce an IssuerSigned only for the elements that were actually matched and
 * confirmed by the user, in line with ISO 18013-5 partial-response semantics.
 * For an mDL, a requested `age_over_NN` element is matched with the age attestation that
 * ISO/IEC 18013-5 §7.2.5 selects, which can have another `NN`.
 * When a DocRequest sets `zkRequired`, a credential is offered only when a ZK system in
 * [zkSystemRepository] matches its claims.
 *
 * @property documentManager the document manager to retrieve the requested documents
 * @property readerAuthPolicy the policy for enforcing reader authentication during response generation.
 *   The trust store used for certificate chain validation is embedded in the policy.
 * @property zkSystemRepository the ZKP system repository
 * @property zkResponsePolicy the ZK response policy to use when ZK proof generation fails
 * @property wrpRegistrationValidator validates the relying party registration certificate carried in
 *   the request's `euWrprc` `requestInfo`; when null, registration is not validated
 */
class DeviceRequestProcessor(
    private val documentManager: DocumentManager,
    private val readerAuthPolicy: ReaderAuthPolicy,
    private var zkSystemRepository: ZkSystemRepository? = null,
    internal val zkResponsePolicy: ZkResponsePolicy = ZkResponsePolicy.Strict,
    private val wrpRegistrationValidator: WrpRegistrationValidator? = null,
) : RequestProcessor {

    /**
     * Process the [DeviceRequest] and return [ProcessedDeviceRequest] (success) or
     * [RequestProcessor.ProcessedRequest.Failure] (parsing/matching error).
     */
    override suspend fun process(request: Request): RequestProcessor.ProcessedRequest {
        return try {
            require(request is DeviceRequest) { "Request must be a DeviceRequest" }

            val deviceRequestDataItem: DataItem = Cbor.decode(request.deviceRequestBytes)
            val sessionTranscriptDataItem: DataItem = Cbor.decode(request.sessionTranscriptBytes)
            val parsedRequest = MultipazDeviceRequest.fromDataItem(deviceRequestDataItem)

            // Verify every reader signature. A signature that does not verify fails processing with
            // its SignatureVerificationException: no information from the request's reader
            // authentication is used, and there is no fallback to its other signatures.
            parsedRequest.verifyReaderAuthentication(sessionTranscriptDataItem)

            val readerAuthentication = authenticateReader(parsedRequest)
            // The display name comes from the first trusted identity.
            val readerCertChain =
                readerAuthentication.trustedIdentity?.certChain?.javaX509Certificates ?: emptyList()

            val requester = Requester(requesterIdentities = readerAuthentication.identities)
            val trustMetadata = if (readerAuthentication.verified) {
                TrustMetadata(displayName = readerCertChain.cn.takeIf { it.isNotBlank() })
            } else null

            val useCases = parsedRequest.docRequests.mapNotNull { docRequest ->
                docRequest.toPresentmentUseCase(documentManager, zkSystemRepository)
            }

            // Validate the relying party registration certificate carried in the request, when a
            // validator is configured. It is repeated in each ItemsRequest.requestInfo (ETSI TS 119
            // 472-2 clause 5.3.2), so identical copies collapse to one; two different certificates
            // are ambiguous and rejected. The certificate is checked against the access certificate
            // of the trusted reader that signs the whole request. Without one, the access chain is
            // empty and the certificate is not bound to the requester.
            val wrpRegistration = wrpRegistrationValidator?.let { validator ->
                val certificates = parsedRequest.docRequests
                    .mapNotNull { it.docRequestInfo?.otherInfo?.get(EU_WRPRC_REQUEST_INFO_KEY) }
                    .mapNotNull { runCatching { it.asBstr }.getOrNull() }
                    .distinctBy { it.toList() }
                require(certificates.size <= 1) {
                    "Device Request carries multiple relying party registration certificates"
                }
                validator.validate(
                    registrationCertificate = certificates.firstOrNull(),
                    readerAccessChain = readerAuthentication.accessIdentity
                        ?.certChain?.javaX509Certificates ?: emptyList(),
                    requestedDocuments = parsedRequest.docRequests.map { it.toRequestedDocument() },
                )
            }

            ProcessedDeviceRequest(
                documentManager = documentManager,
                sessionTranscript = request.sessionTranscriptBytes,
                presentmentData = PresentmentData(useCases = useCases),
                requester = requester,
                trustMetadata = trustMetadata,
                zkSystemRepository = zkSystemRepository,
                readerAuthPolicy = readerAuthPolicy,
                readerAuthFailed = readerAuthentication.failed,
                zkResponsePolicy = zkResponsePolicy,
                wrpRegistration = wrpRegistration
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Throwable) {
            RequestProcessor.ProcessedRequest.Failure(e)
        }
    }

    /**
     * Resolves the reader identities of [request] and whether its reader authentication is
     * verified or failed.
     *
     * - With `readerAuthAll`, each signature covers the whole request, so the request is verified
     *   when at least one of these signatures is trusted. The `readerAuth` of each DocRequest is
     *   then only checked for validity.
     * - Without `readerAuthAll`, each `readerAuth` covers only its own DocRequest, so the request is
     *   verified only when every DocRequest is signed and every signer is trusted. Reader
     *   authentication fails when any signer is not trusted.
     *
     * @param request the parsed request, after all its reader signatures verified
     */
    private fun authenticateReader(request: MultipazDeviceRequest): ReaderAuthentication {
        if (request.readerAuthAll.isNotEmpty()) {
            // Several readerAuthAll signatures are identities of the same reader, typically one per
            // trust framework it is registered in, so one trusted signature is enough. This follows
            // the rationale of OpenID4VP 1.0 Appendix A.3.2.2 for the equivalent JWS JSON
            // Serialization ("multiple Client Identifiers ... different trust frameworks").
            val identities = request.getRequesterIdentities()
            val trustedIdentity = identities.firstOrNull { isTrusted(it) }
            return ReaderAuthentication(
                identities = identities,
                trustedIdentity = trustedIdentity,
                accessIdentity = trustedIdentity,
                verified = trustedIdentity != null,
                failed = trustedIdentity == null,
            )
        }
        val signerChains = request.docRequests.map { docRequest ->
            docRequest.readerAuth?.let { readerAuth ->
                requireNotNull(
                    readerAuth.protectedHeaders[Cose.COSE_LABEL_X5CHAIN.toCoseLabel]
                        ?: readerAuth.unprotectedHeaders[Cose.COSE_LABEL_X5CHAIN.toCoseLabel]
                ) { "DocRequest readerAuth without x5chain" }.asX509CertChain
            }
        }
        val identities = signerChains.filterNotNull().distinct()
            .map { Iso18013RequesterIdentity(certChain = it) }
        val trustedIdentities = identities.filter { isTrusted(it) }
        val allSignersTrusted = trustedIdentities.size == identities.size
        val verified = identities.isNotEmpty() && signerChains.all { it != null } && allSignersTrusted
        return ReaderAuthentication(
            identities = identities,
            trustedIdentity = trustedIdentities.firstOrNull(),
            accessIdentity = if (verified) identities.singleOrNull() else null,
            verified = verified,
            failed = !allSignersTrusted,
        )
    }

    private fun isTrusted(identity: RequesterIdentity): Boolean =
        readerAuthPolicy.readerTrustStore
            ?.validateCertificationTrustPath(identity.certChain.javaX509Certificates) == true
}

/**
 * Outcome of reader authentication for one request.
 *
 * @property identities the reader identities, one for each distinct signer
 * @property trustedIdentity the first identity that is trusted, if any
 * @property accessIdentity the identity whose access certificate the registration certificate is
 *   checked against: the first trusted `readerAuthAll` identity or, without `readerAuthAll`, the
 *   trusted reader that signs every DocRequest; null otherwise
 * @property verified whether the whole request is covered by trusted reader authentication
 * @property failed whether a signer is not trusted
 */
private class ReaderAuthentication(
    val identities: List<RequesterIdentity>,
    val trustedIdentity: RequesterIdentity?,
    val accessIdentity: RequesterIdentity?,
    val verified: Boolean,
    val failed: Boolean,
)

/**
 * Projects a single ISO 18013-5 [DocRequest] onto the [RequestedDocument] used to check the request
 * against the relying party's registered scope.
 */
internal fun DocRequest.toRequestedDocument(): RequestedDocument =
    RequestedDocument(
        docType = docType,
        nameSpaces = nameSpaces.mapValues { (_, elements) -> elements.keys }
    )

/**
 * Build a [PresentmentUseCase] from a single ISO 18013-5 [DocRequest] against the
 * wallet's [documentManager], with one solution per candidate credential, using soft matching: a candidate credential is included if
 * it has **at least one** of the verifier's requested data elements. Missing elements are
 * simply omitted from [PresentmentCredentialMatch.claims]; the disclosure
 * phase only signs over what the wallet can actually disclose (ISO 18013-5 partial-response
 * semantics). Returns `null` if no candidate credential has any matching element or, when the
 * request sets `zkRequired`, no candidate credential has a matching ZK system.
 * For an mDL, a requested `age_over_NN` element is matched with the age attestation that
 * ISO/IEC 18013-5 §7.2.5 selects, and the matched claim has the name of that attestation.
 * When the request sets `zkRequired`, only a ZKP response satisfies it, so a candidate credential
 * is included only when a ZK system in [zkSystemRepository] matches its claims.
 *
 * @param documentManager source of candidate wallet documents — only documents whose
 *   `format` matches `docType` are considered.
 * @param zkSystemRepository the ZKP system repository, or null if not configured.
 */
internal suspend fun DocRequest.toPresentmentUseCase(
    documentManager: DocumentManager,
    zkSystemRepository: ZkSystemRepository? = null,
): PresentmentUseCase? {
    val docType = docType
    val requestedClaims: List<MdocRequestedClaim> = nameSpaces
        .flatMap { (namespace, elements) ->
            elements.map { (elementName, intentToRetain) ->
                MdocRequestedClaim(
                    docType = docType,
                    namespaceName = namespace,
                    dataElementName = elementName,
                    intentToRetain = intentToRetain
                )
            }
        }

    val candidates: List<IssuedDocument> =
        documentManager.getValidIssuedMsoMdocDocuments(docType)
    val matches = candidates.mapNotNull { issuedDoc ->
        val secureCred = issuedDoc.findCredential() ?: return@mapNotNull null
        if (secureCred !is MdocCredential) return@mapNotNull null

        val credClaims = try {
            secureCred.getClaims(documentTypeRepository = null)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Throwable) {
            return@mapNotNull null
        }
        val matchedClaims: MutableMap<RequestedClaim, Claim> = mutableMapOf()
        for (req in requestedClaims) {
            if (req.isMdlAgeOver()) {
                credClaims.findIso18013NearestAgeAttestation(req)
                    ?.let { matchedClaims.putMdlAgeOverAttestation(req, it) }
            } else {
                credClaims.findMatchingClaim(req)?.let { matchedClaims[req] = it }
            }
        }
        // Skip the credential only if it has none of the requested elements.
        if (matchedClaims.isEmpty()) return@mapNotNull null
        if (docRequestInfo?.zkRequest?.zkRequired == true &&
            matchZkSystem(zkSystemRepository, this, matchedClaims.keys) == null
        ) return@mapNotNull null

        PresentmentCredentialMatch(
            credential = secureCred,
            claims = matchedClaims,
            source = PresentmentCredentialMatchSourceIso18013(docRequest = this),
            transactionData = emptyList()
        )
    }

    if (matches.isEmpty()) return null

    return PresentmentUseCase(
        optional = false,
        solutions = matches.map { PresentmentUseCaseSolution(matches = listOf(it)) },
        allowMultiple = docRequestInfo?.uniqueDocSetRequired == false
    )
}

private const val MDL_DOC_TYPE = "org.iso.18013.5.1.mDL"
private const val MDL_NAMESPACE = "org.iso.18013.5.1"
private val AGE_OVER_ELEMENT = Regex("age_over_([0-9]{2})")

/** The `NN` of an `age_over_NN` data element name, or `null` for another name. */
private fun ageOverNn(dataElementName: String): Int? =
    AGE_OVER_ELEMENT.matchEntire(dataElementName)?.groupValues?.get(1)?.toInt()

/** Whether this is a request for an mDL `age_over_NN` data element (ISO/IEC 18013-5 §7.2.5). */
private fun MdocRequestedClaim.isMdlAgeOver(): Boolean =
    docType == MDL_DOC_TYPE && namespaceName == MDL_NAMESPACE && ageOverNn(dataElementName) != null

/**
 * Returns the age attestation that answers [request], as ISO/IEC 18013-5 §7.2.5 ("Age attestation:
 * nearest “true” attestation above request") defines: the `age_over_nn` with value true and the
 * smallest `nn` equal to or larger than `NN`, else the `age_over_nn` with value false and the
 * largest `nn` equal to or smaller than `NN`, else `null`.
 */
private fun List<Claim>.findIso18013NearestAgeAttestation(request: MdocRequestedClaim): MdocClaim? {
    val requestedNn = ageOverNn(request.dataElementName) ?: return null
    val attestations = filterIsInstance<MdocClaim>()
        .filter { it.namespaceName == MDL_NAMESPACE }
        .mapNotNull { claim -> ageOverNn(claim.dataElementName)?.let { nn -> nn to claim } }
    return attestations
        .filter { (nn, claim) -> claim.value == Simple.TRUE && nn >= requestedNn }
        .minByOrNull { (nn, _) -> nn }?.second
        ?: attestations
            .filter { (nn, claim) -> claim.value == Simple.FALSE && nn <= requestedNn }
            .maxByOrNull { (nn, _) -> nn }?.second
}

/**
 * Puts [attestation] as the match of [request], under the name of the attestation. If the map
 * already has this attestation, it stays once, with intent to retain if either request has it.
 */
private fun MutableMap<RequestedClaim, Claim>.putMdlAgeOverAttestation(
    request: MdocRequestedClaim,
    attestation: MdocClaim,
) {
    val existing = keys.filterIsInstance<MdocRequestedClaim>().find {
        it.namespaceName == attestation.namespaceName && it.dataElementName == attestation.dataElementName
    }
    when {
        existing == null -> put(request.copy(dataElementName = attestation.dataElementName), attestation)
        request.intentToRetain && !existing.intentToRetain -> {
            val updated = entries.map { (key, claim) ->
                (if (key == existing) existing.copy(intentToRetain = true) else key) to claim
            }
            clear()
            putAll(updated)
        }
    }
}
