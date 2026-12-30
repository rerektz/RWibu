package eu.kanade.tachiyomi.extension.novel.api

import eu.kanade.tachiyomi.extension.novel.NovelIndexFormatDecoder
import eu.kanade.tachiyomi.network.GET
import eu.kanade.tachiyomi.network.awaitSuccess
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mihon.domain.extensionstore.model.toJsDelivrMirrorUrls
import okhttp3.OkHttpClient

class NetworkNovelPluginIndexFetcher(
    private val client: OkHttpClient,
) : NovelPluginIndexFetcher {
    override suspend fun fetch(repoUrl: String): String {
        return withContext(Dispatchers.IO) {
            val baseUrl = repoUrl.trimEnd('/')
            val directCandidates = if (
                baseUrl.endsWith(".json", ignoreCase = true) ||
                baseUrl.endsWith(".pb", ignoreCase = true)
            ) {
                listOf(baseUrl)
            } else {
                listOf(
                    "$baseUrl/plugins.min.json",
                    "$baseUrl/plugins.json",
                    "$baseUrl/index.json",
                    "$baseUrl/index.pb",
                    "$baseUrl/index.min.json",
                )
            }
            val candidates = directCandidates.flatMap { listOf(it) + it.toJsDelivrMirrorUrls() }

            var lastError: Exception? = null

            for (candidate in candidates) {
                try {
                    client.newCall(GET(candidate)).awaitSuccess().use { response ->
                        val pluginJson = NovelIndexFormatDecoder.decodeToPluginJson(response.body.bytes())
                        if (pluginJson != null) {
                            return@withContext pluginJson
                        }
                    }
                } catch (error: CancellationException) {
                    throw error
                } catch (error: Exception) {
                    lastError = error
                }
            }

            throw checkNotNull(lastError)
        }
    }
}
