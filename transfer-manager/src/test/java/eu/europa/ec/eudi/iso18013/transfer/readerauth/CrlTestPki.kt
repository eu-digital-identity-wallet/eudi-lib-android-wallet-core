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

import com.sun.net.httpserver.HttpServer
import org.bouncycastle.asn1.DERUTF8String
import org.bouncycastle.asn1.x500.RDN
import org.bouncycastle.asn1.x500.X500Name
import org.bouncycastle.asn1.x500.style.BCStyle
import org.bouncycastle.asn1.x509.BasicConstraints
import org.bouncycastle.asn1.x509.CRLDistPoint
import org.bouncycastle.asn1.x509.CRLReason
import org.bouncycastle.asn1.x509.DistributionPoint
import org.bouncycastle.asn1.x509.DistributionPointName
import org.bouncycastle.asn1.x509.Extension
import org.bouncycastle.asn1.x509.GeneralName
import org.bouncycastle.asn1.x509.GeneralNames
import org.bouncycastle.asn1.x509.KeyUsage
import org.bouncycastle.asn1.x509.ReasonFlags
import org.bouncycastle.cert.X509v2CRLBuilder
import org.bouncycastle.cert.jcajce.JcaX509CRLConverter
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter
import org.bouncycastle.cert.jcajce.JcaX509ExtensionUtils
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder
import java.math.BigInteger
import java.net.InetAddress
import java.net.InetSocketAddress
import java.security.KeyPair
import java.security.KeyPairGenerator
import java.security.PublicKey
import java.security.SecureRandom
import java.security.cert.X509CRL
import java.security.cert.X509Certificate
import java.security.spec.ECGenParameterSpec
import java.time.Duration
import java.time.Instant
import java.util.Date
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.CountDownLatch

/**
 * A local HTTP server for CRL distribution points that records the requested paths and answers 404,
 * or, if not [answers], does not answer until it is closed.
 */
internal class CrlTestServer(private val answers: Boolean = true) : AutoCloseable {
    private val server = HttpServer.create(InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0)
    private val closed = CountDownLatch(1)

    /** The requested paths. */
    val requests: MutableList<String> = CopyOnWriteArrayList()

    init {
        server.createContext("/") { exchange ->
            requests += exchange.requestURI.path
            if (!answers) closed.await()
            exchange.sendResponseHeaders(404, -1)
            exchange.close()
        }
        server.start()
    }

    fun url(name: String): String = "http://127.0.0.1:${server.address.port}/$name"

    override fun close() {
        closed.countDown()
        server.stop(0)
    }
}

/** The CRL distribution point of the signer of a [CrlTestPki]. */
internal enum class SignerDistributionPoint {
    /** A distribution point with the URI of the intermediate CA's CRL. */
    Uri,

    /** A distribution point with that URI, for the key compromise reason only. */
    UriForSomeReasons,

    /** A distribution point with a name relative to the CRL issuer. */
    RelativeName,

    /** No CRL distribution points extension. */
    None,
}

/**
 * A root CA, an intermediate CA and a signer, with CRL distribution points on [server]: the
 * intermediate CA's points to `root.crl`, the signer's to `intermediate.crl`.
 *
 * @param keyAlgorithm `EC` or `RSA`
 * @param rootKeyUsage the key usage of the root CA, or `null` for none
 * @param intermediateKeyUsage the key usage of the intermediate CA, or `null` for none
 */
internal class CrlTestPki(
    private val server: CrlTestServer,
    private val keyAlgorithm: String = "EC",
    rootKeyUsage: Int? = KeyUsage.keyCertSign or KeyUsage.cRLSign,
    intermediateKeyUsage: Int? = KeyUsage.keyCertSign or KeyUsage.cRLSign,
    signerDistributionPoint: SignerDistributionPoint = SignerDistributionPoint.Uri,
) {
    private val signatureAlgorithm = if (keyAlgorithm == "RSA") "SHA256withRSA" else "SHA256withECDSA"
    private val rootKeys = keyPair()
    private val intermediateKeys = keyPair()

    val root: X509Certificate =
        certificate(ROOT, rootKeys.public, ROOT, rootKeys, ca = true, keyUsage = rootKeyUsage, distributionPoint = null)

    val intermediate: X509Certificate = certificate(
        INTERMEDIATE, intermediateKeys.public, ROOT, rootKeys, ca = true, keyUsage = intermediateKeyUsage,
        distributionPoint = distributionPoint(server.url("root.crl"), reasons = null),
    )

    val signer: X509Certificate = certificate(
        SIGNER, keyPair().public, INTERMEDIATE, intermediateKeys, ca = false, keyUsage = KeyUsage.digitalSignature,
        distributionPoint = when (signerDistributionPoint) {
            SignerDistributionPoint.Uri -> distributionPoint(server.url("intermediate.crl"), reasons = null)
            SignerDistributionPoint.UriForSomeReasons ->
                distributionPoint(server.url("intermediate.crl"), ReasonFlags(ReasonFlags.keyCompromise))
            SignerDistributionPoint.RelativeName -> CRLDistPoint(
                arrayOf(DistributionPoint(DistributionPointName(DistributionPointName.NAME_RELATIVE_TO_CRL_ISSUER, RDN(BCStyle.CN, DERUTF8String("CRL"))), null, null)),
            )
            SignerDistributionPoint.None -> null
        },
    )

    /** Another signer issued by the intermediate CA, with one distribution point for each of [uris]. */
    fun signerWithDistributionPoints(vararg uris: String): X509Certificate = certificate(
        SIGNER, keyPair().public, INTERMEDIATE, intermediateKeys, ca = false, keyUsage = KeyUsage.digitalSignature,
        distributionPoint = uris.takeIf { it.isNotEmpty() }?.let { CRLDistPoint(it.map { uri -> uriDistributionPoint(uri) }.toTypedArray()) },
    )

    /** The certification path of [signer], without the root CA. */
    val path: List<X509Certificate> = listOf(signer, intermediate)

    /** A CRL of the root CA that lists [revoked], with [extensions]. */
    fun rootCrl(vararg revoked: X509Certificate, extensions: List<Extension> = emptyList()): X509CRL =
        crl(ROOT, rootKeys, revoked.toList(), extensions = extensions)

    /**
     * A CRL of the intermediate CA that lists [revoked] with [reason], issued at [thisUpdate] and valid
     * for [validity], signed with [signatureAlgorithm] and naming the key [authorityKey], with
     * [extensions]. [issuer] and [signingKeys] replace the intermediate CA's name and keys.
     */
    fun intermediateCrl(
        vararg revoked: X509Certificate,
        thisUpdate: Instant = Instant.now().minusSeconds(60),
        validity: Duration = Duration.ofDays(1),
        signatureAlgorithm: String = this.signatureAlgorithm,
        authorityKey: PublicKey = intermediateKeys.public,
        extensions: List<Extension> = emptyList(),
        issuer: String = INTERMEDIATE,
        signingKeys: KeyPair = intermediateKeys,
        reason: Int = CRLReason.keyCompromise,
    ): X509CRL = crl(issuer, signingKeys, revoked.toList(), thisUpdate, validity, signatureAlgorithm, authorityKey, extensions, reason)

    /** A CRL of the root CA signed with [signatureAlgorithm]. */
    fun rootCrlSignedWith(signatureAlgorithm: String): X509CRL =
        crl(ROOT, rootKeys, emptyList(), signatureAlgorithm = signatureAlgorithm)

    /** Another key pair of the key algorithm of this PKI. */
    fun keyPair(): KeyPair = KeyPairGenerator.getInstance(keyAlgorithm).apply {
        if (keyAlgorithm == "RSA") initialize(2048) else initialize(ECGenParameterSpec("secp256r1"))
    }.generateKeyPair()

    private fun distributionPoint(uri: String, reasons: ReasonFlags?) = CRLDistPoint(arrayOf(uriDistributionPoint(uri, reasons)))

    private fun uriDistributionPoint(uri: String, reasons: ReasonFlags? = null) = DistributionPoint(
        DistributionPointName(GeneralNames(GeneralName(GeneralName.uniformResourceIdentifier, uri))),
        reasons,
        null,
    )

    private fun certificate(
        subject: String,
        publicKey: PublicKey,
        issuer: String,
        issuerKeys: KeyPair,
        ca: Boolean,
        keyUsage: Int?,
        distributionPoint: CRLDistPoint?,
    ): X509Certificate {
        val notBefore = Date.from(Instant.now().minus(Duration.ofHours(1)))
        val notAfter = Date.from(Instant.now().plus(Duration.ofDays(30)))
        val builder = JcaX509v3CertificateBuilder(
            X500Name(issuer), BigInteger(64, SecureRandom()), notBefore, notAfter, X500Name(subject), publicKey,
        ).apply {
            if (ca) addExtension(Extension.basicConstraints, true, BasicConstraints(true))
            keyUsage?.let { addExtension(Extension.keyUsage, true, KeyUsage(it)) }
            addExtension(Extension.subjectKeyIdentifier, false, extensionUtils.createSubjectKeyIdentifier(publicKey))
            addExtension(Extension.authorityKeyIdentifier, false, extensionUtils.createAuthorityKeyIdentifier(issuerKeys.public))
            distributionPoint?.let { addExtension(Extension.cRLDistributionPoints, false, it) }
        }
        val contentSigner = JcaContentSignerBuilder(signatureAlgorithm).build(issuerKeys.private)
        return JcaX509CertificateConverter().getCertificate(builder.build(contentSigner))
    }

    private fun crl(
        issuer: String,
        issuerKeys: KeyPair,
        revoked: List<X509Certificate>,
        thisUpdate: Instant = Instant.now().minusSeconds(60),
        validity: Duration = Duration.ofDays(1),
        signatureAlgorithm: String = this.signatureAlgorithm,
        authorityKey: PublicKey = issuerKeys.public,
        extensions: List<Extension> = emptyList(),
        reason: Int = CRLReason.keyCompromise,
    ): X509CRL {
        val builder = X509v2CRLBuilder(X500Name(issuer), Date.from(thisUpdate)).apply {
            setNextUpdate(Date.from(thisUpdate + validity))
            revoked.forEach { addCRLEntry(it.serialNumber, Date.from(thisUpdate), reason) }
            addExtension(Extension.authorityKeyIdentifier, false, extensionUtils.createAuthorityKeyIdentifier(authorityKey))
            extensions.forEach { addExtension(it) }
        }
        val contentSigner = JcaContentSignerBuilder(signatureAlgorithm).build(issuerKeys.private)
        // Parsed by the JDK's provider, so that the CRL does not depend on the providers that other tests
        // install first (Robolectric installs Conscrypt).
        return JcaX509CRLConverter().setProvider("SUN").getCRL(builder.build(contentSigner))
    }

    companion object {
        const val ROOT = "CN=Test Root CA"
        const val INTERMEDIATE = "CN=Test Intermediate CA"
        const val SIGNER = "CN=Test Signer"
        private val extensionUtils = JcaX509ExtensionUtils()
    }
}
