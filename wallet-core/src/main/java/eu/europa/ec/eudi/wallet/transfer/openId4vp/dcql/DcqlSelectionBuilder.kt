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

package eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql

import eu.europa.ec.eudi.openid4vp.dcql.QueryId
import org.multipaz.openid.dcql.DcqlCredentialQuery
import org.multipaz.presentment.PresentmentCredentialMatch
import org.multipaz.presentment.PresentmentCredentialMatchSourceOpenID4VP
import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentSelection
import org.multipaz.presentment.PresentmentUseCase
import org.multipaz.presentment.PresentmentUseCaseSolution

/**
 * Builds the list of choices the user can pick from, applying each query's
 * `multiple` flag:
 *  - `multiple = false` (default): each candidate credential becomes its own choice.
 *  - `multiple = true`: all candidates of the query are grouped into one choice.
 *
 * Within one `credential_sets` option of a use case, solutions with the same queries and the
 * same matches for the `multiple = false` queries are merged into one choice holding all their
 * matches; every other solution stays its own choice. So each choice is one solution or the
 * union of such solutions. The query of a match and its `multiple` flag are the
 * `credentialQuery` of the match source; a match without an OpenID4VP source is treated as
 * `multiple = false`.
 * Optional use cases add an extra "skip" pick so the user can leave them out. The final
 * list combines the picks across use cases. When several `credential_sets` name the same
 * query, a choice holds each match of the query once, and a single match when the query has
 * `multiple = false`.
 *
 * @param data the input presentment data.
 * @return the list of choices, or an empty list when nothing can satisfy the request.
 */
internal fun buildMultipleAwareSelections(
    data: PresentmentData,
): List<PresentmentSelection> {

    // The query a match answers, or null when its source is not an OpenID4VP query.
    fun queryOf(match: PresentmentCredentialMatch): DcqlCredentialQuery? =
        (match.source as? PresentmentCredentialMatchSourceOpenID4VP)?.credentialQuery

    fun queryIdOf(match: PresentmentCredentialMatch): QueryId? = queryOf(match)?.id?.let(::QueryId)

    fun allowsMultiple(match: PresentmentCredentialMatch): Boolean = queryOf(match)?.multiple ?: false

    // For each option, merge the solutions that have the same queries and the same matches
    // for the `multiple = false` queries. Each group becomes one pick holding, per query,
    // the distinct matches of its solutions. Solutions in one group have the same length.
    fun picksForOption(
        solutions: List<PresentmentUseCaseSolution>,
    ): List<List<PresentmentCredentialMatch>> =
        solutions
            .groupBy { solution ->
                solution.matches.map { match ->
                    queryIdOf(match) to match.takeUnless { allowsMultiple(it) }
                }
            }
            .values
            .map { group ->
                group.first().matches.indices.flatMap { position ->
                    group.map { it.matches[position] }.distinct()
                }
            }

    // For each use case, gather picks from every option, plus an empty "skip" pick when
    // the use case is optional.
    fun picksForUseCase(
        useCase: PresentmentUseCase,
    ): List<List<PresentmentCredentialMatch>> = buildList {
        if (useCase.optional) add(emptyList())
        useCase.solutions.groupBy { it.optionIndex }.values.forEach { addAll(picksForOption(it)) }
    }

    // Whether each query with `multiple = false` has at most one match.
    fun respectsMultiple(matches: List<PresentmentCredentialMatch>): Boolean {
        val singleQueryIds = matches.filterNot { allowsMultiple(it) }.mapNotNull { queryIdOf(it) }
        return singleQueryIds.size == singleQueryIds.distinct().size
    }

    // Combine the per-use-case picks into the final list of choices. Use cases that name the
    // same query share its matches, so `distinct` keeps each of them once.
    val perUseCase = data.useCases.map { picksForUseCase(it) }
    return cartesianProduct(perUseCase)
        .map { perUseCasePicks -> perUseCasePicks.flatten().distinct() }
        .filter { respectsMultiple(it) }
        .distinctBy { it.toSet() }
        .map { PresentmentSelection(matches = it) }
}

/**
 * Combines the lists into every combination that takes one element from each list:
 * `[[a, b], [c, d, e]] → [[a, c], [a, d], [a, e], [b, c], [b, d], [b, e]]`.
 *
 * Used internally by [buildMultipleAwareSelections]. An empty input gives back a single
 * empty combination (`[[]]`).
 */
private fun <T> cartesianProduct(lists: List<List<T>>): List<List<T>> {
    if (lists.isEmpty()) return listOf(emptyList())
    return lists.fold(listOf(emptyList())) { acc, list ->
        acc.flatMap { prefix -> list.map { item -> prefix + item } }
    }
}