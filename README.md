# Custom Tabs Playground

[Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)（[`androidx.browser`](https://developer.android.com/jetpack/androidx/releases/browser)）のカスタマイズを試せるサンプルアプリです。UI は Jetpack Compose で実装しています。

## 機能

- Custom Tabs 対応ブラウザを選んで開く
- [`CustomTabsIntent.Builder`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder) のパラメーターを 1 つずつ選んで開く、プリセットで開く
- 選んだブラウザの対応状況（宣言している機能と、このサンプルで確かめた結果）を見て、機能ごとに試す
- ナビゲーションイベントや、アクションボタン・メニューなどの操作をイベントログで見る

詳しくは [docs/features.md](docs/features.md) を見てください。

## 構成

ソースファイルの役割とマニフェストの宣言は [docs/structure.md](docs/structure.md) を見てください。

## 動作環境

- Android 7.0（API 24）以上
- Custom Tabs 対応ブラウザ（Chrome など）。非対応ブラウザしかない場合は通常のブラウザで開く
- 後から追加された API の多くはブラウザ側の対応が必要で、非対応なら無視される

## ビルドと実行

Android SDK（compileSdk 37）が必要です。`local.properties` に `sdk.dir` を設定するか、環境変数 `ANDROID_HOME` を設定してください。Gradle デーモンは `gradle/gradle-daemon-jvm.properties` の指定により JDK 25 で動き、見つからなければ Gradle が自動でダウンロードします。

```bash
./gradlew :app:installDebug
```

ビルドせずに試すときは、[インストールページ](https://android-custom-tabs-playground.pages.dev/install/)から APK を入れられます。Auth Tab の https の戻り先を試すには、このページの APK（共有の debug 鍵で署名したもの）が必要です。詳しくは [docs/features.md](docs/features.md#auth-tab) を見てください。

| 項目 | バージョン |
|---|---|
| Gradle | 9.8.2 |
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 |
| androidx.browser | 1.10.0 |

## ブラウザごとの確認結果

Chrome・Brave・Vivaldi・Edge・Samsung Internet・Firefox・Firefox Focus・DuckDuckGo・Y!ブラウザーで確かめた結果は [docs/browsers/](docs/browsers/README.md) にまとめています。

- ほぼすべての機能が反映されるのは Chrome と、Chromium ベースの Brave・Vivaldi です。
- [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) は、どのブラウザでも効きませんでした。
- Opera は [`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService) を持たないため、Custom Tabs 対応ブラウザとして一覧に出ません。

## 参考

- [Overview of Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)
- [Partial Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs/guide-partial-custom-tabs)
- [androidx.browser.customtabs API リファレンス](https://developer.android.com/reference/androidx/browser/customtabs/package-summary)
