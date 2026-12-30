@file:Suppress("PropertyName")

package eu.kanade.tachiyomi.source.model

import kotlinx.serialization.json.JsonObject

class SChapterImpl : SChapter {

    override lateinit var url: String

    override lateinit var name: String

    override var thumbnail: SChapter.Thumbnail? = null

    override var volume: String? = null

    override var date_upload: Long = 0

    override var chapter_number: Float = -1f

    private var explicitNumber: String? = null

    override var number: String?
        get() = explicitNumber ?: chapter_number.takeIf { it >= 0f }?.toString()
        set(value) {
            explicitNumber = value
            value?.toFloatOrNull()?.let { chapter_number = it }
        }

    private var explicitScanlators: List<String>? = null

    override var scanlator: String? = null
        set(value) {
            field = value
            explicitScanlators = null
        }

    override var scanlators: List<String>
        get() = explicitScanlators ?: listOfNotNull(scanlator)
        set(value) {
            scanlator = value.joinToString(", ").takeIf { it.isNotEmpty() }
            explicitScanlators = value
        }

    override var language: String? = null

    override var contentAccess: SChapter.ContentAccess = SChapter.ContentAccess.Open

    override var note: String? = null

    override var stats: SChapter.Stats = SChapter.Stats()

    override var hasMusic: Boolean = false

    override var memo: JsonObject = JsonObject(emptyMap())
}
