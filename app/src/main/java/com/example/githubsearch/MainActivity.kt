package com.example.githubsearch

import RepoItem
import SearchScreen
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.util.Log.e
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.githubsearch.data.api.RetrofitInstance
import com.example.githubsearch.data.model.Repo
import com.example.githubsearch.data.repository.RepoRepository
import com.example.githubsearch.navigation.NavRoutes
import com.example.githubsearch.ui.detail.DetailScreen
import com.example.githubsearch.ui.detail.DetailViewModel
import com.example.githubsearch.ui.search.SearchViewModel
import com.example.githubsearch.ui.theme.GithubsearchTheme
import com.google.gson.Gson
import java.net.URLDecoder
import java.net.URLEncoder

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Retrofitのインスタンスを作成
        val repository = RepoRepository(RetrofitInstance.api)
        // Gsonのインスタンスを作成
        val gson = Gson()

        // enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val searchViewModel = SearchViewModel(repository)

            NavHost(
                navController = navController,
                startDestination = NavRoutes.Search.route
            ) {
                // ---- Search Screen ----
                composable(NavRoutes.Search.route) {
                    GithubsearchTheme {
                        SearchScreen(
                            viewModel = searchViewModel,
                            onRepoClick = { repo ->
                                val json = gson.toJson(repo)
                                val encoded = URLEncoder.encode(json, "UTF-8")
                                navController.navigate(
                                    NavRoutes.Detail.createRoute(encoded)
                                )
                            }
                        )
                    }
                }

                // ---- Detail Screen ----
                composable(
                    route = NavRoutes.Detail.route
                ) { backStackEntry ->
                    val encoded = backStackEntry.arguments?.getString("repoJson") ?: ""
                    val json = URLDecoder.decode(encoded, "UTF-8")
                    val repo = gson.fromJson(json, Repo::class.java)

                    val detailViewModel = DetailViewModel(repo)

                    GithubsearchTheme {
                        DetailScreen(
                            viewModel = detailViewModel,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GithubsearchTheme {
        Greeting("Android")
    }
}

@Preview(showBackground = true)
@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun SearchScreenPreview() {
    val viewModel = SearchViewModel(RepoRepository(RetrofitInstance.api))
    GithubsearchTheme {
        SearchScreen(viewModel, onRepoClick = {})
    }
}