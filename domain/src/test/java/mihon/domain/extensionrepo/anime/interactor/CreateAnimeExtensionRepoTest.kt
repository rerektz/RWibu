package mihon.domain.extensionrepo.anime.interactor

import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import mihon.domain.extensionstore.anime.repository.AnimeExtensionStoreRepository
import mihon.domain.extensionstore.model.ExtensionStore
import org.junit.jupiter.api.Test

class CreateAnimeExtensionRepoTest {

    @Test
    fun `valid url inserts store using provided display name`() = runTest {
        val repository = mockk<AnimeExtensionStoreRepository>(relaxed = true)
        val insertedStore = ExtensionStore(
            indexUrl = "https://example.org/index.min.json",
            name = "Remote store",
            badgeLabel = "remote",
            signingKey = "fingerprint",
            contact = ExtensionStore.Contact(website = "https://example.org", discord = null),
            isLegacy = true,
            extensionListUrl = null,
        )
        coEvery { repository.insert("https://example.org/index.min.json") } returns Result.success(Unit)
        coEvery { repository.getAll() } returns listOf(insertedStore)
        val interactor = CreateAnimeExtensionRepo(repository)

        val result = interactor.await("https://example.org/index.min.json", "Custom store")

        result shouldBe CreateAnimeExtensionRepo.Result.Success
        coVerify {
            repository.setCustomName(insertedStore.indexUrl, "Custom store")
        }
    }

    @Test
    fun `store redirected to another host still receives the display name`() = runTest {
        val repository = mockk<AnimeExtensionStoreRepository>(relaxed = true)
        val redirected = ExtensionStore(
            indexUrl = "https://github.com/yuzono/anime-repo/raw/repo/index.pb",
            name = "Yūzōnō",
            badgeLabel = "yuzono",
            signingKey = "fingerprint",
            contact = ExtensionStore.Contact(website = "https://yuzono.example", discord = null),
            isLegacy = false,
            extensionListUrl = null,
        )
        coEvery {
            repository.insert("https://example.org/rwibu-anime-extensions/repo/index.min.json")
        } returns Result.success(Unit)
        coEvery { repository.getAll() } returns listOf(redirected)
        val interactor = CreateAnimeExtensionRepo(repository)

        val result = interactor.await(
            "https://example.org/rwibu-anime-extensions/repo/index.min.json",
            "RWibu Anime",
        )

        result shouldBe CreateAnimeExtensionRepo.Result.Success
        coVerify { repository.setCustomName(redirected.indexUrl, "RWibu Anime") }
    }

    @Test
    fun `display name goes to the redirected store instead of a legacy placeholder`() = runTest {
        val repository = mockk<AnimeExtensionStoreRepository>(relaxed = true)
        val legacy = ExtensionStore(
            indexUrl = "https://example.org/rwibu-anime-extensions/repo/repo.json",
            name = "RWibu Anime",
            badgeLabel = "RWibu Anime",
            signingKey = "NO_SIGNING_KEY",
            contact = ExtensionStore.Contact(website = "https://example.org", discord = null),
            isLegacy = true,
            extensionListUrl = null,
        )
        val redirected = ExtensionStore(
            indexUrl = "https://github.com/yuzono/anime-repo/raw/repo/index.pb",
            name = "Yuzono",
            badgeLabel = "yuzono",
            signingKey = "fingerprint",
            contact = ExtensionStore.Contact(website = "https://yuzono.example", discord = null),
            isLegacy = false,
            extensionListUrl = null,
        )
        coEvery {
            repository.insert("https://example.org/rwibu-anime-extensions/repo/index.min.json")
        } returns Result.success(Unit)
        coEvery { repository.getAll() } returnsMany listOf(listOf(legacy), listOf(legacy, redirected))
        val interactor = CreateAnimeExtensionRepo(repository)

        val result = interactor.await(
            "https://example.org/rwibu-anime-extensions/repo/index.min.json",
            "RWibu Anime",
        )

        result shouldBe CreateAnimeExtensionRepo.Result.Success
        coVerify { repository.setCustomName(redirected.indexUrl, "RWibu Anime") }
        coVerify(exactly = 0) { repository.setCustomName(legacy.indexUrl, any()) }
    }

    @Test
    fun `an unreachable repo is reported as an error without inserting a local fallback`() = runTest {
        val repository = mockk<AnimeExtensionStoreRepository>(relaxed = true)
        coEvery { repository.insert("https://example.org/repo/index.min.json") } returns Result.failure(
            IllegalStateException("offline"),
        )
        coEvery { repository.getAll() } returns emptyList()
        val interactor = CreateAnimeExtensionRepo(repository)

        val result = interactor.await(
            indexUrl = "https://example.org/repo/index.min.json",
            displayName = "Offline Repo",
        )

        result shouldBe CreateAnimeExtensionRepo.Result.Error
        coVerify(exactly = 0) { repository.insertFromPreference(any(), any()) }
    }
}
