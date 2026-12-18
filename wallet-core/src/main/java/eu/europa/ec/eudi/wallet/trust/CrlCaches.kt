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
import eu.europa.ec.eudi.iso18013.transfer.readerauth.CrlCache
import eu.europa.ec.eudi.wallet.internal.ktorCrlDownload
import io.ktor.client.HttpClient
import java.io.File
import kotlin.time.Duration

private const val CRL_CACHE_DIRECTORY = "eudi-crl"

/**
 * A [CrlCache] that keeps the CRLs in the app's cache directory, encrypted with a key in the Android
 * Keystore, so that they survive a restart. Android may clear the cache directory; the CRLs are then
 * downloaded again.
 *
 * Hand it to [eu.europa.ec.eudi.wallet.EudiWalletConfig.configureCrlSource].
 *
 * @param context the context whose cache directory keeps the CRLs
 * @param refreshInterval how long a CRL is used before it is downloaded again; see [CrlCache]
 * @param downloadTimeout the upper bound for one download; see [CrlCache]
 * @param httpClientFactory creates the Ktor client that downloads the CRLs, or `null` to download them
 * with [java.net.HttpURLConnection]. It is called once; the client is kept for the life of the cache
 * and is never closed.
 * @param errorLogger called for a failed download and for a failure of the store; see [CrlCache]
 */
fun CrlCache.Companion.withEncryptedStore(
    context: Context,
    refreshInterval: Duration = CrlCache.DEFAULT_REFRESH_INTERVAL,
    downloadTimeout: Duration = CrlCache.DEFAULT_DOWNLOAD_TIMEOUT,
    httpClientFactory: (() -> HttpClient)? = null,
    errorLogger: ((tag: String, message: String, cause: Throwable) -> Unit)? = null,
): CrlCache {
    val store = EncryptedCrlStore.inAndroidKeyStore(File(context.cacheDir, CRL_CACHE_DIRECTORY))
    val httpClient = httpClientFactory?.invoke()
    return if (httpClient == null) {
        CrlCache(store, refreshInterval, downloadTimeout, errorLogger)
    } else {
        CrlCache(store, refreshInterval, downloadTimeout, errorLogger, fetch = ktorCrlDownload(httpClient, downloadTimeout))
    }
}
