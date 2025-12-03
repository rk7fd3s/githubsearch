package com.example.githubsearch.ui.detail

import androidx.lifecycle.ViewModel
import com.example.githubsearch.data.model.Repo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/**
 * 詳細画面のViewModel
 */
class DetailViewModel(
    repo: Repo // 詳細画面に表示するリポジトリ
) : ViewModel() {
    // UIの状態を保持するStateFlow
    private val _uiState = MutableStateFlow(repo)
    // UIの状態を公開する公開属性
    val uiState: StateFlow<Repo> = _uiState
}
