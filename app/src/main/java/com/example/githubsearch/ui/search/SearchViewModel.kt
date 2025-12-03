package com.example.githubsearch.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.repository.RepoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * 検索画面のViewModel
 */
class SearchViewModel(
    private val repository: RepoRepository // リポジトリのインスタンス
) : ViewModel() {
    // UIの状態を保持するStateFlow
    private val _uiState = MutableStateFlow(SearchUiState())
    // UIの状態を公開する公開属性
    val uiState: StateFlow<SearchUiState> = _uiState

    // テキスト入力の更新
    fun onQueryChange(newQuery: String) {
        // 検索クエリを更新
        _uiState.update { it.copy(query = newQuery) }
    }

    // 検索ボタン押下時
    fun onSearchClick() {
        // 現在の検索クエリを取得
        val query = _uiState.value.query
        // 文字列がブランクの場合は何もしない
        if (query.isBlank()) return

        // 非同期で検索処理を実行
        viewModelScope.launch {
            // ローディング状態にする
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                // 文字列を検索して結果を取得
                val repos: List<Repo> = repository.searchRepos(query)
                // 成功時に StateFlow 更新
                _uiState.update { it.copy(isLoading = false, repos = repos) }
            } catch (e: Exception) {
                // 失敗時にエラーメッセージをセット
                _uiState.update {
                    it.copy(isLoading = false, errorMessage = e.message ?: "Unknown Error")
                }
            }
        }
    }
}
