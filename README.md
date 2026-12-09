# Custom Tabs Playground

[Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)（`androidx.browser`）のカスタマイズを試せるサンプルアプリです。UI は Jetpack Compose で実装しています。

## 機能

- Custom Tabs 対応ブラウザを選んで開く
- `CustomTabsIntent.Builder` のパラメーターを 1 つずつ選んで開く、プリセットで開く
- 選んだブラウザの対応状況（宣言している機能と、このサンプルで確かめた結果）を見て、機能ごとに試す
- ナビゲーションイベントや、アクションボタン・メニューなどの操作をイベントログで見る

詳しくは [docs/features.md](docs/features.md) を見てください。

## 構成

```
app/src/main/java/com/example/customtabs/
├── MainActivity.kt              画面の切り替え
├── MainScreen.kt                ブラウザ選択、プリセット、イベントログ
├── OptionsScreen.kt             パラメーターを選ぶ画面
├── SupportScreen.kt             選んだブラウザの対応状況
├── MainViewModel.kt             選択中のブラウザ・設定・接続を保持する（画面回転で失われないようにするため）
├── CustomTabOptions.kt          設定項目とプリセットの定義
├── CustomTabLauncher.kt         設定から CustomTabsIntent を組み立てて開く
├── BrowserFinder.kt             Custom Tabs 対応ブラウザの一覧と既定ブラウザ
├── BrowserCapabilities.kt       ブラウザが宣言している対応機能の問い合わせ
├── ObservedSupport.kt           ブラウザごとに確かめた結果
├── CustomTabsConnector.kt       ブラウザへの接続、warmup、セッション作成、mayLaunchUrl、ナビゲーション通知
├── CustomTabActionReceiver.kt   ブラウザから届く PendingIntent を受ける
└── EventLog.kt                  画面に表示するイベントログ（プロセス単位で保持）
```

`AndroidManifest.xml` では、次の2つを宣言しています。

- `<queries>` で `CustomTabsService`：Android 11 以降のパッケージ可視性制限下でも対応ブラウザを一覧にするため
- `ACCESS_NETWORK_STATE`：`setNetwork` に渡す現在のネットワークを取得するため

## 動作環境

- Android 7.0（API 24）以上
- Custom Tabs 対応ブラウザ（Chrome など）。非対応ブラウザしかない場合は通常のブラウザで開く
- 後から追加された API の多くはブラウザ側の対応が必要で、非対応なら無視される

## ビルドと実行

Android SDK（compileSdk 37）が必要です。`local.properties` に `sdk.dir` を設定するか、環境変数 `ANDROID_HOME` を設定してください。Gradle デーモンは `gradle/gradle-daemon-jvm.properties` の指定により JDK 25 で動き、見つからなければ Gradle が自動でダウンロードします。

```bash
./gradlew :app:installDebug
```

| 項目 | バージョン |
|---|---|
| Gradle | 9.8.2 |
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 |
| androidx.browser | 1.10.0 |

## ブラウザごとの確認結果

Chrome・Brave・Vivaldi・Edge・Samsung Internet・Firefox・Firefox Focus・DuckDuckGo・Y!ブラウザーで確かめた結果は [docs/browsers/](docs/browsers/README.md) にまとめています。

- ほぼすべての機能が反映されるのは Chrome と、Chromium ベースの Brave・Vivaldi です。
- `setOpenInBrowserButtonState(OFF)` は、どのブラウザでも効きませんでした。
- Opera は `CustomTabsService` を持たないため、Custom Tabs 対応ブラウザとして一覧に出ません。

## 参考

- [Overview of Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)
- [Partial Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs/guide-partial-custom-tabs)
- [androidx.browser.customtabs API リファレンス](https://developer.android.com/reference/androidx/browser/customtabs/package-summary)
