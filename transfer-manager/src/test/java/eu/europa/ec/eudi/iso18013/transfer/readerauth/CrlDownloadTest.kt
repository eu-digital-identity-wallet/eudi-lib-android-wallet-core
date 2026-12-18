/*
 *  Copyright (c) 2026 European Commission
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

package eu.europa.ec.eudi.iso18013.transfer.readerauth

import com.sun.net.httpserver.HttpServer
import org.junit.After
import org.junit.Test
import java.io.IOException
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.ServerSocket
import java.net.URI
import java.util.concurrent.Executors
import kotlin.concurrent.thread
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.nanoseconds
import kotlin.time.Duration.Companion.seconds

class CrlDownloadTest {

    private val distributionPoints = CrlTestServer()
    private val crl = CrlTestPki(distributionPoints).intermediateCrl()

    private val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0).apply {
        executor = Executors.newCachedThreadPool()
        createContext("/crl") { exchange ->
            val body = crl.encoded
            exchange.sendResponseHeaders(200, body.size.toLong())
            exchange.responseBody.use { it.write(body) }
        }
        // Sends one byte at a time, each well within the read timeout.
        createContext("/slow") { exchange ->
            exchange.sendResponseHeaders(200, 0)
            runCatching {
                exchange.responseBody.use { body ->
                    repeat(200) {
                        body.write(0x30)
                        body.flush()
                        Thread.sleep(50)
                    }
                }
            }
        }
        start()
    }

    // Sends the status line one byte at a time, each well within the read timeout.
    private val slowHeaders = ServerSocket(0, 50, InetAddress.getByName("127.0.0.1")).also { socket ->
        thread(isDaemon = true) {
            while (!socket.isClosed) {
                val connection = runCatching { socket.accept() }.getOrNull() ?: break
                thread(isDaemon = true) {
                    runCatching {
                        connection.use {
                            "HTTP/1.1 200 OK\r\n".repeat(20).forEach { byte ->
                                it.getOutputStream().apply { write(byte.code); flush() }
                                Thread.sleep(50)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun uri(path: String) = URI("http://127.0.0.1:${server.address.port}$path")

    @After
    fun stop() {
        server.stop(0)
        slowHeaders.close()
        distributionPoints.close()
    }

    @Test
    fun `downloads a CRL`() {
        assertEquals(crl, CrlCache.download(uri("/crl")))
    }

    @Test
    fun `a slow response cannot outlast the timeout`() {
        val start = System.nanoTime()
        assertFailsWith<IOException> { CrlCache.download(uri("/slow"), timeout = 500.milliseconds) }
        val elapsed = (System.nanoTime() - start).nanoseconds

        assertTrue(elapsed < 3.seconds, "download took $elapsed")
    }

    @Test
    fun `slow response headers cannot outlast the timeout`() {
        val start = System.nanoTime()
        assertFailsWith<IOException> {
            CrlCache.download(URI("http://127.0.0.1:${slowHeaders.localPort}/crl"), timeout = 500.milliseconds)
        }
        val elapsed = (System.nanoTime() - start).nanoseconds

        assertTrue(elapsed < 3.seconds, "download took $elapsed")
    }

    @Test
    fun `an interrupted download stops reading`() {
        var failure: Throwable? = null
        val download = thread {
            failure = runCatching { CrlCache.download(uri("/slow"), timeout = 30.seconds) }.exceptionOrNull()
        }
        Thread.sleep(300)
        val start = System.nanoTime()
        download.interrupt()
        download.join(5_000)
        val elapsed = (System.nanoTime() - start).nanoseconds

        assertTrue(!download.isAlive && elapsed < 2.seconds, "download still running after $elapsed")
        assertTrue(failure is IOException, "failed with $failure")
    }
}
