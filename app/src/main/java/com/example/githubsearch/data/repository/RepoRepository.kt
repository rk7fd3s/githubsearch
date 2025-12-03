package com.example.githubsearch.data.repository

import com.example.githubsearch.data.api.GitHubApi
import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.model.toRepo

/**
 * リポジトリ検索のリポジトリ
 * @param api GitHub APIのインターフェース
 */
class RepoRepository(
    private val api: GitHubApi
) {
    /**
     * リポジトリを検索する
     * @param query 検索クエリ
     * @return 検索結果のリスト
     */
    suspend fun searchRepos(query: String): List<Repo> {
        // githubへリクエスト
        val response = api.searchRepositories(query)
        // レスポンスをUIで表示するモデルに変換して返す
        return response.items.map { it.toRepo() }
    }
}
