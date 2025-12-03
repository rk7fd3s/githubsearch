package com.example.githubsearch.data.model

import com.google.gson.annotations.SerializedName

/**
 * GitHub APIのレスポンスモデル
 * @param totalCount 検索結果の総件数
 * @param items 検索結果のリスト
 */
data class RepoSearchResponseDto(
    @SerializedName("total_count") val totalCount: Int,
    val items: List<RepoDto> // 検索結果のリスト
)

/**
 * リポジトリの情報を保持するモデル
 * @param id ID
 * @param name リポジトリ名
 * @param fullName フルネーム
 * @param owner オーナー情報
 * @param stars スター数
 * @param forks フォーク数
 * @param openIssues イシュー数
 * @param description 説明
 * @param htmlUrl URL
 */
data class RepoDto(
    val id: Long, // ID
    val name: String, // リポジトリ名
    @SerializedName("full_name") val fullName: String,
    val owner: OwnerDto, // オーナー情報
    @SerializedName("stargazers_count") val stars: Int, // スター数
    @SerializedName("forks_count") val forks: Int, // フォーク数
    @SerializedName("open_issues_count") val openIssues: Int, // イシュー数
    val description: String?, // 説明
    @SerializedName("html_url") val htmlUrl: String // URL
)

data class OwnerDto(
    val login: String, // ログインID
    @SerializedName("avatar_url") val avatarUrl: String // アバターURL
)

/**
 * UIで表示するリポジトリのモデル
 * @param id ID
 */
data class Repo(
    val id: Long,
    val name: String,
    val ownerName: String,
    val stars: Int,
    val forks: Int,
    val description: String?,
    val htmlUrl: String
)

/**
 * RepoDtoをRepoに変換する拡張関数
 */
fun RepoDto.toRepo(): Repo = Repo(
    id = id,
    name = name,
    ownerName = owner.login,
    stars = stars,
    forks = forks,
    description = description,
    htmlUrl = htmlUrl
)
