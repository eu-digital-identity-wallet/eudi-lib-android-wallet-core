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

package eu.europa.ec.eudi.iso18013.transfer.internal

import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentSelection
import org.multipaz.presentment.PresentmentCredentialMatch

/**
 * Returns one selection that gathers every credential the wallet has for the request.
 *
 * For each use case it takes the matches of the solutions of the first option. In an
 * ISO 18013-5 presentment each use case has one option, with one solution per credential.
 */
internal fun PresentmentData.flattenToSingleSelection(): PresentmentSelection {
    val allMatches: List<PresentmentCredentialMatch> = useCases
        .flatMap { useCase ->
            val firstOption = useCase.solutions.firstOrNull()?.optionIndex
                ?: return@flatMap emptyList()
            useCase.solutions
                .filter { it.optionIndex == firstOption }
                .flatMap { it.matches }
                .distinct()
        }
    return PresentmentSelection(matches = allMatches)
}