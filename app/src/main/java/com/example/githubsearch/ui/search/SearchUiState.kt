package com.example.githubsearch.ui.search

import com.example.githubsearch.data.model.Repo

/**
 * 検索画面のUI状態を表すデータクラス
 */
data class SearchUiState(
    val query: String = "", // 検索クエリ
    val isLoading: Boolean = false, // ローディング状態
    val repos: List<Repo> = emptyList(), // 検索結果リスト
    val errorMessage: String? = null // エラーメッセージ
)
