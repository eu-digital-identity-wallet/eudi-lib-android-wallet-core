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

package eu.europa.ec.eudi.wallet.issue.openid4vci.reissue

import eu.europa.ec.eudi.wallet.document.IssuedDocument
import eu.europa.ec.eudi.wallet.internal.d
import eu.europa.ec.eudi.wallet.internal.e
import eu.europa.ec.eudi.wallet.issue.openid4vci.OpenId4VciManager.Companion.TAG
import eu.europa.ec.eudi.wallet.logging.Logger

/**
 * Records [IssuedDocument.reissuable], logging instead of failing the issuance, even when cancelled:
 * the document is already stored and has to be reported issued. Nothing is recorded for a `null`
 * [reissuable].
 */
internal suspend fun IssuedDocument.recordReissuable(
    reissuable: Boolean?,
    logger: Logger?,
) {
    if (reissuable == null) return
    try {
        setReissuable(reissuable)
        logger?.d(TAG, "Document $id reissuable: $reissuable")
    } catch (e: Exception) {
        logger?.e(TAG, "Failed to record whether document $id is reissuable", e)
    }
}
