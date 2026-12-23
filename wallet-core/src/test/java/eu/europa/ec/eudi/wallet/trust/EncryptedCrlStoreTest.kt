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

import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlStore
import eu.europa.ec.eudi.wallet.internal.crypto.AeadCipher
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.crypto.SoftwareAeadCipher
import eu.europa.ec.eudi.wallet.testCrl
import io.mockk.every
import io.mockk.mockkStatic
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.io.IOException
import java.net.URI
import java.time.Instant
import java.util.Base64
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class EncryptedCrlStoreTest {

    @get:Rule
    val folder = TemporaryFolder()

    private val cipher = SoftwareAeadCipher()
    private val macKey: SecretKey = KeyGenerator.getInstance("HmacSHA256").generateKey()
    private val uri = URI("https://example.com/crl")
    private val crl = testCrl(42)
    private val fetchedAt = Instant.ofEpochMilli(1_790_000_000_000)

    private fun store(cipher: AeadCipher = this.cipher) = EncryptedCrlStore(folder.root, DataSealer(cipher), { macKey })

    @Test
    fun `a saved CRL is loaded back with when it was downloaded`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))

        val loaded = store().load(uri)!!
        assertEquals(crl, loaded.crl)
        assertEquals(fetchedAt, loaded.fetchedAt)
    }

    @Test
    fun `nothing is loaded for a distribution point that was not saved`() {
        assertNull(store().load(uri))
    }

    @Test
    fun `the file reveals neither the distribution point, the CRL nor when it was downloaded`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))

        val file = folder.root.listFiles()!!.single()
        assertFalse(file.name.contains("example"))
        // The sealed CRL is Base64 text, so the bytes are searched after decoding it.
        val content = Base64.getDecoder().decode(file.readText())
        assertFalse(content.containsSubArray(crl.issuerX500Principal.encoded))
        assertFalse(content.containsSubArray(crl.encoded.copyOfRange(0, 32)))
        assertEquals(0, file.lastModified())
        assertEquals(0, folder.root.lastModified())
    }

    @Test
    fun `a file moved to another distribution point is not loaded`() {
        val other = URI("https://example.com/other")
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        store().save(other, CrlStore.StoredCrl(testCrl(), fetchedAt))
        val files = folder.root.listFiles()!!.sortedBy { it.name }
        val swapped = files[0].readBytes()
        files[0].writeBytes(files[1].readBytes())
        files[1].writeBytes(swapped)

        assertNull(store().load(uri))
        assertNull(store().load(other))
    }

    @Test
    fun `a file that another key sealed is not loaded and is removed`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))

        assertNull(store(SoftwareAeadCipher()).load(uri))
        assertEquals(0, folder.root.listFiles()!!.size)
    }

    @Test
    fun `a failure that may be temporary keeps the file`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        val unavailable = object : AeadCipher {
            override fun encrypt(plaintext: ByteArray, associatedData: ByteArray) = error("not used")
            override fun decrypt(ivAndCiphertext: ByteArray, associatedData: ByteArray): ByteArray =
                throw IllegalStateException("key store busy")
        }

        assertFailsWith<IllegalStateException> { store(unavailable).load(uri) }
        assertEquals(1, folder.root.listFiles()!!.size)
    }

    @Test
    fun `saving again replaces the CRL`() {
        val newer = testCrl()
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        store().save(uri, CrlStore.StoredCrl(newer, fetchedAt.plusSeconds(60)))

        assertEquals(1, folder.root.listFiles()!!.size)
        assertContentEquals(newer.encoded, store().load(uri)!!.crl.encoded)
        assertTrue(store().load(uri)!!.fetchedAt.isAfter(fetchedAt))
    }

    @Test
    fun `a CRL that cannot be saved is reported and leaves no temporary file`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        val file = folder.root.listFiles()!!.single()
        assertTrue(file.delete())
        assertTrue(File(file, "occupied").mkdirs())

        assertFailsWith<IOException> { store().save(uri, CrlStore.StoredCrl(crl, fetchedAt)) }
        assertEquals(listOf(file), folder.root.listFiles()!!.toList())
    }

    @Test
    fun `a directory whose time cannot be reset is reported and the CRL is kept`() {
        val directory = object : File(folder.root.path) {
            override fun setLastModified(time: Long) = false
        }

        assertFailsWith<IOException> {
            EncryptedCrlStore(directory, DataSealer(cipher), { macKey }).save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        }
        assertEquals(crl, store().load(uri)!!.crl)
    }

    @Test
    fun `a CRL whose time cannot be reset is not saved and the previous one is kept`() {
        store().save(uri, CrlStore.StoredCrl(crl, fetchedAt))
        val temporary = object : File(folder.root, "crl-new.tmp") {
            override fun setLastModified(time: Long) = false
        }

        mockkStatic(File::class) {
            every { File.createTempFile(any(), any(), any()) } returns temporary
            assertFailsWith<IOException> { store().save(uri, CrlStore.StoredCrl(testCrl(), fetchedAt.plusSeconds(60))) }
        }

        assertFalse(temporary.exists())
        val kept = store().load(uri)!!
        assertEquals(crl, kept.crl)
        assertEquals(fetchedAt, kept.fetchedAt)
    }

    @Test
    fun `a temporary file that cannot be removed does not hide why the save failed`() {
        val failure = IllegalStateException("key store busy")
        // The key is asked for after the temporary file is written.
        val store = EncryptedCrlStore(folder.root, DataSealer(cipher), {
            val temporary = folder.root.listFiles()!!.single()
            assertTrue(temporary.delete())
            assertTrue(File(temporary, "occupied").mkdirs())
            throw failure
        })

        val thrown = assertFailsWith<IllegalStateException> { store.save(uri, CrlStore.StoredCrl(crl, fetchedAt)) }
        assertSame(failure, thrown)
        assertIs<IOException>(thrown.suppressed.single())
    }

    private fun ByteArray.containsSubArray(part: ByteArray): Boolean =
        (0..size - part.size).any { start -> part.indices.all { this[start + it] == part[it] } }
}
