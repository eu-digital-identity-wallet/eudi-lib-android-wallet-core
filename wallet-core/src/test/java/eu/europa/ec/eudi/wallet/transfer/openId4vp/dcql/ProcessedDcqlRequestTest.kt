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
package eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql

import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.openid4vp.dcql.QueryId
import eu.europa.ec.eudi.wallet.registration.RegistrationCertificate
import eu.europa.ec.eudi.wallet.registration.RegistrationCertificateResult
import io.mockk.every
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import org.multipaz.openid.dcql.DcqlCredentialQuery
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.presentment.PresentmentCredentialMatchSourceOpenID4VP
import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentUseCase
import org.multipaz.presentment.PresentmentUseCaseSolution

class ProcessedDcqlRequestTest {

    @Test
    fun `withPresentmentData preserves the resolved relying party registration`() {
        val registration = RegistrationCertificateResult.Verified(
            registration = RegistrationCertificate(name = "Nordic Bank"),
        )
        val request = ProcessedDcqlRequest(
            resolvedRequestObject = mockk(relaxed = true),
            documentManager = mockk(relaxed = true),
            presentmentData = mockk(relaxed = true),
            requester = mockk(relaxed = true),
            trustMetadata = null,
            msoMdocNonce = "nonce",
            readerAuthPolicy = ReaderAuthPolicy.DoNotEnforce(),
            wrpRegistration = registration,
        )

        val copy = request.withPresentmentData(mockk<PresentmentData>(relaxed = true))

        assertSame(registration, copy.wrpRegistration)
    }

    /** The `multiple` flag comes from the query of each match, without a map of flags. */
    @Test
    fun `presentmentSelections groups the matches of a multiple=true query`() {
        val diplomaA = diplomaMatch()
        val diplomaB = diplomaMatch()

        val request = ProcessedDcqlRequest(
            resolvedRequestObject = mockk(relaxed = true),
            documentManager = mockk(relaxed = true),
            presentmentData = oneUseCase(diplomaA, diplomaB),
            requester = mockk(relaxed = true),
            trustMetadata = null,
            msoMdocNonce = "nonce",
            readerAuthPolicy = ReaderAuthPolicy.DoNotEnforce(),
        )

        assertEquals(listOf(listOf(diplomaA, diplomaB)), request.presentmentSelections.map { it.matches })
    }

    /** The deprecated constructor ignores `multipleByQueryId` and keeps the other values. */
    @Suppress("DEPRECATION")
    @Test
    fun `the deprecated constructor ignores multipleByQueryId`() {
        val registration = RegistrationCertificateResult.Verified(
            registration = RegistrationCertificate(name = "Nordic Bank"),
        )
        val diplomaA = diplomaMatch()
        val diplomaB = diplomaMatch()

        val request = ProcessedDcqlRequest(
            resolvedRequestObject = mockk(relaxed = true),
            documentManager = mockk(relaxed = true),
            presentmentData = oneUseCase(diplomaA, diplomaB),
            requester = mockk(relaxed = true),
            trustMetadata = null,
            msoMdocNonce = "nonce",
            readerAuthPolicy = ReaderAuthPolicy.DoNotEnforce(),
            multipleByQueryId = mapOf(QueryId(DIPLOMA) to false),
            wrpRegistration = registration,
        )

        assertEquals(listOf(listOf(diplomaA, diplomaB)), request.presentmentSelections.map { it.matches })
        assertSame(registration, request.wrpRegistration)
    }

    /** A mock match for the query [DIPLOMA], which has `multiple = true`. */
    private fun diplomaMatch(): PresentmentCredentialMatch {
        val credentialQuery = mockk<DcqlCredentialQuery>()
        every { credentialQuery.id } returns DIPLOMA
        every { credentialQuery.multiple } returns true
        return mockk {
            every { source } returns PresentmentCredentialMatchSourceOpenID4VP(credentialQuery = credentialQuery)
        }
    }

    /** One required use case with one solution per match. */
    private fun oneUseCase(vararg matches: PresentmentCredentialMatch) = PresentmentData(
        useCases = listOf(
            PresentmentUseCase(
                optional = false,
                solutions = matches.map { PresentmentUseCaseSolution(matches = listOf(it)) },
            ),
        ),
    )

    private companion object {
        const val DIPLOMA = "diploma"
    }
}
