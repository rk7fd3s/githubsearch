package com.example.githubsearch.data.api

import com.example.githubsearch.data.model.RepoSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * GitHub APIのインターフェース
 */
interface GitHubApi {

    // リポジトリ検索
    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String, // 検索クエリ
        @Query("sort") sort: String = "stars", // ソート要素（starts,forks,updated)
        @Query("order") order: String = "desc" // 並び順（asc,desc）
    ): RepoSearchResponseDto
}
