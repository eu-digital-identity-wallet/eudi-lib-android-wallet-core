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
package eu.europa.ec.eudi.wallet.trust

import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlSource
import eu.europa.ec.eudi.iso18013.transfer.readerauth.ReaderTrustStore
import eu.europa.ec.eudi.iso18013.transfer.response.ReaderAuthPolicy
import eu.europa.ec.eudi.wallet.logging.Logger
import io.mockk.mockk
import org.junit.Test
import java.util.Collections
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class ReaderAuthenticationConfigBuilderTest {

    private val logger = Logger { }

    @Test
    fun `doNotEnforce keeps the configured trust source`() {
        val trustStore = mockk<ReaderTrustStore>()

        val policy = ReaderAuthenticationConfigBuilder().apply {
            trustSource(trustStore)
            doNotEnforce()
        }.build(etsiSource = null, logger = logger, crlSource = null)

        assertEquals(ReaderAuthPolicy.DoNotEnforce(trustStore), policy)
    }

    @Test
    fun `doNotEnforce without a trust source has no trust store`() {
        val policy = ReaderAuthenticationConfigBuilder().apply {
            doNotEnforce()
        }.build(etsiSource = null, logger = logger, crlSource = null)

        assertEquals(ReaderAuthPolicy.DoNotEnforce(), policy)
    }

    @Test
    fun `the revocation check timeout bounds the validation against the trusted certificates`() {
        CrlTestServer().use { server ->
            val pki = CrlTestPki(server)
            val threads = Collections.synchronizedList(mutableListOf<String>())
            val source = CrlSource { _, _, _ ->
                threads += Thread.currentThread().name
                listOf(pki.rootCrl(), pki.intermediateCrl())
            }
            fun trustStore(configure: ReaderAuthenticationConfigBuilder.() -> Unit) = ReaderAuthenticationConfigBuilder()
                .apply { trustedCertificates(pki.root); configure() }
                .build(etsiSource = null, logger = logger, crlSource = source)
                .readerTrustStore!!

            // with a bound, the validation runs on the worker thread of ReaderTrustStoreImpl
            assertTrue(trustStore { revocationCheckTimeout(10.seconds) }.validateCertificationTrustPath(pki.path))
            assertTrue(trustStore { }.validateCertificationTrustPath(pki.path))
            assertEquals(VALIDATION_THREAD, threads[0])
            assertNotEquals(VALIDATION_THREAD, threads[1])
        }
    }

    @Test
    fun `a revocation check timeout that is not positive is rejected`() {
        assertFailsWith<IllegalArgumentException> { ReaderAuthenticationConfigBuilder().revocationCheckTimeout(Duration.ZERO) }
    }

    private companion object {
        const val VALIDATION_THREAD = "ReaderTrustStore-validation"
    }
}
