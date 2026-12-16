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
import io.mockk.every
import io.mockk.mockk
import org.multipaz.openid.dcql.DcqlCredentialQuery
import org.multipaz.presentment.PresentmentCredentialMatchSourceOpenID4VP
import org.multipaz.presentment.PresentmentData
import org.multipaz.presentment.PresentmentUseCase
import org.multipaz.presentment.PresentmentUseCaseSolution
import org.multipaz.presentment.PresentmentCredentialMatch
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Tests for [buildMultipleAwareSelections]. Covers how the per-query `multiple` flag
 * shapes the list of options, the default when the flag is missing, mixed flags across
 * queries, how optional and multi-option use cases are handled, options whose solutions
 * are not every combination of their matches, and a query named in several `credential_sets`.
 */
class DcqlSelectionBuilderTest {

    /** With `multiple = false`, two candidates produce two options — one per credential. */
    @Test
    fun `multiple=false with 2 matches expands into 2 single-match selections`() {
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = oneSetOneOption(matches = listOf(mdlA, mdlB))

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("mdl") to false),
        )

        assertEquals(2, selections.size, "multiple=false should fan out per match")
        assertEquals(listOf(listOf(mdlA), listOf(mdlB)), selections.map { it.matches })
    }

    /** With `multiple = true`, two candidates are grouped into one option containing both. */
    @Test
    fun `multiple=true with 2 matches collapses into a single selection`() {
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = oneSetOneOption(matches = listOf(mdlA, mdlB))

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("mdl") to true),
        )

        assertEquals(1, selections.size, "multiple=true should bundle matches into one selection")
        assertEquals(listOf(mdlA, mdlB), selections.single().matches)
    }

    /** A missing entry in `multipleByQueryId` is treated as `false`. */
    @Test
    fun `missing multiple flag defaults to false (fan-out)`() {
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = oneSetOneOption(matches = listOf(mdlA, mdlB))

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf("other-query" to true).mapKeys { (k, _) -> QueryId(k) },
        )

        assertEquals(2, selections.size)
        assertEquals(listOf(listOf(mdlA), listOf(mdlB)), selections.map { it.matches })
    }

    /**
     * Two queries with different flags. The `multiple = false` query gives one option per
     * candidate; the `multiple = true` query groups its candidates into one. The final list
     * pairs every single-candidate option of the first query with the grouped option of
     * the second.
     */
    @Test
    fun `mixed multiple flags combine fan-out and bundle`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = PresentmentData(
            useCases = listOf(
                singleQueryUseCase(optional = false, matches = listOf(pidA, pidB)),
                singleQueryUseCase(optional = false, matches = listOf(mdlA, mdlB)),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(
                QueryId("pid") to false,
                QueryId("mdl") to true,
            ),
        )

        assertEquals(2, selections.size, "expected 2 variants: one per pid × one bundled mdl pair")
        val flattened = selections.map { it.matches }
        assertTrue(listOf(pidA, mdlA, mdlB) in flattened)
        assertTrue(listOf(pidB, mdlA, mdlB) in flattened)
    }

    /** `multiple = true` with a single candidate produces one option containing that match. */
    @Test
    fun `multiple=true with 1 match yields one selection of one match`() {
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val data = oneSetOneOption(matches = listOf(mdlA))

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("mdl") to true),
        )

        assertEquals(1, selections.size)
        assertEquals(listOf(mdlA), selections.single().matches)
    }

    /** An optional use case with `multiple = true` produces two options: skip it, or include all its matches. */
    @Test
    fun `optional use case with multiple=true emits both skip and bundle variants`() {
        val loyaltyA = matchWithQueryId(QueryId("loyalty"))
        val loyaltyB = matchWithQueryId(QueryId("loyalty"))
        val data = PresentmentData(
            useCases = listOf(
                singleQueryUseCase(optional = true, matches = listOf(loyaltyA, loyaltyB)),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("loyalty") to true),
        )

        assertEquals(2, selections.size)
        assertTrue(selections.any { it.matches.isEmpty() }, "expected a skip variant")
        assertTrue(
            selections.any { it.matches == listOf(loyaltyA, loyaltyB) },
            "expected a variant bundling both loyalty matches",
        )
    }

    /**
     * In a use case with two options, each option produces its own entry in the output. The
     * `multiple` flag is still applied within each option to the matches of the query it
     * refers to.
     */
    @Test
    fun `use case with multiple options applies multiple flag inside each option`() {
        val optionAMdlA = matchWithQueryId(QueryId("mdl"))
        val optionAMdlB = matchWithQueryId(QueryId("mdl"))
        val optionBPidA = matchWithQueryId(QueryId("pid"))
        val data = PresentmentData(
            useCases = listOf(
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(optionAMdlA), optionIndex = 0),
                        PresentmentUseCaseSolution(matches = listOf(optionAMdlB), optionIndex = 0),
                        PresentmentUseCaseSolution(matches = listOf(optionBPidA), optionIndex = 1),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(
                QueryId("mdl") to true,
                QueryId("pid") to false,
            ),
        )

        assertEquals(2, selections.size, "expected one variant per option")
        val flattened = selections.map { it.matches }
        assertTrue(listOf(optionAMdlA, optionAMdlB) in flattened, "mdl option bundles both matches")
        assertTrue(listOf(optionBPidA) in flattened, "pid option keeps single match")
    }

    /**
     * An option with two queries has one solution per combination of their matches. The
     * candidates of each query are taken from its position in the solutions, so the `multiple`
     * flag still applies per query.
     */
    @Test
    fun `option with two queries applies multiple flag per query`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = PresentmentData(
            useCases = listOf(
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pidA, mdlA)),
                        PresentmentUseCaseSolution(matches = listOf(pidA, mdlB)),
                        PresentmentUseCaseSolution(matches = listOf(pidB, mdlA)),
                        PresentmentUseCaseSolution(matches = listOf(pidB, mdlB)),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(
                QueryId("pid") to false,
                QueryId("mdl") to true,
            ),
        )

        assertEquals(
            listOf(listOf(pidA, mdlA, mdlB), listOf(pidB, mdlA, mdlB)),
            selections.map { it.matches },
        )
    }

    /** An option whose solutions are not every combination offers only those solutions. */
    @Test
    fun `option offers only the combinations its solutions hold`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val mdlA = matchWithQueryId(QueryId("mdl"))
        val mdlB = matchWithQueryId(QueryId("mdl"))
        val data = PresentmentData(
            useCases = listOf(
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pidA, mdlA)),
                        PresentmentUseCaseSolution(matches = listOf(pidB, mdlB)),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false, QueryId("mdl") to false),
        )

        assertEquals(listOf(listOf(pidA, mdlA), listOf(pidB, mdlB)), selections.map { it.matches })
    }

    /**
     * `multiple = true` merges only the solutions that share the matches of the
     * `multiple = false` queries.
     */
    @Test
    fun `multiple=true merges only solutions that share the other matches`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val diplomaA = matchWithQueryId(QueryId("diploma"))
        val diplomaB = matchWithQueryId(QueryId("diploma"))
        val data = PresentmentData(
            useCases = listOf(
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pidA, diplomaA)),
                        PresentmentUseCaseSolution(matches = listOf(pidB, diplomaB)),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false, QueryId("diploma") to true),
        )

        assertEquals(
            listOf(listOf(pidA, diplomaA), listOf(pidB, diplomaB)),
            selections.map { it.matches },
        )
    }

    /**
     * Solutions of different queries in the same option stay separate options, whichever
     * comes first, even when the extra query has `multiple = true`.
     */
    @Test
    fun `solutions of different lengths in one option stay separate`() {
        val pid = matchWithQueryId(QueryId("pid"))
        val loyalty = matchWithQueryId(QueryId("loyalty"))
        val pidOnly = PresentmentUseCaseSolution(matches = listOf(pid))
        val pidAndLoyalty = PresentmentUseCaseSolution(matches = listOf(pid, loyalty))

        for (solutions in listOf(listOf(pidOnly, pidAndLoyalty), listOf(pidAndLoyalty, pidOnly))) {
            val data = PresentmentData(
                useCases = listOf(PresentmentUseCase(optional = false, solutions = solutions)),
            )

            val selections = buildMultipleAwareSelections(
                data = data,
                multipleByQueryId = mapOf(QueryId("pid") to false, QueryId("loyalty") to true),
            )

            assertEquals(solutions.map { it.matches }, selections.map { it.matches })
        }
    }

    /** Solutions in the same option whose `multiple = true` queries differ are not merged. */
    @Test
    fun `solutions with different multiple queries in one option stay separate`() {
        val pid = matchWithQueryId(QueryId("pid"))
        val loyalty = matchWithQueryId(QueryId("loyalty"))
        val diploma = matchWithQueryId(QueryId("diploma"))
        val data = PresentmentData(
            useCases = listOf(
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pid, loyalty)),
                        PresentmentUseCaseSolution(matches = listOf(pid, diploma)),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(
                QueryId("pid") to false,
                QueryId("loyalty") to true,
                QueryId("diploma") to true,
            ),
        )

        assertEquals(listOf(listOf(pid, loyalty), listOf(pid, diploma)), selections.map { it.matches })
    }

    /** One credential answers a query once, even when two required sets name the query. */
    @Test
    fun `query named in two sets with one credential is answered once`() {
        val pid = matchWithQueryId(QueryId("pid"))
        val data = PresentmentData(
            useCases = List(2) { singleQueryUseCase(optional = false, matches = listOf(pid)) },
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false),
        )

        assertEquals(listOf(listOf(pid)), selections.map { it.matches })
    }

    /** With `multiple = false`, no choice gives a query named in two sets two credentials. */
    @Test
    fun `multiple=false query named in two sets yields one choice per credential`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val data = PresentmentData(
            useCases = List(2) { singleQueryUseCase(optional = false, matches = listOf(pidA, pidB)) },
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false),
        )

        assertEquals(listOf(listOf(pidA), listOf(pidB)), selections.map { it.matches })
    }

    /** The optional set is answered with the credential picked for the required set. */
    @Test
    fun `required and optional set naming the same query share its credential`() {
        val pidA = matchWithQueryId(QueryId("pid"))
        val pidB = matchWithQueryId(QueryId("pid"))
        val mdl = matchWithQueryId(QueryId("mdl"))
        val data = PresentmentData(
            useCases = listOf(
                singleQueryUseCase(optional = false, matches = listOf(pidA, pidB)),
                PresentmentUseCase(
                    optional = true,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pidA, mdl)),
                        PresentmentUseCaseSolution(matches = listOf(pidB, mdl)),
                    ),
                ),
            ),
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false, QueryId("mdl") to false),
        )

        assertEquals(
            listOf(listOf(pidA), listOf(pidA, mdl), listOf(pidB), listOf(pidB, mdl)),
            selections.map { it.matches },
        )
    }

    /** With `multiple = true`, each credential appears once when two sets name the query. */
    @Test
    fun `multiple=true query named in two sets is grouped once`() {
        val diplomaA = matchWithQueryId(QueryId("diploma"))
        val diplomaB = matchWithQueryId(QueryId("diploma"))
        val data = PresentmentData(
            useCases = List(2) { singleQueryUseCase(optional = false, matches = listOf(diplomaA, diplomaB)) },
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("diploma") to true),
        )

        assertEquals(listOf(listOf(diplomaA, diplomaB)), selections.map { it.matches })
    }

    /** Two sets with the same options give the same credentials in either order only once. */
    @Test
    fun `choices with the same matches in another order are not repeated`() {
        val pid = matchWithQueryId(QueryId("pid"))
        val mdl = matchWithQueryId(QueryId("mdl"))
        val data = PresentmentData(
            useCases = List(2) {
                PresentmentUseCase(
                    optional = false,
                    solutions = listOf(
                        PresentmentUseCaseSolution(matches = listOf(pid), optionIndex = 0),
                        PresentmentUseCaseSolution(matches = listOf(mdl), optionIndex = 1),
                    ),
                )
            },
        )

        val selections = buildMultipleAwareSelections(
            data = data,
            multipleByQueryId = mapOf(QueryId("pid") to false, QueryId("mdl") to false),
        )

        assertEquals(listOf(listOf(pid), listOf(pid, mdl), listOf(mdl)), selections.map { it.matches })
    }

    // ── Helpers ────────────────────────────────────────────────────────────────

    /**
     * Build a mock match whose source reports the given [QueryId]. That is the only field
     * the function under test reads from the match, so the rest is left as a plain mock.
     */
    private fun matchWithQueryId(queryId: QueryId): PresentmentCredentialMatch {
        val credentialQuery = mockk<DcqlCredentialQuery> {
            every { id } returns queryId.value
        }
        return mockk<PresentmentCredentialMatch> {
            every { source } returns PresentmentCredentialMatchSourceOpenID4VP(credentialQuery = credentialQuery)
        }
    }

    /** Builds the default DCQL layout: one use case for one query. */
    private fun oneSetOneOption(
        matches: List<PresentmentCredentialMatch>,
        optional: Boolean = false,
    ): PresentmentData = PresentmentData(
        useCases = listOf(singleQueryUseCase(optional = optional, matches = matches)),
    )

    /** Builds a [PresentmentUseCase] for one query, with one solution per match. */
    private fun singleQueryUseCase(
        optional: Boolean,
        matches: List<PresentmentCredentialMatch>,
    ): PresentmentUseCase = PresentmentUseCase(
        optional = optional,
        solutions = matches.map { PresentmentUseCaseSolution(matches = listOf(it)) },
    )
}