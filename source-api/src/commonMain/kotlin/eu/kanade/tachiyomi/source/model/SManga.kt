@file:Suppress("PropertyName")

package eu.kanade.tachiyomi.source.model

import kotlinx.serialization.json.JsonObject
import java.io.Serializable

interface SManga : Serializable {

    var url: String

    var title: String

    var altTitles: List<String>
        get() = emptyList()
        set(_) {}

    var artist: String?

    var author: String?

    var description: String?

    @Deprecated("Provide SManga.genres instead")
    var genre: String?

    var genres: List<String>
        get() = parseSourceGenres(genre).orEmpty()
        set(_) {}

    var status: Int

    var rating: Rating?
        get() = null
        set(_) {}

    var thumbnail_url: String?

    var banner: String?
        get() = null
        set(_) {}

    var language: String?
        get() = null
        set(_) {}

    var originalLanguage: String?
        get() = null
        set(_) {}

    var contentRating: ContentRating?
        get() = null
        set(_) {}

    var externalLinks: List<ExternalLink>
        get() = emptyList()
        set(_) {}

    var extraInfo: List<ExtraInfo>
        get() = emptyList()
        set(_) {}

    var trackers: Map<Tracker, String>
        get() = emptyMap()
        set(_) {}

    var stats: Stats
        get() = Stats()
        set(_) {}

    var readingMode: ReadingMode?
        get() = null
        set(_) {}

    var update_strategy: UpdateStrategy

    var initialized: Boolean

    /**
     * Extra metadata associated with the manga.
     *
     * The JSON object is not visible to users and is intended for internal or source-specific
     * purposes. Apps may define their own namespaced keys (e.g., `"mihon.*"`) for sources to populate.
     *
     * @since tachiyomix 1.6
     */
    var memo: JsonObject
        get() = JsonObject(emptyMap())
        set(value) {}

    fun copy() = create().also {
        it.url = url
        it.title = title
        it.altTitles = altTitles
        it.artist = artist
        it.author = author
        it.description = description
        it.genre = genre
        it.genres = genres
        it.status = status
        it.rating = rating
        it.thumbnail_url = thumbnail_url
        it.banner = banner
        it.language = language
        it.originalLanguage = originalLanguage
        it.contentRating = contentRating
        it.externalLinks = externalLinks
        it.extraInfo = extraInfo
        it.trackers = trackers
        it.stats = stats
        it.readingMode = readingMode
        it.update_strategy = update_strategy
        it.initialized = initialized
        it.memo = memo
    }

    class Rating(
        val score: Int,
        val votes: Int? = null,
    )

    class ExternalLink(
        val label: String,
        val url: String,
        val language: String? = null,
    )

    class ExtraInfo(
        val label: String,
        val value: String,
    )

    enum class Tracker {
        AniList,
        Bangumi,
        Comick,
        Hikka,
        Kitsu,
        MangaBaka,
        MangaUpdates,
        MyAnimeList,
        Shikimori,
        AnimePlanet,
        NovelUpdates,
    }

    data class Stats(
        val views: Long? = null,
        val likes: Long? = null,
        val followers: Long? = null,
    )

    enum class ContentRating {
        Everyone,
        Teen,
        Mature,
        Adults,
    }

    enum class ReadingMode {
        RightToLeft,
        LeftToRight,
        LongStrip,
    }

    companion object {
        const val UNKNOWN = 0
        const val ONGOING = 1
        const val COMPLETED = 2
        const val LICENSED = 3
        const val PUBLISHING_FINISHED = 4
        const val CANCELLED = 5
        const val ON_HIATUS = 6
        const val DROPPED = 7
        const val UPCOMING = 8

        fun create(): SManga {
            return SMangaImpl()
        }
    }
}
