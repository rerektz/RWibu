package eu.kanade.tachiyomi.extension.novel.repo

import eu.kanade.tachiyomi.network.GET
import eu.kanade.tachiyomi.network.awaitSuccess
import kotlinx.coroutines.CancellationException
import mihon.domain.extensionstore.model.toJsDelivrMirrorUrls
import okhttp3.OkHttpClient
import tachiyomi.core.common.util.lang.withIOContext

class NovelPluginDownloader(
    private val client: OkHttpClient,
    private val factory: NovelPluginPackageFactory,
) : NovelPluginDownloaderContract {
    override suspend fun download(entry: NovelPluginRepoEntry): Result<NovelPluginPackage> {
        return withIOContext {
            try {
                val script = fetchBytes(entry.url)
                val customJs = entry.customJsUrl?.let { fetchBytes(it) }
                val customCss = entry.customCssUrl?.let { fetchBytes(it) }
                factory.create(entry, script, customJs, customCss)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    private suspend fun fetchBytes(url: String): ByteArray {
        var lastError: Exception? = null
        for (candidate in listOf(url) + url.toJsDelivrMirrorUrls()) {
            try {
                return client.newCall(GET(candidate))
                    .awaitSuccess()
                    .use { response -> response.body.bytes() }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                lastError = e
            }
        }
        throw lastError!!
    }
}
