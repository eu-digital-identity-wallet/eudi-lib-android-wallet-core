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

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlStore
import eu.europa.ec.eudi.wallet.internal.crypto.AndroidKeystoreAeadCipher
import eu.europa.ec.eudi.wallet.internal.crypto.DataSealer
import eu.europa.ec.eudi.wallet.internal.crypto.SealedDataUnreadableException
import java.io.File
import java.io.IOException
import java.net.URI
import java.nio.ByteBuffer
import java.security.KeyStore
import java.security.cert.CertificateFactory
import java.security.cert.X509CRL
import java.time.Instant
import javax.crypto.KeyGenerator
import javax.crypto.Mac
import javax.crypto.SecretKey

/**
 * Keeps each CRL, with when it was downloaded, sealed with [sealer] in a file of [directory]. The
 * names and modification times of the files do not tell which CRLs are kept or when they were
 * downloaded. A file that can never be opened is removed.
 */
internal class EncryptedCrlStore(
    private val directory: File,
    private val sealer: DataSealer,
    macKey: () -> SecretKey,
) : CrlStore {

    private val macKey by lazy(macKey)

    override fun load(uri: URI): CrlStore.StoredCrl? {
        val file = fileFor(uri).takeIf { it.isFile } ?: return null
        val plain = try {
            sealer.open(PURPOSE, uri.toString(), emptyList(), file.readText())
        } catch (e: SealedDataUnreadableException) {
            file.delete()
            return null
        }
        val fetchedAt = Instant.ofEpochMilli(ByteBuffer.wrap(plain, 0, Long.SIZE_BYTES).long)
        val crl = plain.inputStream(Long.SIZE_BYTES, plain.size - Long.SIZE_BYTES)
            .use { CertificateFactory.getInstance("X.509").generateCRL(it) as X509CRL }
        return CrlStore.StoredCrl(crl, fetchedAt)
    }

    override fun save(uri: URI, stored: CrlStore.StoredCrl) {
        val plain = ByteBuffer.allocate(Long.SIZE_BYTES).putLong(stored.fetchedAt.toEpochMilli()).array() + stored.crl.encoded
        val sealed = sealer.seal(PURPOSE, uri.toString(), emptyList(), plain)
        directory.mkdirs()
        // Written aside and renamed, so an interrupted write never destroys the CRL kept before.
        val temporary = File.createTempFile(TEMPORARY_PREFIX, null, directory)
        try {
            temporary.writeText(sealed)
            if (!temporary.setLastModified(0)) throw IOException("cannot reset the time of the CRL of $uri")
            if (!temporary.renameTo(fileFor(uri))) throw IOException("cannot replace the CRL of $uri")
        } catch (e: Throwable) {
            if (!temporary.delete()) e.addSuppressed(IOException("cannot remove $temporary"))
            throw e
        }
        if (!directory.setLastModified(0)) throw IOException("the CRL of $uri is saved, but the time of $directory cannot be reset")
    }

    private fun fileFor(uri: URI): File {
        val mac = Mac.getInstance(MAC_ALGORITHM).run {
            init(macKey)
            doFinal(uri.toString().toByteArray())
        }
        return File(directory, mac.joinToString("") { "%02x".format(it) })
    }

    companion object {
        private const val PURPOSE = "crl_cache"
        private const val MAC_ALGORITHM = "HmacSHA256"
        private const val TEMPORARY_PREFIX = "crl-"
        private const val ANDROID_KEY_STORE = "AndroidKeyStore"
        private const val ENCRYPTION_KEY_ALIAS = "eudi-wallet-crl-cache-encryption"
        private const val MAC_KEY_ALIAS = "eudi-wallet-crl-cache-mac"
        private val macKeyCreationLock = Any()

        /** An [EncryptedCrlStore] whose keys are kept in the Android Keystore. */
        fun inAndroidKeyStore(directory: File) = EncryptedCrlStore(
            directory,
            DataSealer(AndroidKeystoreAeadCipher(ENCRYPTION_KEY_ALIAS)),
            macKey = { androidKeyStoreMacKey() },
        )

        private fun androidKeyStoreMacKey(): SecretKey = synchronized(macKeyCreationLock) {
            val keyStore = KeyStore.getInstance(ANDROID_KEY_STORE).apply { load(null) }
            (keyStore.getKey(MAC_KEY_ALIAS, null) as? SecretKey)?.let { return it }
            KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_HMAC_SHA256, ANDROID_KEY_STORE).apply {
                init(KeyGenParameterSpec.Builder(MAC_KEY_ALIAS, KeyProperties.PURPOSE_SIGN).build())
            }.generateKey()
        }
    }
}
