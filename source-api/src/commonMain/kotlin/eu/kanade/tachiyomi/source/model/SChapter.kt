@file:Suppress("PropertyName")

package eu.kanade.tachiyomi.source.model

import kotlinx.serialization.json.JsonObject
import java.io.Serializable
import kotlin.time.Instant

interface SChapter : Serializable {

    var url: String

    var name: String

    var thumbnail: Thumbnail?
        get() = null
        set(_) {}

    var volume: String?
        get() = null
        set(_) {}

    var date_upload: Long

    var chapter_number: Float

    var number: String?
        get() = null
        set(_) {}

    var scanlator: String?

    var scanlators: List<String>
        get() = listOfNotNull(scanlator)
        set(_) {}

    var language: String?
        get() = null
        set(_) {}

    var contentAccess: ContentAccess
        get() = ContentAccess.Open
        set(_) {}

    var note: String?
        get() = null
        set(_) {}

    var stats: Stats
        get() = Stats()
        set(_) {}

    var hasMusic: Boolean
        get() = false
        set(_) {}

    /**
     * Extra metadata associated with the chapter.
     *
     * The JSON object is not visible to users and is intended for internal or source-specific
     * purposes. Apps may define their own namespaced keys (e.g., `"mihon.*"`) for sources to populate.
     *
     * @since tachiyomix 1.6
     */
    var memo: JsonObject
        get() = JsonObject(emptyMap())
        set(value) {}

    fun copyFrom(other: SChapter) {
        name = other.name
        url = other.url
        date_upload = other.date_upload
        chapter_number = other.chapter_number
        number = other.number
        volume = other.volume
        scanlator = other.scanlator
        scanlators = other.scanlators
        thumbnail = other.thumbnail
        language = other.language
        contentAccess = other.contentAccess
        note = other.note
        stats = other.stats
        hasMusic = other.hasMusic
        memo = other.memo
    }

    class Thumbnail(
        val url: String,
        val aspectRatio: Double = 1.0,
    )

    data class Stats(
        val views: Long? = null,
        val likes: Long? = null,
    )

    sealed interface ContentAccess {
        data object Open : ContentAccess
        data object Unlocked : ContentAccess
        data object Locked : ContentAccess
        data class Scheduled(val unlockAt: Instant) : ContentAccess
    }

    companion object {
        fun create(): SChapter {
            return SChapterImpl()
        }
    }
}
