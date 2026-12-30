package tachiyomi.data.extension.novel

import eu.kanade.tachiyomi.network.GET
import eu.kanade.tachiyomi.network.HttpException
import eu.kanade.tachiyomi.network.awaitSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import logcat.LogPriority
import logcat.logcat
import mihon.domain.extensionstore.model.toJsDelivrMirrorUrls
import okhttp3.OkHttpClient
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLException

class NetworkNovelPluginDownloader(
    private val client: OkHttpClient,
) : NovelPluginDownloader {
    override suspend fun download(url: String): ByteArray {
        return withContext(Dispatchers.IO) {
            var lastError: Throwable? = null
            for (candidate in listOf(url) + url.toJsDelivrMirrorUrls()) {
                try {
                    return@withContext client.newCall(GET(candidate)).awaitSuccess().use { response ->
                        val bytes = response.body.bytes()
                        if (bytes.isEmpty()) {
                            throw NovelPluginInstallException.DownloadFailed(candidate, "empty body")
                        }
                        if (bytes.size > MAX_PLUGIN_SIZE_BYTES) {
                            throw NovelPluginInstallException.DownloadFailed(
                                candidate,
                                "too large: ${bytes.size} bytes (limit $MAX_PLUGIN_SIZE_BYTES)",
                            )
                        }
                        bytes
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Throwable) {
                    lastError = e
                }
            }
            throw classifyFailure(url, lastError ?: IOException("download failed"))
        }
    }

    private fun classifyFailure(url: String, e: Throwable): NovelPluginInstallException.DownloadFailed {
        val failure = when (e) {
            is NovelPluginInstallException.DownloadFailed -> return e
            is HttpException -> NovelPluginInstallException.DownloadFailed(url, "http ${e.code}", e)
            is SSLException -> NovelPluginInstallException.DownloadFailed(url, "tls", e)
            is SocketTimeoutException -> NovelPluginInstallException.DownloadFailed(url, "timeout", e)
            is UnknownHostException -> NovelPluginInstallException.DownloadFailed(url, "network unavailable", e)
            is IOException -> NovelPluginInstallException.DownloadFailed(url, "io", e)
            else -> NovelPluginInstallException.DownloadFailed(url, e.message ?: "unknown", e)
        }
        logcat(LogPriority.WARN) { "Novel plugin download failed reason=${failure.reason} url=$url" }
        return failure
    }

    private companion object {
        /** Upper bound for a single plugin artifact (script or APK), ~64 MiB. */
        private const val MAX_PLUGIN_SIZE_BYTES = 64 * 1024 * 1024
    }
}
