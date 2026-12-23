/*
 * Copyright (c) 2024-2025 European Commission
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
import eu.europa.ec.eudi.wallet.document.format.DocumentFormat
import eu.europa.ec.eudi.wallet.document.format.MsoMdocFormat
import eu.europa.ec.eudi.wallet.document.format.SdJwtVcFormat
import org.multipaz.cbor.Cbor
import org.multipaz.cbor.CborMap
import org.multipaz.cbor.DataItem
import org.multipaz.cbor.buildCborMap
import org.multipaz.crypto.EcPublicKey
import org.multipaz.crypto.PublicKey
import kotlin.time.Duration.Companion.seconds

// Stable CBOR type discriminators for CredentialPolicy (not affected by R8 obfuscation)
internal const val POLICY_TYPE_ONCE_ONLY = "once_only"
internal const val POLICY_TYPE_LIMITED_TIME = "limited_time"
internal const val POLICY_TYPE_ROTATING_BATCH = "rotating_batch"

// Releases before 2.0.0 stored the class name of the policy as its type
private const val POLICY_CLASS_NAME_PREFIX =
    "eu.europa.ec.eudi.wallet.document.CreateDocumentSettings\$CredentialPolicy\$"

// Every name that has been stored for OnceOnly, except the names given by R8
private val ONCE_ONLY_NAMES = setOf(POLICY_TYPE_ONCE_ONLY, "OnceOnly", "OneTimeUse")

/**
 * Extension property that converts a PublicKey to its CBOR-encoded representation.
 *
 * This property takes the public key, converts it to a COSE key format with no additional
 * parameters (empty map), and then encodes it using CBOR encoding. The resulting ByteArray
 * can be used for storage or transmission in CBOR-based protocols.
 *
 * @return ByteArray containing the CBOR-encoded representation of the public key in COSE key format
 */
internal val PublicKey.toCoseBytes: ByteArray
    get() = Cbor.encode(this.toCoseKey(emptyMap()).toDataItem())

/**
 * Extension property that decodes an EcPublicKey from CBOR-encoded bytes.
 *
 * This property takes a ByteArray that contains a CBOR-encoded representation of a public key,
 * decodes it using CBOR decoding, and then creates an EcPublicKey instance from the resulting
 * DataItem. This is the reverse operation of [toCoseBytes].
 *
 * @return EcPublicKey instance reconstructed from the CBOR-encoded bytes
 * @throws Exception if the ByteArray cannot be decoded as a valid CBOR-encoded public key
 */
internal val ByteArray.toEcPublicKey: EcPublicKey
    get() = EcPublicKey.fromDataItem(Cbor.decode(this))

/**
 * Extension property that converts a ByteArray to a SD-JWT VC string.
 *
 * This property takes a ByteArray containing SD-JWT VC data and converts it to a string
 * representation using the US-ASCII charset. This is useful when working with SD-JWT VCs
 * that need to be processed as strings (e.g., for parsing or validation).
 *
 * @return String representation of the SD-JWT VC data encoded using US-ASCII charset
 */
internal val ByteArray.sdJwtVcString: String
    get() = String(this, charset = Charsets.US_ASCII)

/**
 * Converts a CredentialPolicy to a CBOR DataItem for serialization.
 *
 * This function creates a CBOR map containing a fixed name of the CredentialPolicy
 * as the "type" field, plus any additional properties for ETSI reuse policy types.
 * This allows for proper deserialization of different CredentialPolicy types.
 *
 * @return DataItem representing the CredentialPolicy as a CBOR map
 */
internal fun CreateDocumentSettings.CredentialPolicy.toDataItem(): DataItem {
    return buildCborMap {
        when (val policy = this@toDataItem) {
            is CreateDocumentSettings.CredentialPolicy.OnceOnly -> {
                put("type", POLICY_TYPE_ONCE_ONLY)
                put("numberOfCredentials", policy.numberOfCredentials.toLong())
                policy.reissueTriggerUnused?.let { put("reissueTriggerUnused", it.toLong()) }
            }
            is CreateDocumentSettings.CredentialPolicy.LimitedTime -> {
                put("type", POLICY_TYPE_LIMITED_TIME)
                policy.reissueTriggerLifetimeLeft?.let { put("reissueTriggerLifetimeLeft", it.inWholeSeconds) }
            }
            is CreateDocumentSettings.CredentialPolicy.RotatingBatch -> {
                put("type", POLICY_TYPE_ROTATING_BATCH)
                put("numberOfCredentials", policy.numberOfCredentials.toLong())
                policy.reissueTriggerLifetimeLeft?.let { put("reissueTriggerLifetimeLeft", it.inWholeSeconds) }
            }
        }
    }
}

/**
 * Whether [policy], as read by [fromDataItem] from this DataItem, is a OnceOnly that can also be a
 * RotatingBatch: it was stored with a class name given by R8 and without a trigger.
 */
internal fun DataItem.canBeRotatingBatch(policy: CreateDocumentSettings.CredentialPolicy): Boolean =
    policy is CreateDocumentSettings.CredentialPolicy.OnceOnly && policy.reissueTriggerUnused == null &&
        policyName !in ONCE_ONLY_NAMES

/** The stored type of a policy. For a class name, only its last part. */
private val DataItem.policyName: String
    get() = this["type"].asTstr.removePrefix(POLICY_CLASS_NAME_PREFIX)

/**
 * Companion object extension function that reconstructs a CredentialPolicy from a CBOR DataItem.
 *
 * This function extracts the policy type from the CBOR map and instantiates the appropriate
 * CredentialPolicy based on the stored type information.
 *
 * It also reads what releases before 2.0.0 stored: the class name of the policy, which R8 can rename
 * differently in each build of an application. For a renamed class, the policy is derived from the
 * other stored values: LimitedTime has no number of credentials, and RotatingBatch is the only other
 * policy with a lifetime trigger. Without that trigger the policy is OnceOnly, although it can also
 * be a RotatingBatch, see [canBeRotatingBatch].
 *
 * @param dataItem The CBOR DataItem containing the serialized CredentialPolicy
 * @param initialCredentialsCount The number of credentials, which releases before 0.29.0 stored
 * outside the policy
 * @return CredentialPolicy instance based on the type information in the DataItem
 * @throws IllegalArgumentException if the DataItem isn't a CborMap, or if the policy needs a number
 * of credentials and there is none
 */
internal fun CreateDocumentSettings.CredentialPolicy.Companion.fromDataItem(
    dataItem: DataItem,
    initialCredentialsCount: Int? = null,
): CreateDocumentSettings.CredentialPolicy {
    require(dataItem is CborMap) {
        "Expected dataItem to be a CborMap for CredentialPolicy."
    }

    val numberOfCredentials = dataItem.getOrNull("numberOfCredentials")?.asNumber?.toInt() ?: initialCredentialsCount
    val triggerUnused = dataItem.getOrNull("reissueTriggerUnused")?.asNumber?.toInt()
    val triggerLifetimeLeft = dataItem.getOrNull("reissueTriggerLifetimeLeft")?.asNumber?.toLong()?.seconds

    fun onceOnly() =
        CreateDocumentSettings.CredentialPolicy.OnceOnly(requireNotNull(numberOfCredentials), triggerUnused)
    fun limitedTime() = CreateDocumentSettings.CredentialPolicy.LimitedTime(triggerLifetimeLeft)
    fun rotatingBatch() =
        CreateDocumentSettings.CredentialPolicy.RotatingBatch(requireNotNull(numberOfCredentials), triggerLifetimeLeft)

    return when (dataItem.policyName) {
        in ONCE_ONLY_NAMES -> onceOnly()
        POLICY_TYPE_LIMITED_TIME, "LimitedTime" -> limitedTime()
        POLICY_TYPE_ROTATING_BATCH, "RotatingBatch", "RotateUse" -> rotatingBatch()
        // A class name given by R8: only the other stored values tell the policies apart
        else -> when {
            numberOfCredentials == null -> limitedTime()
            triggerLifetimeLeft != null -> rotatingBatch()
            // OnceOnly, or a RotatingBatch without a trigger: OnceOnly never uses a credential twice
            else -> onceOnly()
        }
    }
}

/**
 * Converts a DocumentFormat to a CBOR DataItem for serialization.
 *
 * This function creates a CBOR map with different fields based on the concrete type of the DocumentFormat:
 * - For MsoMdocFormat, it stores the "docType" field
 * - For SdJwtVcFormat, it stores the "vct" field
 * This allows different document format types to be properly serialized and later deserialized.
 *
 * @return DataItem representing the DocumentFormat as a CBOR map with format-specific fields
 */
internal fun DocumentFormat.toDataItem(): DataItem {
    return buildCborMap {
        when (this@toDataItem) {
            is MsoMdocFormat -> put("docType", docType)
            is SdJwtVcFormat -> put("vct", vct)
        }
    }
}

/**
 * Companion object extension function that reconstructs a DocumentFormat from a CBOR DataItem.
 *
 * This function inspects the CBOR map to determine which type of DocumentFormat it represents:
 * - If it has a "docType" key, it creates a MsoMdocFormat instance
 * - If it has a "vct" key, it creates a SdJwtVcFormat instance
 *
 * @param dataItem The CBOR DataItem containing the serialized DocumentFormat
 * @return DocumentFormat instance of the appropriate concrete type based on the fields in the DataItem
 * @throws IllegalArgumentException if the DataItem isn't a CborMap or doesn't contain recognized format keys
 */
internal fun DocumentFormat.Companion.fromDataItem(dataItem: DataItem): DocumentFormat {
    require(dataItem is CborMap) {
        "Expected dataItem to be a CborMap for DocumentFormat."
    }

    return when {
        dataItem.hasKey("docType") -> MsoMdocFormat(docType = dataItem["docType"].asTstr)
        dataItem.hasKey("vct") -> SdJwtVcFormat(vct = dataItem["vct"].asTstr)
        else -> throw IllegalArgumentException("Unknown DocumentFormat type")
    }
}

