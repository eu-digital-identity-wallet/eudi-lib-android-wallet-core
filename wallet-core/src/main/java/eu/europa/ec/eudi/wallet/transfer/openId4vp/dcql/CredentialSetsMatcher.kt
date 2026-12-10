/*
 * Copyright (c) 2025 European Commission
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

package eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql

import eu.europa.ec.eudi.openid4vp.dcql.CredentialSets
import eu.europa.ec.eudi.openid4vp.dcql.Credentials
import eu.europa.ec.eudi.openid4vp.dcql.QueryId
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.presentment.PresentmentUseCase
import org.multipaz.presentment.PresentmentUseCaseSolution
import org.multipaz.util.generateAllPaths

/**
 * Builds the [PresentmentUseCase]s that represent a verifier's DCQL `credentials` /
 * `credential_sets` rules over the matches found for each query.
 *
 *  - **No `credential_sets`** (OpenID4VP §6.4.2): each [Credentials] entry is required.
 *    Every query must have at least one match, otherwise the request is unsatisfiable
 *    and an empty list is returned. When all queries are satisfied, each becomes its
 *    own non-optional [PresentmentUseCase] with one [PresentmentUseCaseSolution] per match.
 *
 *  - **With `credential_sets`**: each set becomes one [PresentmentUseCase]. An option is
 *    "satisfied" iff every credential id it references has at least one match. Each
 *    satisfied option adds one [PresentmentUseCaseSolution] per combination of matches,
 *    one match per id in the option's order, with the option's index. A required set with
 *    no satisfied option makes the whole request unsatisfiable; optional sets that aren't
 *    satisfied are omitted.
 *
 * A use case allows multiple solutions when one of its queries has `multiple = true`.
 * Returning an empty list signals "request cannot be satisfied" to the caller.
 */
internal class CredentialSetsMatcher {

    /**
     * @throws IllegalArgumentException when an option has more Credential Queries or more
     *   combinations of matches than [generateAllPaths] allows
     */
    fun toPresentmentUseCases(
        credentials: Credentials,
        credentialSets: CredentialSets?,
        matchesByQueryId: Map<QueryId, List<PresentmentCredentialMatch>>
    ): List<PresentmentUseCase> {
        val multipleByQueryId = credentials.value.associate { it.id to it.multipleOrDefault }

        if (credentialSets == null || credentialSets.value.isEmpty()) {
            // Per OpenID4VP §6.4.2: every credentials entry is required when credential_sets
            // is absent. If any query has no matches, the request is unsatisfiable.
            val useCases = mutableListOf<PresentmentUseCase>()
            for (query in credentials.value) {
                val matches = matchesByQueryId[query.id].orEmpty()
                if (matches.isEmpty()) return emptyList()
                useCases.add(
                    PresentmentUseCase(
                        optional = false,
                        solutions = matches.map { PresentmentUseCaseSolution(matches = listOf(it)) },
                        allowMultiple = query.multipleOrDefault,
                    )
                )
            }
            return useCases
        }

        val useCases = mutableListOf<PresentmentUseCase>()
        for (csq in credentialSets.value) {
            val required = csq.requiredOrDefault
            val solutions = mutableListOf<PresentmentUseCaseSolution>()

            csq.options.forEachIndexed { optionIndex, option ->
                val ids = option.value.toList()
                val allSatisfied = ids.all { id ->
                    !matchesByQueryId[id].isNullOrEmpty()
                }
                if (!allSatisfied) return@forEachIndexed

                val candidates = ids.map { id -> matchesByQueryId.getValue(id) }
                for (path in candidates.map { it.size }.generateAllPaths()) {
                    solutions.add(
                        PresentmentUseCaseSolution(
                            matches = path.mapIndexed { position, index -> candidates[position][index] },
                            optionIndex = optionIndex,
                        )
                    )
                }
            }

            if (solutions.isEmpty() && required) {
                // A required set has no satisfied option — the whole request fails.
                return emptyList()
            }
            if (solutions.isNotEmpty()) {
                useCases.add(
                    PresentmentUseCase(
                        optional = !required,
                        solutions = solutions,
                        allowMultiple = csq.options.any { option ->
                            option.value.any { id -> multipleByQueryId[id] == true }
                        },
                    )
                )
            }
        }
        return useCases
    }
}
