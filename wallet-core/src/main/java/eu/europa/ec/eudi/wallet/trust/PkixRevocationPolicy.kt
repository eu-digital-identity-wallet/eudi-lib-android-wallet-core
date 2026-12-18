/*
 * Copyright (c) 2023-2026 European Commission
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

/**
 * Defines the PKIX revocation checking policy for ETSI LoTE certificate chain validation.
 *
 * Each policy maps to specific [java.security.cert.PKIXRevocationChecker.Option] flags
 * that control how CRL and OCSP revocation data is fetched and validated during
 * certificate chain verification.
 *
 * **IMPORTANT**: The platform uses an `http://` CRL or OCSP endpoint only if the app's network
 * security configuration permits cleartext traffic to its host; for apps that target Android 9 (API
 * level 28) or higher, it is not permitted by default.
 */
enum class PkixRevocationPolicy {
    /**
     * Disables revocation checking entirely.
     *
     * Sets `isRevocationEnabled = false` on PKIX parameters.
     */
    Disabled,

    /**
     * Enables revocation checking with CRL only, no OCSP fallback, allowing the revocation
     * check to succeed if the CRL cannot be obtained because of a network error.
     * A revoked certificate is still rejected. With a CRL source
     * ([EudiWalletConfig.configureCrlSource][eu.europa.ec.eudi.wallet.EudiWalletConfig.configureCrlSource]),
     * only a missing CRL of the signer is tolerated, and a CA certificate without a CRL is rejected.
     *
     * Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS + NO_FALLBACK + SOFT_FAIL`; with a CRL source,
     * `PREFER_CRLS + NO_FALLBACK`.
     */
    SoftFail,

    /**
     * Enables revocation checking with CRL primary, OCSP fallback. **(Default)**
     *
     * Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS`
     *
     * Attempts CRL first:
     * - If CRL fetch succeeds → uses CRL
     * - If CRL fetch fails → falls back to OCSP
     * - If both fail → validation fails
     */
    CRLPriority,

    /**
     * Enables revocation checking with CRL only, no OCSP fallback.
     *
     * Maps to: `PKIXRevocationChecker.Option.PREFER_CRLS + NO_FALLBACK`
     *
     * Only uses CRL:
     * - If CRL fetch succeeds → uses CRL
     * - If CRL fetch fails → validation fails (no OCSP fallback)
     */
    CRLOnly,

    /**
     * Enables revocation checking with OCSP primary, CRL fallback. Java's default behavior.
     *
     * Maps to: No options (Java's default PKIXRevocationChecker behavior)
     *
     * Attempts OCSP first:
     * - If OCSP fetch succeeds → uses OCSP
     * - If OCSP fetch fails → falls back to CRL
     * - If both fail → validation fails
     */
    OCSPPriority,
}
