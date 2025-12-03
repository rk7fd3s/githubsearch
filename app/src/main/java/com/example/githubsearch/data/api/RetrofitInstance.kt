package com.example.githubsearch.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Retrofitのインスタンスを保持するオブジェクト
 */
object RetrofitInstance {
    // GitHub APIのベースURL
    private const val BASE_URL = "https://api.github.com/"

    /**
     * GitHub APIのインターフェースを取得する
     * @return GitHub APIのインターフェース
     */
    val api: GitHubApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            // Gsonを使ってJSONをパース
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GitHubApi::class.java)
    }
}
