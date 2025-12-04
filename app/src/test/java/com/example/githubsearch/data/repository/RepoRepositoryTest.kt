package com.example.githubsearch.data.repository

import com.example.githubsearch.data.api.GitHubApi
import com.example.githubsearch.data.model.OwnerDto
import com.example.githubsearch.data.model.RepoDto
import com.example.githubsearch.data.model.RepoSearchResponseDto
import com.example.githubsearch.data.model.toRepo
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

/**
 * RepoRepositoryのテストクラス
 */
class RepoRepositoryTest {

    // テスト対象のクラス
    private lateinit var repoRepository: RepoRepository

    // モック化するGitHubApi
    private val mockApi: GitHubApi = mock()

    @Before
    fun setUp() {
        // 各テストの前にRepoRepositoryのインスタンスを生成する
        repoRepository = RepoRepository(mockApi)
    }

    @Test
    fun `searchRepos should return mapped repo list on success`() = runTest {
        // --- 準備 (Arrange) ---

        val query = "kotlin"

        // モックAPIが返すダミーのレスポンスデータを作成
        val fakeGitHubRepo1 = RepoDto(
            id = 1,
            name = "kotlin",
            owner = OwnerDto(login = "JetBrains", avatarUrl = ""),
            description = "The Kotlin Programming Language",
            stars = 40000,
            forks = 5000,
            htmlUrl = "https://github.com/JetBrains/kotlin",
            fullName = "JetBrains/kotlin",
            openIssues = 3
        )
        val fakeGitHubRepo2 = RepoDto(
            id = 2,
            name = "kotlin-koans",
            owner = OwnerDto(login = "JetBrains", avatarUrl = ""),
            description = "Kotlin Koans",
            stars = 5000,
            forks = 2000,
            htmlUrl = "https://github.com/JetBrains/kotlin-koans",
            fullName = "JetBrains/kotlin-koans",
            openIssues = 0
        )
        val fakeSearchResponse =
            RepoSearchResponseDto(totalCount = 2, items = listOf(fakeGitHubRepo1, fakeGitHubRepo2))

        // mockApi.searchRepositories(query)が呼ばれたときに、ダミーのレスポンスを返すように設定
        whenever(mockApi.searchRepositories(query)).thenReturn(fakeSearchResponse)


        // --- 実行 (Act) ---

        // テスト対象のメソッドを呼び出す
        val actualRepos = repoRepository.searchRepos(query)


        // --- 検証 (Assert) ---

        // 期待される結果を作成 (toRepo()拡張関数を使って変換)
        val expectedRepos = listOf(fakeGitHubRepo1.toRepo(), fakeGitHubRepo2.toRepo())

        // 実際の結果と期待される結果が一致することを確認
        assertEquals(expectedRepos.size, actualRepos.size)
        assertEquals(expectedRepos[0].id, actualRepos[0].id)
        assertEquals(expectedRepos[0].name, actualRepos[0].name)
        assertEquals(expectedRepos[0].ownerName, actualRepos[0].ownerName)
        assertEquals(expectedRepos, actualRepos)
    }

    @Test
    fun `searchRepos should return empty list when api returns no items`() = runTest {
        // --- 準備 (Arrange) ---

        val query = "empty"
        // APIからのレスポンスが空のリストである場合をシミュレート
        val fakeEmptyResponse = RepoSearchResponseDto(totalCount = 0, items = emptyList())
        whenever(mockApi.searchRepositories(query)).thenReturn(fakeEmptyResponse)


        // --- 実行 (Act) ---

        val actualRepos = repoRepository.searchRepos(query)


        // --- 検証 (Assert) ---

        // 結果が空のリストであることを確認
        assertEquals(true, actualRepos.isEmpty())
    }
}
