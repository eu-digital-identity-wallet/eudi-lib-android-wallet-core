/*
 * Copyright (c) 2024-2025 European Commission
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

package eu.europa.ec.eudi.wallet.dcapi

/**
 * The data of each document that the wallet registers with Android Credential Manager, which uses it
 * to decide which documents the credential picker offers for a request.
 *
 * In both cases the registration has the document type (`docType` or `vct`), the document name, the
 * issuer logo, the protocols and the signature algorithms of the credentials.
 */
enum class DCAPIRegisteredData {

    /**
     * No claims of the document and no values. The picker offers every document of the requested
     * type, also when the document does not have a requested claim, and shows the requested claims
     * without values. The registration also has the claim names that the issuer declares for the
     * document type, whether the document has them or not.
     *
     * Follows OIDFVP-HAIP-ADD-API-01 and ISO/IEC 18013-ADD-API-01 of Commission Implementing
     * Regulation (EU) 2026/1731.
     */
    TYPES_ONLY,

    /**
     * Every claim of the document with its value. The picker offers only the documents that have the
     * requested claims and match the requested values, and shows the claims with their values. For an
     * `org-iso-mdoc` request of version 1.0, a document with at least one requested element is offered.
     *
     * Does not follow OIDFVP-HAIP-ADD-API-01 and ISO/IEC 18013-ADD-API-01 of Commission Implementing
     * Regulation (EU) 2026/1731.
     */
    TYPES_AND_ATTRIBUTES,
}
