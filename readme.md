# GitHubリポジトリ検索アプリ (in Jetpack Compose)

Kotlin + Jetpack Composeで構築された、モダンなAndroid向けGitHubリポジトリ検索アプリです。

このプロジェクトは、Androidのモダンな開発手法（MVVMアーキテクチャ、宣言的UI、テスト戦略など）を学ぶための、実践的なサンプルとして作成されています。

## ✨ 機能

*   **キーワード検索**: GitHub上のリポジトリをリアルタイムで検索できます。
*   **リポジトリ一覧**: 検索結果をリスト形式で表示します。
*   **詳細画面**: 各リポジトリの詳細情報（スター数、フォーク数など）を確認できます。

## 🛠️ 技術スタックとアーキテクチャ

このアプリは、Google推奨のMVVMアーキテクチャを採用しています。UI、ビジネスロジック、データ層が明確に分離されており、保守性とテストのしやすさを高めています。

| カテゴリ          | 使用技術                                                                                                        | 目的                                       |
| :---------------- | :-------------------------------------------------------------------------------------------------------------- | :----------------------------------------- |
| **UI**            | [Jetpack Compose](https://developer.android.com/jetpack/compose)                                                | 宣言的UIの構築                             |
| **アーキテクチャ**  | MVVM + [ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)                          | UIロジックと状態管理                       |
| **非同期処理**      | [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)                                       | 効率的な非同期処理                         |
| **DI (手動)**     | Constructor Injection                                                                                           | 依存関係の注入とテストの容易化             |
| **API通信**       | [Retrofit](https://square.github.io/retrofit/) + [Gson](https://github.com/google/gson)                           | REST APIとの通信                           |
| **画像読み込み**    | [Coil](https://coil-kt.github.io/coil/)                                                                         | Composeでの非同期画像表示                  |
| **画面遷移**        | [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)                                  | Composable間のナビゲーション管理           |
| **単体テスト**      | [JUnit](https://junit.org/junit5/), [Mockito](https://github.com/mockito/mockito-kotlin), [Robolectric](http://robolectric.org/) | ViewModelとRepository層のロジックを検証    |
| **UIテスト**        | [Compose Test](https://developer.android.com/jetpack/compose/testing)                                           | Composableの表示とインタラクションを検証   |

<details>
<summary>アーキテクチャ図</summary>

```
   UI (Compose)
        │
        └─> ViewModel
               │
               └─> Repository
                      │
                      └─> GitHub API (Retrofit)
```

- **ViewModel**: UIの状態(State)を保持し、`Repository`からデータを取得します。
- **Repository**: データソース（この場合はGitHub API）へのアクセスを抽象化し、ビジネスロジックの置き場所となります。
- **DTO (Data Transfer Object)**: APIレスポンスをマッピングするための中間データクラス(`RepoDto`など)を使用し、データ層とUI層のモデルを分離しています。

</details>

## 🧪 テスト戦略

このプロジェクトでは、各レイヤーの責務に応じたテストを実装しています。

- **Repository層のテスト (`RepoRepositoryTest.kt`)**:
  - `GitHubApi`インターフェースを`Mockito`でモック化。
  - APIが成功レスポンス、または空のレスポンスを返した際に、`Repository`がUI層向けのデータモデル(`Repo`)に正しく変換・マッピングできているかを検証します。

- **ViewModel層のテスト**:
  - `Repository`をモック化し、UIの状態(`StateFlow`)が期待通りに更新されるかを検証します。

- **UI層のテスト**:
  - `ComposeTestRule`を使用し、特定のUI状態を渡した際にComposableが正しく表示されるか、またユーザーの操作（クリックなど）に正しく反応するかを検証します。

## 🚀 セットアップ方法


1.リポジトリをクローン
```
sh
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
    
```

2.Android Studioで開く: Android Studio (Hedgehog 🦔 or later) でプロジェクトを開きます。

3.ビルド & 実行: Gradleの同期が完了したら、通常通りアプリをビルドして実行します。

## 📄 ライセンス

```

Copyright 2025 YOUR_NAME

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```
