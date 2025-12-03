package com.example.githubsearch.ui.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.githubsearch.data.model.Repo

/**
 * 詳細画面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: DetailViewModel, // 詳細画面のViewModel
    onNavigateBack: () -> Unit // 前の画面に戻るためのコールバック
) {
    // UIの状態を監視
    val repo = viewModel.uiState.collectAsState().value
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    // 必要に応じてタイトルを表示します
                    // Text(text = repo.fullName())
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
                    modifier = androidx . compose . ui . Modifier
                    .padding(innerPadding) // TopAppBarの領域を避けるためにpaddingを適用
                .padding(horizontal = 16.dp) // 元々の左右のpaddingを維持
                .fillMaxSize()
        ) {
            Text(
                text = repo.fullName(),
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = repo.description ?: "No description",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("⭐ Stars: ${repo.stars}")
            Text("🍴 Forks: ${repo.forks}")

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    // GitHub ページを開く
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(repo.htmlUrl))
                    context.startActivity(intent)
                }
            ) {
                Text("Open in GitHub")
            }
        }
    }
}

// 便利メソッド（UI用）
private fun Repo.fullName(): String = "$ownerName/$name"
