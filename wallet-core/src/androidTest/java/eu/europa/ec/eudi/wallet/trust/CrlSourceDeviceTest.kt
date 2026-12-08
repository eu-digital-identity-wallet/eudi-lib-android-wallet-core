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

package eu.europa.ec.eudi.wallet.trust

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlCache
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlSource
import eu.europa.ec.eudi.iso18013.transfer.readerauth.ReaderTrustStoreImpl
import eu.europa.ec.eudi.iso18013.transfer.readerauth.RevocationPolicy
import io.ktor.client.HttpClient
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import org.bouncycastle.asn1.x500.X500Name
import org.bouncycastle.asn1.x509.BasicConstraints
import org.bouncycastle.asn1.x509.CRLDistPoint
import org.bouncycastle.asn1.x509.CRLReason
import org.bouncycastle.asn1.x509.DistributionPoint
import org.bouncycastle.asn1.x509.DistributionPointName
import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.GeneralName
import org.bouncycastle.asn1.x509.GeneralNames
import org.bouncycastle.asn1.x509.KeyUsage
import org.bouncycastle.cert.X509v2CRLBuilder
import org.bouncycastle.cert.jcajce.JcaX509CRLConverter
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder
import org.bouncycastle.jce.provider.BouncyCastleProvider
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.math.BigInteger
import java.net.InetAddress
import java.net.ServerSocket
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.Provider
import java.security.Security
import java.security.cert.CertPathValidator
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.security.spec.ECGenParameterSpec
import java.util.Collections
import java.util.Date
import java.util.concurrent.ConcurrentHashMap
import kotlin.concurrent.thread

/**
 * Checks on the device that, with a [CrlSource], the platform's revocation checker uses the supplied
 * CRLs and does not download a missing CRL, and that [withEncryptedStore] keeps the CRLs with the keys of
 * the Android Keystore. The distribution points are on a local HTTP server that records the requests
 * and serves the CRLs a test gives it, else 404; the test APK allows cleartext traffic, so that the
 * requests reach it.
 */
@RunWith(AndroidJUnit4::class)
class CrlSourceDeviceTest {

    private val server = Server()
    private val logs: MutableList<String> = Collections.synchronizedList(mutableListOf())

    private val rootKeys = keyPair()
    private val intermediateKeys = keyPair()
    private val root = certificate(ROOT, rootKeys, ROOT, rootKeys, ca = true, distributionPoint = null)
    private val intermediate = certificate(INTERMEDIATE, intermediateKeys, ROOT, rootKeys, ca = true, server.url("root.crl"))
    private val signer = certificate(SIGNER, keyPair(), INTERMEDIATE, intermediateKeys, ca = false, server.url("intermediate.crl"))
    private val chain = listOf(signer, intermediate, root)

    @After
    fun close() = server.close()

    private fun trustStore(
        policy: RevocationPolicy,
        crlSource: CrlSource?,
        trustedCertificates: List<X509Certificate> = listOf(root),
    ) = ReaderTrustStoreImpl(
        trustedCertificates = trustedCertificates,
        profileValidation = { _, _ -> true },
        errorLogger = { _, message, _ -> logs += message },
        revocationPolicy = policy,
        crlSource = crlSource,
    )

    private fun source(vararg crls: X509CRL) = CrlSource { _, _, _ -> crls.toList() }

    @Test
    fun withoutSourceThePlatformDownloadsTheCrls() {
        assertFalse(trustStore(RevocationPolicy.HardFail, crlSource = null).validateCertificationTrustPath(chain))
        assertTrue(server.requests.isNotEmpty())
    }

    @Test
    fun withSourceTheSuppliedCrlsAreUsedWithoutRequests() {
        val store = trustStore(RevocationPolicy.HardFail, source(crl(ROOT, rootKeys), crl(INTERMEDIATE, intermediateKeys)))
        assertTrue(store.validateCertificationTrustPath(chain))
        assertEquals(emptyList<String>(), server.requests)
    }

    @Test
    fun withSourceASuppliedCrlThatListsTheSignerRejectsIt() {
        val revoking = crl(INTERMEDIATE, intermediateKeys, signer)
        assertFalse(trustStore(RevocationPolicy.HardFail, source(crl(ROOT, rootKeys), revoking)).validateCertificationTrustPath(chain))
        assertEquals(emptyList<String>(), server.requests)
    }

    @Test
    fun withSourceAMissingSignerCrlIsNotDownloaded() {
        val source = source(crl(ROOT, rootKeys))
        assertFalse(trustStore(RevocationPolicy.HardFail, source).validateCertificationTrustPath(chain))
        assertTrue(trustStore(RevocationPolicy.SoftFail, source).validateCertificationTrustPath(chain))
        assertTrue("SIGNER_ACCEPTED_WITHOUT_CRL" in logs)
        assertEquals(emptyList<String>(), server.requests)
    }

    @Test
    fun withEncryptedStoreKeepsTheCrlsAcrossARestartAndDownloadsWithTheClientOfTheFactory() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val directory = File(context.cacheDir, "eudi-crl").apply { deleteRecursively() }
        server.crls["/root.crl"] = crl(ROOT, rootKeys).encoded
        server.crls["/intermediate.crl"] = crl(INTERMEDIATE, intermediateKeys).encoded
        try {
            var factoryCalls = 0
            HttpClient { defaultRequest { header(TEST_CLIENT_HEADER, "1") } }.use { client ->
                val cache = CrlCache.withEncryptedStore(context, httpClientFactory = { factoryCalls++; client })
                assertTrue(trustStore(RevocationPolicy.HardFail, cache).validateCertificationTrustPath(chain))
            }
            // Two downloads, both with the one client of the factory.
            assertEquals(1, factoryCalls)
            assertEquals(setOf("/root.crl", "/intermediate.crl"), server.clientRequests.toSet())
            assertEquals(2, server.requests.size)
            assertEquals(2, directory.listFiles()!!.size)

            server.requests.clear()
            val restarted = CrlCache.withEncryptedStore(context)
            assertTrue(trustStore(RevocationPolicy.HardFail, restarted).validateCertificationTrustPath(chain))
            assertEquals(emptyList<String>(), server.requests)
        } finally {
            directory.deleteRecursively()
        }
    }

    @Test
    fun withSourceSoftFailRejectsACaWhoseSuppliedCrlThePlatformDoesNotUse() {
        // The platform does not accept MD2 signatures, which the library does not check, so it downloads
        // the root CA's CRL and does not get it. BouncyCastle signs and parses that CRL.
        val rsaRootKeys = keyPair("RSA")
        val rsaIntermediateKeys = keyPair("RSA")
        val rsaRoot = certificate(ROOT, rsaRootKeys, ROOT, rsaRootKeys, ca = true, distributionPoint = null)
        val rsaIntermediate = certificate(INTERMEDIATE, rsaIntermediateKeys, ROOT, rsaRootKeys, ca = true, server.url("root.crl"))
        val rsaSigner = certificate(SIGNER, keyPair("RSA"), INTERMEDIATE, rsaIntermediateKeys, ca = false, server.url("intermediate.crl"))
        val rootCrl = crl(ROOT, rsaRootKeys, signatureAlgorithm = "MD2withRSA", provider = BouncyCastleProvider())
        val store = trustStore(RevocationPolicy.SoftFail, source(rootCrl, crl(INTERMEDIATE, rsaIntermediateKeys)), listOf(rsaRoot))
        assertFalse(store.validateCertificationTrustPath(listOf(rsaSigner, rsaIntermediate)))
        assertEquals(listOf("/root.crl"), server.requests)
    }

    @Test
    fun withSourceThePlatformProviderIsUsedWhenBouncyCastleComesFirst() {
        // The platform's own provider named BC also provides the Collection CertStore, so it is put back.
        val platformBc = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME)
        val platformBcPosition = Security.getProviders().indexOf(platformBc) + 1
        Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
        Security.insertProviderAt(BouncyCastleProvider(), 1)
        try {
            assertEquals(BouncyCastleProvider.PROVIDER_NAME, CertPathValidator.getInstance("PKIX").provider.name)
            val store = trustStore(RevocationPolicy.SoftFail, source(crl(ROOT, rootKeys)))
            assertTrue(store.validateCertificationTrustPath(chain))
            assertEquals(emptyList<String>(), server.requests)
            assertEquals("CertPathProvider", Security.getProvider("CertPathProvider")?.name)
        } finally {
            Security.removeProvider(BouncyCastleProvider.PROVIDER_NAME)
            platformBc?.let { Security.insertProviderAt(it, platformBcPosition) }
        }
    }

    private fun keyPair(algorithm: String = "EC"): KeyPair = KeyPairGenerator.getInstance(algorithm).apply {
        if (algorithm == "RSA") initialize(2048) else initialize(ECGenParameterSpec("secp256r1"))
    }.generateKeyPair()

    private fun signatureAlgorithm(keys: KeyPair) =
        if (keys.public.algorithm == "RSA") "SHA256withRSA" else "SHA256withECDSA"

    private fun certificate(
        subject: String,
        keys: KeyPair,
        issuer: String,
        issuerKeys: KeyPair,
        ca: Boolean,
        distributionPoint: String?,
    ): X509Certificate {
        val now = System.currentTimeMillis()
        val builder = JcaX509v3CertificateBuilder(
            X500Name(issuer), BigInteger.valueOf(now), Date(now - HOUR), Date(now + 30 * DAY), X500Name(subject), keys.public,
        ).apply {
            if (ca) {
                addExtension(Extension.basicConstraints, true, BasicConstraints(true))
                addExtension(Extension.keyUsage, true, KeyUsage(KeyUsage.keyCertSign or KeyUsage.cRLSign))
            }
            distributionPoint?.let {
                val name = DistributionPointName(GeneralNames(GeneralName(GeneralName.uniformResourceIdentifier, it)))
                addExtension(Extension.cRLDistributionPoints, false, CRLDistPoint(arrayOf(DistributionPoint(name, null, null))))
            }
        }
        val contentSigner = JcaContentSignerBuilder(signatureAlgorithm(issuerKeys)).build(issuerKeys.private)
        return JcaX509CertificateConverter().getCertificate(builder.build(contentSigner))
    }

    /** A CRL of [issuer] that lists [revoked], signed and parsed with [provider] or the default providers. */
    private fun crl(
        issuer: String,
        issuerKeys: KeyPair,
        vararg revoked: X509Certificate,
        signatureAlgorithm: String = signatureAlgorithm(issuerKeys),
        provider: Provider? = null,
    ): X509CRL {
        val thisUpdate = Date(System.currentTimeMillis() - MINUTE)
        val builder = X509v2CRLBuilder(X500Name(issuer), thisUpdate).apply {
            setNextUpdate(Date(thisUpdate.time + DAY))
            revoked.forEach { addCRLEntry(it.serialNumber, thisUpdate, CRLReason.keyCompromise) }
        }
        val contentSigner = JcaContentSignerBuilder(signatureAlgorithm)
            .apply { provider?.let { setProvider(it) } }
            .build(issuerKeys.private)
        return JcaX509CRLConverter().apply { provider?.let { setProvider(it) } }.getCRL(builder.build(contentSigner))
    }

    /**
     * A local HTTP server on 127.0.0.1 that records the requested paths and serves [crls], else
     * answers 404. On Android, [InetAddress.getLoopbackAddress] is the IPv6 loopback address, so the
     * address is given.
     */
    private class Server : AutoCloseable {
        private val socket = ServerSocket(0, 50, InetAddress.getByAddress(byteArrayOf(127, 0, 0, 1)))
        val requests: MutableList<String> = Collections.synchronizedList(mutableListOf())

        /** The requested paths whose request has the [TEST_CLIENT_HEADER]. */
        val clientRequests: MutableList<String> = Collections.synchronizedList(mutableListOf())

        /** The CRLs to serve, by path. */
        val crls: MutableMap<String, ByteArray> = ConcurrentHashMap()

        init {
            thread(isDaemon = true) {
                while (!socket.isClosed) {
                    val connection = runCatching { socket.accept() }.getOrNull() ?: break
                    connection.use {
                        val reader = it.getInputStream().bufferedReader()
                        val path = reader.readLine().orEmpty().split(" ").getOrElse(1) { "" }
                        val headers = generateSequence { reader.readLine()?.takeIf { line -> line.isNotEmpty() } }.toList()
                        requests += path
                        if (headers.any { header -> header.startsWith("$TEST_CLIENT_HEADER:", ignoreCase = true) }) {
                            clientRequests += path
                        }
                        val body = crls[path]
                        val output = it.getOutputStream()
                        if (body == null) {
                            output.write("HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nConnection: close\r\n\r\n".toByteArray())
                        } else {
                            output.write("HTTP/1.1 200 OK\r\nContent-Length: ${body.size}\r\nConnection: close\r\n\r\n".toByteArray())
                            output.write(body)
                        }
                    }
                }
            }
        }

        fun url(name: String) = "http://127.0.0.1:${socket.localPort}/$name"

        override fun close() = socket.close()
    }

    private companion object {
        const val ROOT = "CN=Device Test Root CA"
        const val INTERMEDIATE = "CN=Device Test Intermediate CA"
        const val SIGNER = "CN=Device Test Signer"
        const val TEST_CLIENT_HEADER = "X-Test-Client"
        const val MINUTE = 60_000L
        const val HOUR = 60 * MINUTE
        const val DAY = 24 * HOUR
    }
}
