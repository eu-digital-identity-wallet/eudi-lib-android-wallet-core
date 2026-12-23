/*
 * Copyright (c) 2026 European Commission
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

package eu.europa.ec.eudi.wallet.internal

import eu.europa.ec.eudi.openid4vp.ResolvedRequestObject
import eu.europa.ec.eudi.wallet.document.DocumentManager
import eu.europa.ec.eudi.wallet.document.IssuedDocument
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import kotlinx.io.bytestring.ByteString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.add
import kotlinx.serialization.json.buildJsonArray
import org.junit.Test
import org.multipaz.credential.Credential
import org.multipaz.credential.SecureAreaBoundCredential
import org.multipaz.crypto.Algorithm
import org.multipaz.crypto.AsymmetricKey
import org.multipaz.crypto.EcPublicKey
import org.multipaz.document.Document
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.request.JsonRequestedClaim
import org.multipaz.sdjwt.SdJwt
import org.multipaz.sdjwt.credential.SdJwtVcCredential
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

/**
 * Unit tests for [verifiablePresentationForSdJwtVc], the OpenID4VP SD-JWT-VC
 * presentation builder.
 *
 *  - **type guard**: a wallet credential that doesn't implement [SdJwtVcCredential]
 *    must short-circuit with [IllegalStateException].
 *  - **no-cnf happy path**: a real SD-JWT (built inline via [SdJwt.create]) without
 *    `cnf` flows through to [SdJwt.compactSerialization] — no KB-JWT is appended.
 *  - **claim-path semantics** (OpenID4VP §7.1): request paths containing string keys,
 *    integer array indices, trailing wildcards, and non-trailing wildcards must each
 *    yield the spec-correct subset of disclosures and nothing more.
 *
 * Mocking strategy: the test stubs the wallet credential chain
 * ([match.credential][PresentmentCredentialMatch.credential] →
 * [DocumentManager.getDocumentById] → [IssuedDocument.consumingCredential]) and routes
 * the `consumingCredential` block onto a synthetic credential.
 */
class SdJwtVcPresentationTest {

    /**
     * The function casts `this` (the [SecureAreaBoundCredential] handed in by
     * `consumingCredential`) to [SdJwtVcCredential]; if the cast fails the wallet must
     * fail loudly with [IllegalStateException]. Production guarantees this invariant
     * (only SD-JWT VC formats land here) but the guard exists for defense in depth.
     */
    @Test
    fun `type guard rejects credential that is not an SdJwtVcCredential`(): Unit = runBlocking {
        val credentialId = "cred-id-non-sdjwt"
        // Mock the [Credential] carried by the match — only `document.identifier` is
        // read, by requireIssuedDocument(documentManager).
        val matchCredential = mockCredential(documentId = credentialId)
        // A SecureAreaBoundCredential that is NOT also an SdJwtVcCredential — triggers the
        // `as? SdJwtVcCredential` ?: error branch in production.
        val nonSdJwtCredential = mockk<SecureAreaBoundCredential> {
            every { identifier } returns credentialId
        }
        val issuedDocument = mockIssuedDocumentForwardingTo(nonSdJwtCredential)
        val documentManager = mockk<DocumentManager> {
            every { getDocumentById(credentialId) } returns issuedDocument
        }
        val match = mockk<PresentmentCredentialMatch> {
            every { credential } returns matchCredential
            every { claims } returns emptyMap()
        }

        assertFailsWith<IllegalStateException> {
            verifiablePresentationForSdJwtVc(
                resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                match = match,
                documentManager = documentManager,
                keyUnlockData = null
            )
        }
    }

    /**
     * Happy-path smoke test for a keyless SD-JWT (no `cnf` claim). Since the
     * issuer-signed JWT carries no holder-binding key, [SdJwt.kbKey] is `null` and the
     * function must short-circuit to [SdJwt.compactSerialization] without producing or
     * signing a KB-JWT. The wire representation is the standard SD-JWT compact form —
     * three JWT segments and the disclosures terminated by `~`.
     *
     * Structural assertions (`endsWith("~")`, non-empty) rather than byte-equality,
     * because the issuer-signed JWT carries its own randomness (salts, timestamps) and
     * is not deterministic.
     */
    @Test
    fun `returns a serialized SD-JWT without key binding when kbKey is null`(): Unit = runBlocking {
        // Build a real SD-JWT inline: ephemeral issuer key, no holder binding (kbKey = null).
        // We mimic a tiny PID-like credential ({"given_name": "Alice"}); [SdJwt.create]
        // computes the disclosure hashes and produces the compact serialization, which we
        // feed into a synthetic [SdJwtVcCredential] below.
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val realSdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"given_name":"Alice"}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val issuerBytes = ByteString(realSdJwt.compactSerialization.encodeToByteArray())

        val credentialId = "cred-id-sdjwt"
        val matchCredential = mockCredential(documentId = credentialId)
        // Synthetic credential implementing both SecureAreaBoundCredential and
        // SdJwtVcCredential. Only `issuerProvidedData` is read for the kbKey == null
        // path; the rest is irrelevant.
        val sdJwtCredential = mockk<SecureAreaBoundCredential>(
            moreInterfaces = arrayOf(SdJwtVcCredential::class),
        ) {
            every { identifier } returns credentialId
            every { (this@mockk as SdJwtVcCredential).issuerProvidedData } returns issuerBytes
        }
        val issuedDocument = mockIssuedDocumentForwardingTo(sdJwtCredential)
        val documentManager = mockk<DocumentManager> {
            every { getDocumentById(credentialId) } returns issuedDocument
        }
        val match = mockk<PresentmentCredentialMatch> {
            every { credential } returns matchCredential
            // No claim paths to disclose → minimal disclosure path
            every { claims } returns emptyMap()
        }

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null
        )

        // The compact form is non-empty and terminates with `~` (the SD-JWT framing tilde).
        // No `~` followed by a non-empty KB-JWT segment, because kbKey was null.
        val serialized = result.value
        assertTrue(serialized.isNotEmpty(), "Serialized SD-JWT must be non-empty")
        assertTrue(serialized.endsWith("~"), "Keyless SD-JWT must terminate with the framing `~`")
    }

    /**
     * Regression guard: a verifier asking `["nationalities", null]` (trailing
     * `AllArrayElements` wildcard) must actually receive the `nationalities` array in
     * the resulting SD-JWT.
     *
     * Negative control via `given_name`: it lives in the same issuer-signed credential
     * but the verifier did NOT request it, so it must NOT be reconstructible from the
     * produced VP.
     */
    @Test
    fun `trailing AllArrayElements wildcard discloses parent array claim`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        // Real SD-JWT carrying two selectively-disclosable claims:
        //  - given_name (the "control" — verifier doesn't ask for it)
        //  - nationalities (an array — the verifier asks via wildcard)
        val realSdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"given_name":"Alice","nationalities":["DE","FR"]}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val issuerBytes = ByteString(realSdJwt.compactSerialization.encodeToByteArray())

        val credentialId = "cred-id-wildcard"
        val matchCredential = mockCredential(documentId = credentialId)
        val sdJwtCredential = mockk<SecureAreaBoundCredential>(
            moreInterfaces = arrayOf(SdJwtVcCredential::class),
        ) {
            every { identifier } returns credentialId
            every { (this@mockk as SdJwtVcCredential).issuerProvidedData } returns issuerBytes
        }
        val issuedDocument = mockIssuedDocumentForwardingTo(sdJwtCredential)
        val documentManager = mockk<DocumentManager> {
            every { getDocumentById(credentialId) } returns issuedDocument
        }

        // The verifier's request: ["nationalities", null] — "give me every entry of the
        // nationalities array".
        val nationalitiesWildcard = JsonRequestedClaim(
            vctValues = listOf("urn:eudi:pid:1"),
            claimPath = buildJsonArray {
                add("nationalities")
                add(JsonNull)
            },
        )
        val match = mockk<PresentmentCredentialMatch> {
            every { credential } returns matchCredential
            every { claims } returns mapOf(nationalitiesWildcard to mockk(relaxed = true))
        }

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null,
        )

        // Parse the produced SD-JWT and recreate the disclosed claim set by verifying
        // against the issuer key. [SdJwt.verify] reconstructs every claim whose
        // disclosure is present in the compact form, so this is the cleanest way to
        // observe what the verifier would see on the receiving side.
        val producedSdJwt = SdJwt.fromCompactSerialization(result.value)
        val disclosed = producedSdJwt.verify(issuerKey.publicKey as EcPublicKey)

        assertTrue(
            disclosed.containsKey("nationalities"),
            "Wildcard request must result in the nationalities array being disclosed; " +
                "decoded payload was $disclosed",
        )
        assertTrue(
            !disclosed.containsKey("given_name"),
            "Negative control: given_name was NOT requested, must not be disclosed; " +
                "decoded payload was $disclosed",
        )
        // And to be exact: the disclosed value is the full array, not a single element.
        val nationalitiesValue = disclosed["nationalities"]
        assertTrue(
            nationalitiesValue is JsonArray && nationalitiesValue.size == 2,
            "Expected the entire nationalities array (2 entries) to be disclosed; was $nationalitiesValue",
        )
    }

    /**
     * Trailing integer index: request `["addresses", 0]` must disclose exactly the
     * first address element with every nested field underneath it, and nothing from
     * the second address. Verifies that the matcher does not over-disclose to the
     * full parent array (regression for P0.1).
     */
    @Test
    fun `trailing integer index discloses only the requested element`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val realSdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"addresses":[{"city":"Athens","street":"S1"},{"city":"Berlin","street":"S2"}]}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = realSdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("addresses")
                add(JsonPrimitive(0))
            },
        )

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null,
        )

        val disclosed = SdJwt.fromCompactSerialization(result.value)
            .verify(issuerKey.publicKey)
        val addresses = disclosed["addresses"] as? JsonArray
        // SD-JWT arrays omit non-disclosed elements entirely (unlike objects, which
        // keep `_sd` placeholders). The reconstructed array should hold just the
        // one element the verifier asked for.
        assertTrue(
            addresses != null && addresses.size == 1,
            "Expected only the requested element in the reconstructed array; size=${addresses?.size}",
        )
        val first = addresses[0] as? kotlinx.serialization.json.JsonObject
        assertTrue(
            first != null && first["city"]?.toString()?.contains("Athens") == true,
            "First address must be disclosed in full: $first",
        )
        assertEquals(
            first["street"]?.toString()?.contains("S1"),
            true,
            "All fields of the targeted element must be released: $first"
        )
        // Berlin (the second address) must not appear anywhere in the array.
        assertTrue(
            addresses.none { (it as? kotlinx.serialization.json.JsonObject)?.toString()?.contains("Berlin") == true },
            "Second address element must not be disclosed; addresses=$addresses",
        )
    }

    /**
     * Non-trailing integer index: request `["addresses", 0, "city"]` must disclose
     * only the city of the first address, not the street of the same address and
     * not anything from the second address.
     */
    @Test
    fun `non-trailing integer index discloses only the targeted field`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val realSdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"addresses":[{"city":"Athens","street":"S1"},{"city":"Berlin","street":"S2"}]}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = realSdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("addresses")
                add(JsonPrimitive(0))
                add("city")
            },
        )

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null,
        )

        val disclosed = SdJwt.fromCompactSerialization(result.value)
            .verify(issuerKey.publicKey)
        val first = (disclosed["addresses"] as? JsonArray)?.getOrNull(0)
                as? kotlinx.serialization.json.JsonObject
        assertTrue(
            first != null && first["city"]?.toString()?.contains("Athens") == true,
            "city of first address must be disclosed: $first",
        )
        assertEquals(
            first["street"],
            null,
            "street of first address must NOT be disclosed (over-disclosure): $first"
        )
        val second = (disclosed["addresses"] as? JsonArray)?.getOrNull(1)
                as? kotlinx.serialization.json.JsonObject
        assertTrue(
            second == null || second["city"] == null,
            "Second address must not be disclosed; was $second",
        )
    }

    /**
     * Non-trailing wildcard: request `["addresses", null, "city"]` must disclose the
     * city of every address, but never the street of any address. Confirms the matcher
     * fans the wildcard across all existing indices.
     */
    @Test
    fun `non-trailing wildcard discloses the targeted field of every array element`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val realSdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"addresses":[{"city":"Athens","street":"S1"},{"city":"Berlin","street":"S2"}]}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = realSdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("addresses")
                add(JsonNull)
                add("city")
            },
        )

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null,
        )

        val disclosed = SdJwt.fromCompactSerialization(result.value)
            .verify(issuerKey.publicKey as EcPublicKey)
        val addresses = disclosed["addresses"] as? JsonArray
        assertTrue(addresses != null && addresses.size == 2, "addresses shell missing")
        for (i in 0..1) {
            val obj = addresses[i] as? kotlinx.serialization.json.JsonObject
            assertTrue(
                obj != null && obj["city"] != null,
                "city of address[$i] must be disclosed: $obj",
            )
            assertEquals(
                obj["street"],
                null,
                "street of address[$i] must NOT be disclosed (over-disclosure): $obj"
            )
        }
    }

    /**
     * `address` is one Disclosure whose claim value has sub-claims that are not selectively
     * disclosable (flat structure, RFC 9901 §6.1). A request for `["address", "country"]` would
     * send the whole address, so it is not presented.
     */
    @Test
    fun `sub-claim of a Disclosure with other sub-claims is not presented`(): Unit = runBlocking {
        val sdJwt = SdJwt.createFromMetadata(
            issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256),
            kbKey = null,
            claims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1",""" +
                """"address":{"street_address":"Street 1","locality":"Athens","country":"GR"},""" +
                """"_sd":{"claimNames":["address"]}}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = sdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("address")
                add("country")
            },
        )

        assertFailsWith<IllegalStateException> {
            verifiablePresentationForSdJwtVc(
                resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                match = match,
                documentManager = documentManager,
                keyUnlockData = null,
            )
        }
    }

    /**
     * `address` is one Disclosure whose claim value has the selectively disclosable sub-claim
     * `country` and the sub-claims `street_address` and `locality` in plaintext. A request for
     * `["address", "country"]` would also send the plaintext sub-claims, so it is not presented.
     */
    @Test
    fun `selectively disclosable sub-claim of a Disclosure with plaintext sub-claims is not presented`(): Unit = runBlocking {
        val sdJwt = SdJwt.createFromMetadata(
            issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256),
            kbKey = null,
            claims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1",""" +
                """"address":{"street_address":"Street 1","locality":"Athens","country":"GR",""" +
                """"_sd":{"claimNames":["country"]}},"_sd":{"claimNames":["address"]}}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = sdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("address")
                add("country")
            },
        )

        assertFailsWith<IllegalStateException> {
            verifiablePresentationForSdJwtVc(
                resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                match = match,
                documentManager = documentManager,
                keyUnlockData = null,
            )
        }
    }

    /**
     * `profile` is one Disclosure whose claim value has `country` and a claim that is not requested
     * whose value is an empty array, an empty object or an object with only embedded digests. A
     * request for `["profile", "country"]` would also send that claim, so it is not presented.
     */
    @Test
    fun `claim with an empty or digest-only value in a Disclosure is not presented`(): Unit = runBlocking {
        val otherClaims = listOf(
            """"nicknames":[]""",
            """"nicknames":{}""",
            """"details":{"note":"x","_sd":{"claimNames":["note"]}}""",
        )
        for (otherClaim in otherClaims) {
            val sdJwt = SdJwt.createFromMetadata(
                issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256),
                kbKey = null,
                claims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1",""" +
                    """"profile":{"country":"GR",$otherClaim},"_sd":{"claimNames":["profile"]}}""",
            )
            val (match, documentManager) = matchForRequest(
                issuerCompact = sdJwt.compactSerialization,
                requestPath = buildJsonArray {
                    add("profile")
                    add("country")
                },
            )

            assertFailsWith<IllegalStateException>(otherClaim) {
                verifiablePresentationForSdJwtVc(
                    resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                    match = match,
                    documentManager = documentManager,
                    keyUnlockData = null,
                )
            }
        }
    }

    /**
     * `nationalities` is one Disclosure whose claim value has array elements that are not
     * selectively disclosable. A request for `["nationalities", 0]` would send every element, so
     * it is not presented.
     */
    @Test
    fun `array element of a Disclosure with other array elements is not presented`(): Unit = runBlocking {
        val sdJwt = SdJwt.createFromMetadata(
            issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256),
            kbKey = null,
            claims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1",""" +
                """"nationalities":["GR","DE"],"_sd":{"claimNames":["nationalities"]}}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = sdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("nationalities")
                add(JsonPrimitive(0))
            },
        )

        assertFailsWith<IllegalStateException> {
            verifiablePresentationForSdJwtVc(
                resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                match = match,
                documentManager = documentManager,
                keyUnlockData = null,
            )
        }
    }

    /**
     * `nationalities` is one Disclosure whose claim value has array elements that are not
     * selectively disclosable. A request for `["nationalities", null]` selects every element, so
     * the Disclosure is presented.
     */
    @Test
    fun `Disclosure is presented when all claims in its claim value are selected`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val sdJwt = SdJwt.createFromMetadata(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1",""" +
                """"nationalities":["GR","DE"],"_sd":{"claimNames":["nationalities"]}}""",
        )
        val (match, documentManager) = matchForRequest(
            issuerCompact = sdJwt.compactSerialization,
            requestPath = buildJsonArray {
                add("nationalities")
                add(JsonNull)
            },
        )

        val result = verifiablePresentationForSdJwtVc(
            resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
            match = match,
            documentManager = documentManager,
            keyUnlockData = null,
        )

        val disclosed = SdJwt.fromCompactSerialization(result.value).verify(issuerKey.publicKey)
        assertEquals(
            JsonArray(listOf(JsonPrimitive("GR"), JsonPrimitive("DE"))),
            disclosed["nationalities"],
        )
    }

    /**
     * A request for a whole array or object also presents its elements or sub-claims that are
     * selectively disclosable themselves.
     */
    @Test
    fun `request for a whole array or object presents all its contents`(): Unit = runBlocking {
        val issuerKey = AsymmetricKey.ephemeral(Algorithm.ESP256)
        val nationalities = """["GR","SE"]"""
        val placeOfBirth = """{"locality":"Athens","country":"GR"}"""
        // SdJwt.create makes every claim, array element and sub-claim selectively disclosable.
        val sdJwt = SdJwt.create(
            issuerKey = issuerKey,
            kbKey = null,
            claims = """{"nationalities":$nationalities,"place_of_birth":$placeOfBirth}""",
            nonSdClaims = """{"iss":"https://issuer.example","vct":"urn:eudi:pid:1"}""",
        )
        val expected = mapOf("nationalities" to nationalities, "place_of_birth" to placeOfBirth)

        for ((claimName, value) in expected) {
            val (match, documentManager) = matchForRequest(
                issuerCompact = sdJwt.compactSerialization,
                requestPath = buildJsonArray { add(claimName) },
            )

            val result = verifiablePresentationForSdJwtVc(
                resolvedRequestObject = mockk<ResolvedRequestObject>(relaxed = true),
                match = match,
                documentManager = documentManager,
                keyUnlockData = null,
            )

            val disclosed = SdJwt.fromCompactSerialization(result.value).verify(issuerKey.publicKey)
            assertEquals(
                mapOf(claimName to Json.parseToJsonElement(value)),
                disclosed.filterKeys { it in expected },
            )
        }
    }

    /**
     * Builds a synthetic [PresentmentCredentialMatch] with a single
     * [JsonRequestedClaim] keyed by [requestPath], together with the
     * [DocumentManager] needed to dereference it.
     */
    private fun matchForRequest(
        issuerCompact: String,
        requestPath: JsonArray,
    ): Pair<PresentmentCredentialMatch, DocumentManager> {
        val credentialId = "cred-${requestPath.hashCode()}"
        val issuerBytes = ByteString(issuerCompact.encodeToByteArray())
        val matchCredential = mockCredential(documentId = credentialId)
        val sdJwtCredential = mockk<SecureAreaBoundCredential>(
            moreInterfaces = arrayOf(SdJwtVcCredential::class),
        ) {
            every { identifier } returns credentialId
            every { (this@mockk as SdJwtVcCredential).issuerProvidedData } returns issuerBytes
        }
        val issuedDocument = mockIssuedDocumentForwardingTo(sdJwtCredential)
        val documentManager = mockk<DocumentManager> {
            every { getDocumentById(credentialId) } returns issuedDocument
        }
        val requested = JsonRequestedClaim(
            vctValues = listOf("urn:eudi:pid:1"),
            claimPath = requestPath,
        )
        val match = mockk<PresentmentCredentialMatch> {
            every { credential } returns matchCredential
            every { claims } returns mapOf(requested to mockk(relaxed = true))
        }
        return match to documentManager
    }

    /**
     * Mock a [Credential] whose [Credential.document] exposes the given identifier.
     * That is the only field read by [requireIssuedDocument].
     */
    private fun mockCredential(documentId: String): Credential {
        val mockedDocument = mockk<Document> { every { identifier } returns documentId }
        return mockk<Credential> { every { document } returns mockedDocument }
    }

    /**
     * Mock an [IssuedDocument] whose [IssuedDocument.consumingCredential] routes the
     * test's `block` directly onto [target], wrapping any thrown exception in a
     * [Result.failure] — same surface contract as the production method.
     */
    private fun mockIssuedDocumentForwardingTo(target: SecureAreaBoundCredential): IssuedDocument {
        val doc = mockk<IssuedDocument>()
        coEvery { doc.consumingCredential<Any>(any()) } coAnswers {
            val block = firstArg<suspend SecureAreaBoundCredential.() -> Any>()
            runCatching { block.invoke(target) }
        }
        return doc
    }
}