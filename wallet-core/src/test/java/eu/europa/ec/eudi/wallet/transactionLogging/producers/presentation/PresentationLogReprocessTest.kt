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

package eu.europa.ec.eudi.wallet.transactionLogging.producers.presentation

import eu.europa.ec.eudi.iso18013.transfer.TransferEvent
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.wallet.presentation.PresentationManager
import eu.europa.ec.eudi.wallet.transactionLogging.TransactionLogManager
import eu.europa.ec.eudi.wallet.transactionLogging.model.ClaimInfo
import eu.europa.ec.eudi.wallet.transactionLogging.model.ClaimPath
import eu.europa.ec.eudi.wallet.transactionLogging.model.TransactionEntry
import eu.europa.ec.eudi.wallet.transactionLogging.model.TransactionResult
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import io.mockk.spyk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

/**
 * Tests that processing a request again updates the entry the first processing created.
 */
class PresentationLogReprocessTest {

    private class RecordingLogManager : TransactionLogManager {
        val entries = mutableListOf<TransactionEntry>()
        override fun log(entry: TransactionEntry) {
            entries.add(entry)
        }
    }

    private val request = mockk<Request>()
    private val reprocessed = mockk<RequestProcessor.ProcessedRequest.Success>().also {
        every { it.getOrNull() } returns it
    }
    private val requestedClaim = ClaimInfo(
        credentialIdentifier = "eu.europa.ec.eudi.pid.1",
        claims = listOf(ClaimPath.ofKeys("family_name")),
    )

    /** A listener whose entry is the one a request without matching credentials leaves. */
    private fun listenerAfterUnmatchedRequest(recorder: TransactionLogManager) =
        PresentationLogListener(recorder).apply {
            hasProcessableRequest = true
            log = log.copy(
                transactionResult = TransactionResult.NotCompleted(
                    PresentationLogBuilder.REASON_REQUEST_NOT_SATISFIABLE
                )
            )
            logBuilder = spyk(PresentationLogBuilder()) {
                every { withRequest(any(), request, reprocessed) } answers {
                    firstArg<TransactionEntry.Presentation>()
                        .copy(listOfClaimsRequested = listOf(requestedClaim))
                }
            }
        }

    @Test
    fun `a reprocessed request replaces the requested claims and the reason in the same entry`() {
        val recorder = RecordingLogManager()
        val listener = listenerAfterUnmatchedRequest(recorder)
        val id = listener.log.transactionIdentifier

        listener.recordReprocessedRequest(request, reprocessed)

        val entry = assertIs<TransactionEntry.Presentation>(recorder.entries.single())
        assertEquals(id, entry.transactionIdentifier)
        assertEquals(listOf(requestedClaim), entry.listOfClaimsRequested)
        assertNull(assertIs<TransactionResult.NotCompleted>(entry.transactionResult).reason)
    }

    @Test
    fun `the presentation completes with the requested claims of the reprocessed request`() {
        val recorder = RecordingLogManager()
        val listener = listenerAfterUnmatchedRequest(recorder)

        listener.recordReprocessedRequest(request, reprocessed)
        listener.onTransferEvent(TransferEvent.ResponseSent)

        val entry = assertIs<TransactionEntry.Presentation>(recorder.entries.last())
        assertEquals(TransactionResult.Completed, entry.transactionResult)
        assertEquals(listOf(requestedClaim), entry.listOfClaimsRequested)
    }

    @Test
    fun `a failed reprocessing leaves the entry as it was`() {
        val recorder = RecordingLogManager()
        val listener = listenerAfterUnmatchedRequest(recorder)
        val before = listener.log

        listener.recordReprocessedRequest(
            request,
            RequestProcessor.ProcessedRequest.Failure(UnsupportedOperationException()),
        )

        assertTrue(recorder.entries.isEmpty())
        assertSame(before, listener.log)
    }

    @Test
    fun `a reprocessing after the entry was finalized changes nothing`() {
        val recorder = RecordingLogManager()
        val listener = listenerAfterUnmatchedRequest(recorder)
        listener.logStopped()
        val stopped = listener.log

        listener.recordReprocessedRequest(request, reprocessed)

        assertEquals(1, recorder.entries.size)
        assertSame(stopped, listener.log)
    }

    @Test
    fun `the logger returns the delegate's result and records it`() = runTest {
        val delegate = mockk<PresentationManager>(relaxed = true) {
            coEvery { reprocessRequest(request) } returns reprocessed
        }
        val logger = PresentationLogger(delegate, RecordingLogManager())
        logger.transactionListener = mockk(relaxed = true)

        assertSame(reprocessed, logger.reprocessRequest(request))
        verify { logger.transactionListener.recordReprocessedRequest(request, reprocessed) }
    }
}
