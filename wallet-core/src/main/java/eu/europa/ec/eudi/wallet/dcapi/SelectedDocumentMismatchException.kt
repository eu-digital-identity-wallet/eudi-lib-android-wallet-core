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

import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor

/**
 * The documents selected in the credential picker do not satisfy the request, but the documents in
 * the wallet do.
 *
 * The app can show the error, as for any [DCAPIException], or ask the user whether to continue with
 * [alternatives] and then show them on its consent screen like any processed request.
 *
 * @param alternatives the request processed with all the documents in the wallet that match it.
 */
class SelectedDocumentMismatchException(
    alternatives: RequestProcessor.ProcessedRequest.Success,
) : DCAPIException("The selected document does not satisfy the request") {

    /**
     * The request processed with all the documents in the wallet that match it, or `null` after Java
     * serialization, for example in a `Bundle`.
     */
    @Transient
    val alternatives: RequestProcessor.ProcessedRequest.Success? = alternatives
}
