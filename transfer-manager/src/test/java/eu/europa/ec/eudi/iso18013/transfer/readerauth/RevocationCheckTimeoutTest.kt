/*
 *  Copyright (c) 2026 European Commission
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

package eu.europa.ec.eudi.iso18013.transfer.readerauth

import org.junit.After
import org.junit.Test
import java.util.Collections
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

class RevocationCheckTimeoutTest {

    private val logs: MutableList<String> = Collections.synchronizedList(mutableListOf())
    private val servers = mutableListOf<CrlTestServer>()

    @After
    fun close() = servers.forEach { it.close() }

    private fun server(answers: Boolean = true) = CrlTestServer(answers).also { servers += it }

    private fun CrlTestPki.trustStore(policy: RevocationPolicy, crlSource: CrlSource?, timeout: Duration?) =
        ReaderTrustStoreImpl(
            trustedCertificates = listOf(root),
            profileValidation = { _, _ -> true },
            errorLogger = { _, message, _ -> logs += message },
            revocationPolicy = policy,
            crlSource = crlSource,
            revocationCheckTimeout = timeout,
        )

    @Test
    fun `without a source, SoftFail accepts a valid path whose CRL does not arrive within the bound`() {
        val pki = CrlTestPki(server(answers = false))
        assertTrue(pki.trustStore(RevocationPolicy.SoftFail, crlSource = null, TIMEOUT).validateCertificationTrustPath(pki.path))
        assertEquals(listOf("REVOCATION_CHECK_TIMEOUT_TOLERATED"), logs)
    }

    @Test
    fun `without a source, SoftFail rejects a path that is not valid without revocation checking`() {
        // The platform checks the intermediate CA first and waits for its CRL, so it has not checked the
        // signer, which another intermediate CA with the same name issued, when the bound is exceeded.
        val server = server(answers = false)
        val pki = CrlTestPki(server)
        val path = listOf(CrlTestPki(server).signer, pki.intermediate)
        assertFalse(pki.trustStore(RevocationPolicy.SoftFail, crlSource = null, TIMEOUT).validateCertificationTrustPath(path))
        assertEquals(listOf("CERTIFICATE_PATH_ERROR"), logs)
    }

    @Test
    fun `without a source, HardFail fails when the bound is exceeded`() {
        val pki = CrlTestPki(server(answers = false))
        assertFalse(pki.trustStore(RevocationPolicy.HardFail, crlSource = null, TIMEOUT).validateCertificationTrustPath(pki.path))
        assertEquals(listOf("CERTIFICATE_PATH_TIMEOUT"), logs)
    }

    @Test
    fun `with a source, SoftFail fails when the bound is exceeded, and the source is interrupted`() {
        val pki = CrlTestPki(server())
        val release = CountDownLatch(1)
        val interrupted = CountDownLatch(1)
        val source = CrlSource { _, _, _ ->
            try {
                release.await(5, TimeUnit.SECONDS)
            } catch (e: InterruptedException) {
                interrupted.countDown()
                throw e
            }
            emptyList()
        }
        try {
            assertFalse(pki.trustStore(RevocationPolicy.SoftFail, source, TIMEOUT).validateCertificationTrustPath(pki.path))
            assertEquals(listOf("CERTIFICATE_PATH_TIMEOUT"), logs)
            assertTrue(interrupted.await(5, TimeUnit.SECONDS))
        } finally {
            release.countDown()
        }
    }

    @Test
    fun `at most four validations run at once, and the others wait within the bound`() {
        val pki = CrlTestPki(server())
        val release = CountDownLatch(1)
        val calls = AtomicInteger()
        val crls = listOf(pki.rootCrl(), pki.intermediateCrl())
        val source = CrlSource { _, _, _ ->
            calls.incrementAndGet()
            while (runCatching { release.await() }.isFailure) continue
            crls
        }
        val trustStore = pki.trustStore(RevocationPolicy.HardFail, source, TIMEOUT)
        try {
            repeat(6) { assertFalse(trustStore.validateCertificationTrustPath(pki.path)) }
            assertEquals(4, calls.get())
            assertEquals(List(6) { "CERTIFICATE_PATH_TIMEOUT" }, logs)
            assertTrue(ReaderTrustStoreImpl.validationExecutor.queue.isEmpty())
        } finally {
            release.countDown()
        }
        assertTrue(pki.trustStore(RevocationPolicy.HardFail, source, 5.seconds).validateCertificationTrustPath(pki.path))
        assertEquals(5, calls.get())
    }

    @Test
    fun `the validation runs on a worker thread only with a bound, and its failures are logged as without one`() {
        val server = server()
        val pki = CrlTestPki(server)
        val threads = Collections.synchronizedList(mutableListOf<Thread>())
        val source = CrlSource { _, _, _ ->
            threads += Thread.currentThread()
            listOf(pki.rootCrl(), pki.intermediateCrl())
        }
        assertTrue(pki.trustStore(RevocationPolicy.HardFail, source, timeout = null).validateCertificationTrustPath(pki.path))
        assertTrue(pki.trustStore(RevocationPolicy.HardFail, source, 5.seconds).validateCertificationTrustPath(pki.path))
        assertEquals(Thread.currentThread(), threads[0])
        assertNotEquals(Thread.currentThread(), threads[1])

        val untrustedPath = CrlTestPki(server).path
        assertFalse(pki.trustStore(RevocationPolicy.HardFail, source, 5.seconds).validateCertificationTrustPath(untrustedPath))
        assertEquals(listOf("CERTIFICATE_PATH_ERROR"), logs)
    }

    @Test
    fun `a bound that is not positive is rejected`() {
        val pki = CrlTestPki(server())
        assertFailsWith<IllegalArgumentException> { pki.trustStore(RevocationPolicy.HardFail, crlSource = null, Duration.ZERO) }
        assertFailsWith<IllegalArgumentException> { pki.trustStore(RevocationPolicy.HardFail, crlSource = null, (-1).seconds) }
    }

    private companion object {
        val TIMEOUT = 300.milliseconds
    }
}
