@file:Suppress("PropertyName")

package eu.kanade.tachiyomi.data.database.models.manga

class ChapterImpl : Chapter {

    override var id: Long? = null

    override var manga_id: Long? = null

    override lateinit var url: String

    override lateinit var name: String

    override var scanlator: String? = null
        set(value) {
            field = value
            explicitScanlators = null
        }

    private var explicitScanlators: List<String>? = null

    override var scanlators: List<String>
        get() = explicitScanlators ?: listOfNotNull(scanlator)
        set(value) {
            scanlator = value.joinToString(", ").takeIf { it.isNotEmpty() }
            explicitScanlators = value
        }

    override var thumbnail: eu.kanade.tachiyomi.source.model.SChapter.Thumbnail? = null

    override var volume: String? = null

    private var explicitNumber: String? = null

    override var number: String?
        get() = explicitNumber ?: chapter_number.takeIf { it >= 0f }?.toString()
        set(value) {
            explicitNumber = value
            value?.toFloatOrNull()?.let { chapter_number = it }
        }

    override var language: String? = null

    override var contentAccess: eu.kanade.tachiyomi.source.model.SChapter.ContentAccess =
        eu.kanade.tachiyomi.source.model.SChapter.ContentAccess.Open

    override var note: String? = null

    override var stats: eu.kanade.tachiyomi.source.model.SChapter.Stats =
        eu.kanade.tachiyomi.source.model.SChapter.Stats()

    override var hasMusic: Boolean = false

    override var read: Boolean = false

    override var bookmark: Boolean = false

    override var last_page_read: Long = 0

    override var date_fetch: Long = 0

    override var date_upload: Long = 0

    override var chapter_number: Float = 0f

    override var source_order: Int = 0

    override var last_modified: Long = 0

    override var version: Long = 0

    // Real backing field: the SChapter interface default is a no-op setter that always reads back
    // empty, and the reader hands this class straight to Source.getPageList - a 1.6 source reads
    // its context (e.g. a rotating slug) out of this.
    override var memo: kotlinx.serialization.json.JsonObject = kotlinx.serialization.json.JsonObject(emptyMap())

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null || javaClass != other.javaClass) return false

        val chapter = other as Chapter
        if (url != chapter.url) return false
        return id == chapter.id
    }

    override fun hashCode(): Int {
        return url.hashCode() + id.hashCode()
    }
}
