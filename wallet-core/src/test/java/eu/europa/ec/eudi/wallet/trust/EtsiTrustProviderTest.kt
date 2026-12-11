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
package eu.europa.ec.eudi.wallet.trust

import android.content.Context
import eu.europa.ec.eudi.etsi119602.consultation.ParseJwt
import eu.europa.ec.eudi.etsi119602.consultation.VerifyJwtSignature
import eu.europa.ec.eudi.etsi119602.datamodel.ListOfTrustedEntitiesClaims
import eu.europa.ec.eudi.etsi119602.datamodel.Uri
import eu.europa.ec.eudi.etsi1196x2.consultation.AttestationClassifications
import eu.europa.ec.eudi.etsi1196x2.consultation.SupportedLists
import eu.europa.ec.eudi.etsi1196x2.consultation.VerificationContext
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.JsonObject
import java.io.File
import java.nio.file.Files
import java.security.cert.X509Certificate
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class EtsiTrustProviderTest {

    private lateinit var cacheDir: File

    @BeforeTest
    fun setUp() {
        cacheDir = Files.createTempDirectory("etsi-trust-provider-test").toFile()
    }

    @AfterTest
    fun tearDown() {
        cacheDir.deleteRecursively()
    }

    @Test
    fun `custom LoTE JWT parser receives the downloaded LoTE`() = runTest {
        val parsed = mutableListOf<String>()
        val parser = ParseJwt<JsonObject, ListOfTrustedEntitiesClaims> { jwt ->
            parsed += jwt
            ParseJwt.Outcome.ParseFailed(IllegalArgumentException("not a LoTE"))
        }
        val provider = provider(
            EtsiTrustConfigBuilder().apply {
                loteLocations(SupportedLists(pidProviders = Uri(PID_PROVIDERS)))
                classifications(AttestationClassifications())
                jwtSignatureVerifier(acceptAllSignatures)
                loteJwtParser(parser)
            }.build()
        )

        runCatching {
            provider.isChainTrusted(listOf(mockk<X509Certificate>()), VerificationContext.PID)
        }

        assertEquals(listOf(SERVED_LOTE), parsed)
    }

    private fun provider(config: EtsiTrustConfig): EtsiTrustProvider {
        val context = mockk<Context> { every { cacheDir } returns this@EtsiTrustProviderTest.cacheDir }
        return EtsiTrustProvider(
            config = config,
            context = context,
            ktorHttpClientFactory = {
                HttpClient(MockEngine { request ->
                    check(request.url.toString() == PID_PROVIDERS) { "Unexpected request ${request.url}" }
                    respond(
                        content = SERVED_LOTE,
                        status = HttpStatusCode.OK,
                        headers = headersOf(HttpHeaders.ContentType, "application/jwt"),
                    )
                })
            },
        )
    }

    private companion object {
        const val PID_PROVIDERS = "https://trust.example.eu/pid-providers.jwt"
        const val SERVED_LOTE = "eyJhbGciOiJFUzI1NiJ9.eyJMaXN0QW5kU2NoZW1lSW5mb3JtYXRpb24iOnt9fQ.c2lnbmF0dXJl"
        val acceptAllSignatures = VerifyJwtSignature { jwt -> VerifyJwtSignature.Outcome.Verified(jwt) }
    }
}
