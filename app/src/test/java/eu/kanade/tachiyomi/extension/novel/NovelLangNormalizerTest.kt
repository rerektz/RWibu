package eu.kanade.tachiyomi.extension.novel

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class NovelLangNormalizerTest {

    @Test
    fun `maps bahasa indonesia to id`() {
        normalizeNovelLang("Bahasa Indonesia") shouldBe "id"
    }

    @Test
    fun `keeps plain language tags`() {
        normalizeNovelLang("id") shouldBe "id"
    }
}
