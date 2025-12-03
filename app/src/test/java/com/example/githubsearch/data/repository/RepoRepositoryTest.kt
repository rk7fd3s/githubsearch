package com.example.githubsearch.data.repository

import com.example.githubsearch.data.api.RetrofitInstance
import kotlinx.coroutines.runBlocking
import org.junit.Test

class RepoRepositoryTest {

    // GitHub APIのインスタンスを作成
    private val repository = RepoRepository(RetrofitInstance.api)

    /**
     * リポジトリを検索するテスト
     */
    @Test
    fun testSearchRepos() = runBlocking {
        val query = "compose"
        val repos = repository.searchRepos(query)

        println("Found ${repos.size} repos")
        repos.take(5).forEach {
            println("${it.ownerName}/${it.name} ★${it.stars}")
        }

        assert(repos.isNotEmpty()) { "No repos found!" }
    }
}
