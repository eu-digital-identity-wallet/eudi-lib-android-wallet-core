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

package eu.europa.ec.eudi.wallet.document.internal

import eu.europa.ec.eudi.wallet.document.CreateDocumentSettings
import eu.europa.ec.eudi.wallet.document.CreateDocumentSettings.CredentialPolicy.LimitedTime
import eu.europa.ec.eudi.wallet.document.CreateDocumentSettings.CredentialPolicy.OnceOnly
import eu.europa.ec.eudi.wallet.document.CreateDocumentSettings.CredentialPolicy.RotatingBatch
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.multipaz.cbor.CborMap
import org.multipaz.cbor.Tstr
import org.multipaz.cbor.buildCborMap
import org.multipaz.crypto.Crypto
import org.multipaz.crypto.EcCurve
import org.multipaz.crypto.EcPublicKeyDoubleCoordinate
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.time.Duration.Companion.seconds

class ExtensionsTest {

    @Test
    fun `test EcPublicKey toCoseBytes and toEcPublicKey`() {
        // Create a test public key (decoding checks that the point is on the curve)
        val originalKey = runBlocking { Crypto.createEcPrivateKey(EcCurve.P256) }.publicKey as EcPublicKeyDoubleCoordinate
        val xCoordinate = originalKey.x
        val yCoordinate = originalKey.y

        // Convert to COSE bytes
        val coseBytes = originalKey.toCoseBytes

        // Convert back to EcPublicKey
        val reconstructedKey = coseBytes.toEcPublicKey

        // Verify properties match
        assertEquals(originalKey.curve, reconstructedKey.curve)
        // Note: We can't directly compare EcPublicKey instances since they don't override equals,
        // but we can verify they have the same properties
        if (reconstructedKey is EcPublicKeyDoubleCoordinate) {
            assertTrue(xCoordinate.contentEquals(reconstructedKey.x))
            assertTrue(yCoordinate.contentEquals(reconstructedKey.y))
        } else {
            throw AssertionError("Reconstructed key is not of expected type")
        }
    }

    @Test
    fun `test ByteArray sdJwtVcString`() {
        val testBytes = "test.sd-jwt.payload".toByteArray(Charsets.US_ASCII)
        val sdJwtVcString = testBytes.sdJwtVcString

        assertEquals("test.sd-jwt.payload", sdJwtVcString)
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for OnceOnly`() {
        // Create policy without reissue trigger (legacy behavior)
        val policy = CreateDocumentSettings.CredentialPolicy.OnceOnly()

        // Convert to DataItem
        val dataItem = policy.toDataItem()

        // Ensure it's a map and has the expected stable type constant
        assertTrue(dataItem is CborMap)
        assertEquals(
            POLICY_TYPE_ONCE_ONLY,
            (dataItem as CborMap)["type"].asTstr
        )

        // Reconstruct policy from DataItem
        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)

        // Verify it matches the original
        assertEquals(policy, reconstructedPolicy)
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for OnceOnly with reissueTriggerUnused`() {
        // Create policy with reissue trigger
        val policy = CreateDocumentSettings.CredentialPolicy.OnceOnly(reissueTriggerUnused = 3)

        // Convert to DataItem
        val dataItem = policy.toDataItem()

        // Ensure it's a map and has the expected stable type constant
        assertTrue(dataItem is CborMap)
        assertEquals(
            POLICY_TYPE_ONCE_ONLY,
            (dataItem as CborMap)["type"].asTstr
        )

        // Reconstruct policy from DataItem
        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)

        // Verify it matches the original
        assertEquals(policy, reconstructedPolicy)
        assertIs<CreateDocumentSettings.CredentialPolicy.OnceOnly>(reconstructedPolicy)
        assertEquals(3, (reconstructedPolicy as CreateDocumentSettings.CredentialPolicy.OnceOnly).reissueTriggerUnused)
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for RotatingBatch`() {
        // Create policy without reissue trigger (legacy behavior)
        val policy = CreateDocumentSettings.CredentialPolicy.RotatingBatch()

        // Convert to DataItem
        val dataItem = policy.toDataItem()

        // Ensure it's a map and has the expected stable type constant
        assertTrue(dataItem is CborMap)
        assertEquals(
            POLICY_TYPE_ROTATING_BATCH,
            (dataItem as CborMap)["type"].asTstr
        )

        // Reconstruct policy from DataItem
        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)

        // Verify it matches the original
        assertEquals(policy, reconstructedPolicy)
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for LimitedTime`() {
        val policy = CreateDocumentSettings.CredentialPolicy.LimitedTime()

        val dataItem = policy.toDataItem()

        assertTrue(dataItem is CborMap)
        assertEquals(
            POLICY_TYPE_LIMITED_TIME,
            (dataItem as CborMap)["type"].asTstr
        )

        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)
        assertEquals(policy, reconstructedPolicy)
        assertIs<CreateDocumentSettings.CredentialPolicy.LimitedTime>(reconstructedPolicy)
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for LimitedTime with reissueTrigger`() {
        val policy = CreateDocumentSettings.CredentialPolicy.LimitedTime(
            reissueTriggerLifetimeLeft = 3600.seconds
        )

        val dataItem = policy.toDataItem()
        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)

        assertEquals(policy, reconstructedPolicy)
        assertIs<CreateDocumentSettings.CredentialPolicy.LimitedTime>(reconstructedPolicy)
        assertEquals(
            3600.seconds,
            (reconstructedPolicy as CreateDocumentSettings.CredentialPolicy.LimitedTime).reissueTriggerLifetimeLeft
        )
    }

    @Test
    fun `test CredentialPolicy toDataItem and fromDataItem for RotatingBatch with reissueTrigger`() {
        val policy = CreateDocumentSettings.CredentialPolicy.RotatingBatch(
            numberOfCredentials = 5,
            reissueTriggerLifetimeLeft = 1800.seconds
        )

        val dataItem = policy.toDataItem()
        val reconstructedPolicy = CreateDocumentSettings.CredentialPolicy.fromDataItem(dataItem)

        assertEquals(policy, reconstructedPolicy)
        assertIs<CreateDocumentSettings.CredentialPolicy.RotatingBatch>(reconstructedPolicy)
        val batch = reconstructedPolicy as CreateDocumentSettings.CredentialPolicy.RotatingBatch
        assertEquals(5, batch.numberOfCredentials)
        assertEquals(1800.seconds, batch.reissueTriggerLifetimeLeft)
    }

    /** The names are stored with the documents, so they must not change. */
    @Test
    fun `the stored type of a CredentialPolicy is a fixed name`() {
        assertEquals("once_only", OnceOnly().toDataItem()["type"].asTstr)
        assertEquals("limited_time", LimitedTime().toDataItem()["type"].asTstr)
        assertEquals("rotating_batch", RotatingBatch().toDataItem()["type"].asTstr)
    }

    @Test
    fun `a CredentialPolicy stored with its class name is read as the same policy`() {
        val prefix = "eu.europa.ec.eudi.wallet.document.CreateDocumentSettings\$CredentialPolicy\$"

        assertEquals(OnceOnly(10), storedPolicy(prefix + "OnceOnly", number = 10))
        assertEquals(LimitedTime(), storedPolicy(prefix + "LimitedTime"))
        assertEquals(RotatingBatch(10), storedPolicy(prefix + "RotatingBatch", number = 10))
    }

    @Test
    fun `a CredentialPolicy stored with a class name given by R8 is read from its other values`() {
        assertEquals(OnceOnly(10, 2), storedPolicy("rl1", number = 10, triggerUnused = 2))
        assertEquals(LimitedTime(), storedPolicy("rl1"))
        assertEquals(LimitedTime(3600.seconds), storedPolicy("rl1", triggerLifetimeLeft = 3600))
        assertEquals(RotatingBatch(10, 3600.seconds), storedPolicy("rl1", number = 10, triggerLifetimeLeft = 3600))
    }

    @Test
    fun `a CredentialPolicy that can be OnceOnly or RotatingBatch is read as OnceOnly`() {
        assertEquals(OnceOnly(10), storedPolicy("rl1", number = 10))
    }

    @Test
    fun `only a OnceOnly with a class name given by R8 and without a trigger can be a RotatingBatch`() {
        val prefix = "eu.europa.ec.eudi.wallet.document.CreateDocumentSettings\$CredentialPolicy\$"
        fun canBeRotatingBatch(type: String, policy: CreateDocumentSettings.CredentialPolicy) =
            buildCborMap { put("type", type) }.canBeRotatingBatch(policy)

        assertTrue(canBeRotatingBatch("rl1", OnceOnly(10)))
        assertTrue(canBeRotatingBatch(prefix + "d", OnceOnly(10)))
        assertFalse(canBeRotatingBatch("rl1", OnceOnly(10, 2)))
        assertFalse(canBeRotatingBatch("rl1", LimitedTime()))
        assertFalse(canBeRotatingBatch(prefix + "OnceOnly", OnceOnly(10)))
        assertFalse(canBeRotatingBatch("once_only", OnceOnly(10)))
    }

    private fun storedPolicy(
        type: String,
        number: Long? = null,
        triggerUnused: Long? = null,
        triggerLifetimeLeft: Long? = null,
    ) = CreateDocumentSettings.CredentialPolicy.fromDataItem(
        buildCborMap {
            put("type", type)
            number?.let { put("numberOfCredentials", it) }
            triggerUnused?.let { put("reissueTriggerUnused", it) }
            triggerLifetimeLeft?.let { put("reissueTriggerLifetimeLeft", it) }
        }
    )

    @Test
    fun `test CredentialPolicy fromDataItem throws for non-CborMap`() {
        // Test with non-map DataItem
        val nonMapDataItem = Tstr("not a map")
        assertFailsWith<IllegalArgumentException> {
            CreateDocumentSettings.CredentialPolicy.fromDataItem(nonMapDataItem)
        }
    }

    @Test
    fun `test DocumentFormat toDataItem and fromDataItem for MsoMdocFormat`() {
        // Create format
        val docType = "eu.europa.ec.eudiw.pid.1"
        val format = MsoMdocFormat(docType)

        // Convert to DataItem
        val dataItem = format.toDataItem()

        // Ensure it's a map and has the expected docType
        assertTrue(dataItem is CborMap)
        assertEquals(docType, (dataItem as CborMap)["docType"].asTstr)

        // Reconstruct format from DataItem
        val reconstructedFormat = DocumentFormat.fromDataItem(dataItem)

        // Verify it's the right type and matches the original
        assertTrue(reconstructedFormat is MsoMdocFormat)
        assertEquals(format, reconstructedFormat)
    }

    @Test
    fun `test DocumentFormat toDataItem and fromDataItem for SdJwtVcFormat`() {
        // Create format
        val vct = "urn:eu.europa.ec.eudi.pid.1"
        val format = SdJwtVcFormat(vct)

        // Convert to DataItem
        val dataItem = format.toDataItem()

        // Ensure it's a map and has the expected vct
        assertTrue(dataItem is CborMap)
        assertEquals(vct, (dataItem as CborMap)["vct"].asTstr)

        // Reconstruct format from DataItem
        val reconstructedFormat = DocumentFormat.fromDataItem(dataItem)

        // Verify it's the right type and matches the original
        assertTrue(reconstructedFormat is SdJwtVcFormat)
        assertEquals(format, reconstructedFormat)
    }

    @Test
    fun `test DocumentFormat fromDataItem throws for invalid formats`() {
        // Create a DataItem with neither docType nor vct
        val invalidDataItem = buildCborMap {
            put("someOtherKey", "value")
        }

        // Verify it throws an exception
        assertFailsWith<IllegalArgumentException> {
            DocumentFormat.fromDataItem(invalidDataItem)
        }

        // Test with non-map DataItem
        val nonMapDataItem = Tstr("not a map")
        assertFailsWith<IllegalArgumentException> {
            DocumentFormat.fromDataItem(nonMapDataItem)
        }
    }
}
