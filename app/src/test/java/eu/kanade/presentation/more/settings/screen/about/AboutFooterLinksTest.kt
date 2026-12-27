package eu.kanade.presentation.more.settings.screen.about

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class AboutFooterLinksTest {

    @Test
    fun `footer section contains only the RWibu project link`() {
        val sections = buildAboutFooterSections()

        sections shouldBe
            listOf(
                AboutFooterLinkSection(
                    title = "RWibu",
                    links = listOf(
                        AboutFooterLink(
                            label = AboutFooterLinkLabel.RWibu,
                            icon = AboutFooterLinkIcon.Github,
                            url = "https://github.com/rerektz/RWibu",
                        ),
                    ),
                ),
            )
    }
}
