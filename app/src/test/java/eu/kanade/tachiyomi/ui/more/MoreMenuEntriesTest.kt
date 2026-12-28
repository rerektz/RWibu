package eu.kanade.tachiyomi.ui.more

import io.kotest.matchers.collections.shouldContainExactly
import io.kotest.matchers.collections.shouldNotContain
import io.kotest.matchers.shouldBe
import org.junit.Test

class MoreMenuEntriesTest {

    private val all = MoreEntryId.entries.toSet()

    @Test
    fun `default layout is declaration order with nothing hidden`() {
        val layout = resolveMoreMenuLayout(all, savedOrderRaw = "", hiddenRaw = emptySet())

        layout.visible shouldContainExactly MoreEntryId.entries.toList()
        layout.hidden shouldBe emptyList()
    }

    @Test
    fun `availability follows runtime flags`() {
        val available = availableMoreEntryIds(
            latticeGridAvailable = false,
            isDebugBuild = false,
        )

        available.size shouldBe 5
        available shouldNotContain MoreEntryId.LATTICE_GRID
        available shouldNotContain MoreEntryId.DEBUG_APP_UPDATE
        available shouldNotContain MoreEntryId.DEBUG_CRYSTAL
        available.size shouldBe availableMoreEntryIds(
            latticeGridAvailable = true,
            isDebugBuild = true,
        ).size - 7
    }

    @Test
    fun `saved order wins and unknown entries are appended in default order`() {
        val layout = resolveMoreMenuLayout(
            available = setOf(
                MoreEntryId.DOWNLOADS,
                MoreEntryId.SETTINGS,
                MoreEntryId.ABOUT,
                MoreEntryId.DATA_STORAGE,
            ),
            savedOrderRaw = "DOWNLOADS,SETTINGS,ABOUT",
            hiddenRaw = emptySet(),
        )

        layout.visible shouldContainExactly listOf(
            MoreEntryId.DOWNLOADS,
            MoreEntryId.SETTINGS,
            MoreEntryId.ABOUT,
            MoreEntryId.DATA_STORAGE,
        )
    }

    @Test
    fun `unknown and stale ids are ignored`() {
        val layout = resolveMoreMenuLayout(
            available = setOf(MoreEntryId.SETTINGS, MoreEntryId.DOWNLOADS),
            savedOrderRaw = "DOWNLOADS,BOGUS_ENTRY,SETTINGS",
            hiddenRaw = setOf("ALSO_BOGUS"),
        )

        layout.visible shouldContainExactly listOf(MoreEntryId.DOWNLOADS, MoreEntryId.SETTINGS)
        layout.hidden shouldBe emptyList()
    }

    @Test
    fun `unavailable entries never render even when saved`() {
        val layout = resolveMoreMenuLayout(
            available = setOf(MoreEntryId.SETTINGS, MoreEntryId.DOWNLOADS),
            savedOrderRaw = "BOGUS_ENTRY,DOWNLOADS,SETTINGS",
            hiddenRaw = emptySet(),
        )

        layout.visible shouldContainExactly listOf(MoreEntryId.DOWNLOADS, MoreEntryId.SETTINGS)
    }

    @Test
    fun `hidden entries leave the visible list and keep the resolved order`() {
        val layout = resolveMoreMenuLayout(
            available = setOf(
                MoreEntryId.SETTINGS,
                MoreEntryId.DATA_STORAGE,
                MoreEntryId.ABOUT,
            ),
            savedOrderRaw = "ABOUT,DATA_STORAGE,SETTINGS",
            hiddenRaw = setOf("DATA_STORAGE", "ABOUT"),
        )

        layout.visible shouldContainExactly listOf(MoreEntryId.SETTINGS)
        layout.hidden shouldContainExactly listOf(MoreEntryId.ABOUT, MoreEntryId.DATA_STORAGE)
    }

    @Test
    fun `moved tab can never be hidden`() {
        val layout = resolveMoreMenuLayout(
            available = setOf(MoreEntryId.MOVED_TAB, MoreEntryId.SETTINGS),
            savedOrderRaw = "",
            hiddenRaw = setOf("MOVED_TAB"),
        )

        layout.visible shouldContainExactly listOf(MoreEntryId.MOVED_TAB, MoreEntryId.SETTINGS)
        layout.hidden shouldBe emptyList()
    }

    @Test
    fun `order serialization round trips and drops unknown ids`() {
        serializeMoreMenuOrder(listOf(MoreEntryId.SETTINGS, MoreEntryId.DOWNLOADS)) shouldBe "SETTINGS,DOWNLOADS"
        serializeMoreMenuOrder(emptyList()) shouldBe ""
        parseMoreMenuOrder("SETTINGS,DOWNLOADS") shouldContainExactly listOf(MoreEntryId.SETTINGS, MoreEntryId.DOWNLOADS)
        parseMoreMenuOrder("SETTINGS,BOGUS,DOWNLOADS") shouldContainExactly listOf(
            MoreEntryId.SETTINGS,
            MoreEntryId.DOWNLOADS,
        )
        parseMoreMenuOrder("") shouldBe emptyList()
    }

    @Test
    fun `move reorders and clamps out of range targets`() {
        val order = listOf(MoreEntryId.SETTINGS, MoreEntryId.DATA_STORAGE, MoreEntryId.DOWNLOADS)

        moveMoreMenuEntry(order, from = 0, to = 2) shouldContainExactly listOf(
            MoreEntryId.DATA_STORAGE,
            MoreEntryId.DOWNLOADS,
            MoreEntryId.SETTINGS,
        )
        moveMoreMenuEntry(order, from = 2, to = 0) shouldContainExactly listOf(
            MoreEntryId.DOWNLOADS,
            MoreEntryId.SETTINGS,
            MoreEntryId.DATA_STORAGE,
        )
        moveMoreMenuEntry(order, from = 0, to = 99) shouldContainExactly listOf(
            MoreEntryId.DATA_STORAGE,
            MoreEntryId.DOWNLOADS,
            MoreEntryId.SETTINGS,
        )
        moveMoreMenuEntry(order, from = -1, to = 1) shouldContainExactly order
        moveMoreMenuEntry(order, from = 1, to = 1) shouldContainExactly order
    }
}
