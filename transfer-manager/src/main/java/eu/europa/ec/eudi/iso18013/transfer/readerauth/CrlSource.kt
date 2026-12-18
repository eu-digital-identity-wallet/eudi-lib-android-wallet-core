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

import java.security.cert.X509CRL
import java.security.cert.X509Certificate

/**
 * Supplies the CRLs for the revocation checking of a certification path, for example from a cache,
 * so that they are not downloaded from the distribution points for every validation.
 *
 * The platform's revocation checker verifies each supplied CRL. See [validateCertificationPath] for
 * what happens when a certificate has no supplied CRL.
 *
 * A supplied CRL replaces a download, so a certificate revoked after that CRL was issued is accepted
 * until a newer CRL is supplied or that CRL is past its `nextUpdate`. When two supplied CRLs cover the
 * same certificate, the platform may use either, so supply only the newest.
 *
 * The source is called for every validation that checks revocation, possibly concurrently, so an
 * implementation must be thread safe and bound its own downloads.
 *
 * Kept CRLs show which certificate issuers the wallet met and when, so an implementation should not
 * keep them readable by other parties.
 */
fun interface CrlSource {

    /**
     * Returns the CRLs for the certificates of [certificationPath], which has already been validated
     * against [trustAnchor] without revocation checking. An [InterruptedException] ends the
     * validation; another exception is logged and handled as if no CRLs were returned.
     *
     * @param certificationPath the certificates to check, starting with the signer
     * @param trustAnchor the trusted certificate that issued the last certificate of [certificationPath]
     * @param trustedCertificates the trusted certificates of the validation, [trustAnchor] among them
     */
    @Throws(InterruptedException::class)
    fun crlsFor(
        certificationPath: List<X509Certificate>,
        trustAnchor: X509Certificate,
        trustedCertificates: List<X509Certificate>,
    ): List<X509CRL>
}
