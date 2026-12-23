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
package eu.europa.ec.eudi.wallet.issue.openid4vci

import com.nimbusds.jose.jwk.Curve
import eu.europa.ec.eudi.openid4vci.CredentialConfigurationIdentifier
import eu.europa.ec.eudi.openid4vci.CredentialIssuanceError.InvalidAuthorizationIssuer
import eu.europa.ec.eudi.openid4vci.CredentialIssuanceError.MissingAuthorizationResponseIssuer
import eu.europa.ec.eudi.openid4vci.CredentialResponseEncryptionPolicy
import eu.europa.ec.eudi.openid4vci.EcConfig
import eu.europa.ec.eudi.openid4vci.EncryptionSupportConfig
import eu.europa.ec.eudi.wallet.issue.openid4vci.dpop.DPopConfig
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.engine.mock.respondError
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.Url
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

/**
 * The check of the `iss` parameter (RFC 9207) with the default configuration, through the OpenID4VCI
 * library. A rejected response must not lead to a token request, which would send the authorization
 * code to the wrong authorization server.
 */
class AuthorizationResponseIssuerTest {

    private var tokenRequests = 0

    @Test
    fun `the iss of another server is rejected before the token request`() = runTest {
        assertFailsWith<InvalidAuthorizationIssuer> {
            authorize(iss = OTHER_AUTHORIZATION_SERVER, serverAdvertisesIss = true)
        }
        assertEquals(0, tokenRequests)
    }

    @Test
    fun `the iss of another server is rejected also when the server does not advertise support`() = runTest {
        assertFailsWith<InvalidAuthorizationIssuer> {
            authorize(iss = OTHER_AUTHORIZATION_SERVER, serverAdvertisesIss = false)
        }
        assertEquals(0, tokenRequests)
    }

    @Test
    fun `a missing iss is rejected when the server advertises support`() = runTest {
        assertFailsWith<MissingAuthorizationResponseIssuer> {
            authorize(iss = null, serverAdvertisesIss = true)
        }
        assertEquals(0, tokenRequests)
    }

    @Test
    fun `a missing iss is accepted when the server does not advertise support`() = runTest {
        authorize(iss = null, serverAdvertisesIss = false)

        assertEquals(1, tokenRequests)
    }

    @Test
    fun `the iss of the server is accepted`() = runTest {
        authorize(iss = AUTHORIZATION_SERVER, serverAdvertisesIss = true)

        assertEquals(1, tokenRequests)
    }

    /** Runs the authorization code flow with an authorization response that carries [iss]. */
    private suspend fun authorize(iss: String?, serverAdvertisesIss: Boolean) {
        val issuer = issuerCreator(serverAdvertisesIss)
            .createIssuer(CREDENTIAL_ISSUER, listOf(CredentialConfigurationIdentifier(CONFIGURATION_ID)))
            .issuer
        val handler = AuthorizationHandler { authorizationUrl ->
            val state = requireNotNull(Url(authorizationUrl).parameters["state"])
            Result.success(AuthorizationResponse("code", state, issuer = iss))
        }
        IssuerAuthorization(handler).authorize(issuer, txCode = null)
    }

    private fun issuerCreator(serverAdvertisesIss: Boolean): IssuerCreator {
        val jsonHeaders = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())
        val engine = MockEngine { request ->
            val path = request.url.encodedPath
            when {
                path.startsWith("/.well-known/openid-credential-issuer") ->
                    respond(ISSUER_METADATA, HttpStatusCode.OK, jsonHeaders)

                path.startsWith("/.well-known/oauth-authorization-server") ->
                    respond(authorizationServerMetadata(serverAdvertisesIss), HttpStatusCode.OK, jsonHeaders)

                path == "/token" -> {
                    tokenRequests++
                    respond(TOKEN_RESPONSE, HttpStatusCode.OK, jsonHeaders)
                }

                else -> respondError(HttpStatusCode.NotFound)
            }
        }
        return IssuerCreator(
            context = mockk(relaxed = true),
            config = OpenId4VciManager.Config(
                clientAuthenticationType = OpenId4VciManager.ClientAuthenticationType.None("client"),
                authFlowRedirectionURI = "app://redirect",
                dpopConfig = DPopConfig.Disabled,
                responseEncryptionConfig = EncryptionSupportConfig(
                    credentialResponseEncryptionPolicy = CredentialResponseEncryptionPolicy.SUPPORTED,
                    ecConfig = EcConfig(ecKeyCurve = Curve.P_256),
                    rsaConfig = null,
                ),
            ),
            ktorHttpClientFactory = { HttpClient(engine) { install(ContentNegotiation) { json() } } },
            walletInstanceAttestationProvider = null,
            walletAttestationKeyManager = mockk(),
            logger = null,
        )
    }

    private companion object {
        const val CREDENTIAL_ISSUER = "https://issuer.example.com"
        const val AUTHORIZATION_SERVER = "https://auth.example.com"
        const val OTHER_AUTHORIZATION_SERVER = "https://other.example.com"
        const val CONFIGURATION_ID = "org.iso.18013.5.1.mDL"

        val ISSUER_METADATA = """
            {
              "credential_issuer": "$CREDENTIAL_ISSUER",
              "authorization_servers": ["$AUTHORIZATION_SERVER"],
              "credential_endpoint": "$CREDENTIAL_ISSUER/credential",
              "credential_configurations_supported": {
                "$CONFIGURATION_ID": {
                  "format": "mso_mdoc",
                  "scope": "mdl",
                  "doctype": "org.iso.18013.5.1.mDL"
                }
              }
            }
        """.trimIndent()

        const val TOKEN_RESPONSE = """{"access_token": "token", "token_type": "Bearer", "expires_in": 60}"""

        fun authorizationServerMetadata(advertisesIss: Boolean): String {
            val issSupport = if (advertisesIss) {
                """"authorization_response_iss_parameter_supported": true,"""
            } else ""
            return """
                {
                  $issSupport
                  "issuer": "$AUTHORIZATION_SERVER",
                  "authorization_endpoint": "$AUTHORIZATION_SERVER/authorize",
                  "token_endpoint": "$AUTHORIZATION_SERVER/token",
                  "response_types_supported": ["code"]
                }
            """.trimIndent()
        }
    }
}
