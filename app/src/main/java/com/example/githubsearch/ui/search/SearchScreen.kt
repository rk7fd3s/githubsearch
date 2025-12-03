import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.githubsearch.data.api.RetrofitInstance
import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.repository.RepoRepository
import com.example.githubsearch.ui.search.SearchViewModel
import com.example.githubsearch.ui.theme.GithubsearchTheme

/**
 * 検索画面のComposable関数
 */
@Composable
fun SearchScreen(
    viewModel: SearchViewModel, // ViewModelの注入
    onRepoClick: (Repo) -> Unit // リポジトリクリック時のコールバック
    ) {
    // UI状態の取得
    val uiState by viewModel.uiState.collectAsState()

    // UIの構築
    Column(modifier = Modifier.padding(16.dp)) {
        // 検索入力フィールド
        TextField(
            modifier = Modifier.fillMaxWidth(), // 幅を画面いっぱいに広げる
            value = uiState.query, // 現在の検索クエリ
            onValueChange = { viewModel.onQueryChange(it) }, // クエリ変更時の処理
            label = { Text("Search GitHub") } // ラベルテキスト
        )
        // 検索ボタン
        // クリックで検索処理を開始
        Button(onClick = { viewModel.onSearchClick() }) {
            Text("Search")
        }

        // ローディングインジケーターの表示
        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.padding(16.dp))
        }

        // エラーメッセージの表示
        uiState.errorMessage?.let { Text("Error: $it", color = Color.Red) }

        // 検索結果リストの表示
        LazyColumn {
            // 各リポジトリアイテムを表示
            items(uiState.repos) { repo ->
                RepoItem(repo = repo, onClick = { onRepoClick(repo) })
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview
@Composable
fun SearchScreenPreview() {
    GithubsearchTheme {
        SearchScreen(viewModel = SearchViewModel(RepoRepository(RetrofitInstance.api)), onRepoClick = {})
    }
}

/**
 * リポジトリアイテムのComposable関数
 */
@Composable
fun RepoItem(repo: Repo, onClick: () -> Unit) {
    // リポジトリ情報の表示
    Column(
        modifier = Modifier
            .fillMaxWidth() // 幅を画面いっぱいに広げる
            .clickable { onClick() } // クリック可能にする
            .padding(16.dp) // パディングを追加
    ) {
        // リポジトリ名とオーナー名の表示
        Text("${repo.ownerName}/${repo.name}", style = MaterialTheme.typography.titleMedium)
        // スター数の表示
        Text("⭐ ${repo.stars} / 🍴 ${repo.forks}")
    }
}

@Preview(showBackground = true)
@Preview
@Composable
fun RepoItemPreview() {
    val repo = Repo(
        id = 1,
        name = "Sample Repo",
        ownerName = "sampleOwner",
        stars = 100,
        forks = 50,
        description = "This is a sample repository.",
        htmlUrl = "https://github.com/fefe/SampleRepo"
    )
    GithubsearchTheme {
        RepoItem(repo = repo, onClick = { })
    }
}