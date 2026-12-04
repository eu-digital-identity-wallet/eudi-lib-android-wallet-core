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

package eu.europa.ec.eudi.wallet.presentation

import eu.europa.ec.eudi.iso18013.transfer.TransferManager
import eu.europa.ec.eudi.iso18013.transfer.response.Request
import eu.europa.ec.eudi.iso18013.transfer.response.RequestProcessor
import eu.europa.ec.eudi.iso18013.transfer.response.device.DeviceRequest
import eu.europa.ec.eudi.wallet.dcapi.DCAPIManager
import eu.europa.ec.eudi.wallet.dcapi.DCAPIRequest
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpManager
import eu.europa.ec.eudi.wallet.transfer.openId4vp.OpenId4VpRequest
import eu.europa.ec.eudi.wallet.transfer.openId4vp.dcql.DcqlRequestProcessor
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertNotSame
import kotlin.test.assertSame

class PresentationManagerImplReprocessTest {

    private val processed = mockk<RequestProcessor.ProcessedRequest.Success>()

    @Test
    fun `an OpenID4VP request is processed again by the OpenID4VP request processor`() = runTest {
        val request = mockk<OpenId4VpRequest>()
        val dcqlProcessor = mockk<DcqlRequestProcessor> {
            coEvery { process(request) } returns processed
        }
        val openId4VpManager = mockk<OpenId4VpManager> {
            every { requestProcessor } returns dcqlProcessor
        }
        val manager = PresentationManagerImpl(
            transferManager = mockk(),
            openId4vpManager = openId4VpManager,
        )

        assertSame(processed, manager.reprocessRequest(request))
        coVerify(exactly = 1) { dcqlProcessor.process(request) }
    }

    @Test
    fun `the request is processed off the calling thread`() = runTest {
        val request = mockk<DeviceRequest>()
        var processingThread: Thread? = null
        val deviceProcessor = mockk<RequestProcessor> {
            coEvery { process(request) } answers {
                processingThread = Thread.currentThread()
                processed
            }
        }
        val transferManager = mockk<TransferManager> {
            every { requestProcessor } returns deviceProcessor
        }

        PresentationManagerImpl(transferManager = transferManager).reprocessRequest(request)

        assertNotSame(Thread.currentThread(), processingThread)
    }

    @Test
    fun `a device request is processed again by the transfer manager's request processor`() = runTest {
        val request = mockk<DeviceRequest>()
        val deviceProcessor = mockk<RequestProcessor> {
            coEvery { process(request) } returns processed
        }
        val transferManager = mockk<TransferManager> {
            every { requestProcessor } returns deviceProcessor
        }
        val manager = PresentationManagerImpl(transferManager = transferManager)

        assertSame(processed, manager.reprocessRequest(request))
    }

    @Test
    fun `a DC API request fails, as its picker selection does not survive re-issuance`() = runTest {
        val manager = PresentationManagerImpl(
            transferManager = mockk(),
            dcapiManager = mockk<DCAPIManager>(),
        )

        val result = manager.reprocessRequest(DCAPIRequest(mockk()))

        assertIs<RequestProcessor.ProcessedRequest.Failure>(result)
        assertIs<UnsupportedOperationException>(result.error)
    }

    @Test
    fun `any other request fails`() = runTest {
        val manager = PresentationManagerImpl(transferManager = mockk())

        val result = manager.reprocessRequest(mockk<Request>())

        assertIs<RequestProcessor.ProcessedRequest.Failure>(result)
        assertIs<UnsupportedOperationException>(result.error)
    }
}
