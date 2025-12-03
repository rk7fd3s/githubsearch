package com.example.githubsearch.navigation

/**
 * Navigation Route定義
 */
sealed class NavRoutes(val route: String) {
    // 検索画面と詳細画面のルート定義
    object Search : NavRoutes("search")
    // 詳細画面のルート定義
    object Detail : NavRoutes("detail/{repoJson}") {
        fun createRoute(repoJson: String) = "detail/$repoJson"
    }
}
