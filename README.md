# Custom Tabs Sample

[Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)（`androidx.browser`）の主な機能を1画面で試せるサンプルアプリです。UI は Jetpack Compose で実装しています。

## 機能

| ボタン | 内容 |
|---|---|
| プリフェッチ (mayLaunchUrl) | 入力した URL をブラウザに先読みさせる |
| シンプルに開く | 設定なしの `CustomTabsIntent` で開く |
| カスタマイズして開く | ツールバー・ナビゲーションバーの色、ページタイトル表示、スクロールで URL バーを隠す、共有ボタン、独自の閉じるアイコン、独自メニュー項目、開閉アニメーションを設定して開く |
| Partial Custom Tab で開く | 画面の 2/3 の高さで下からシート表示する（高さはドラッグで変更可） |

画面下部のイベントログには、ブラウザとの接続状態と `CustomTabsCallback.onNavigationEvent` で届くイベント（`TAB_SHOWN` / `NAVIGATION_STARTED` / `NAVIGATION_FINISHED` / `TAB_HIDDEN` など）を新しい順に表示します。

カスタマイズ版のメニュー項目「URL をコピー」を押すと、表示中のページの URL がクリップボードにコピーされます。

## 構成

```
app/src/main/java/com/example/customtabs/
├── MainActivity.kt          操作画面とイベントログ。onStart / onStop で接続・切断する
├── CustomTabsConnector.kt   対応ブラウザへの接続、warmup、セッション作成、mayLaunchUrl、ナビゲーション通知
├── CustomTabLauncher.kt     3種類の起動方法
└── MenuActionReceiver.kt    独自メニュー項目の PendingIntent を受け、URL をクリップボードにコピーする
```

`AndroidManifest.xml` では、Android 11 以降のパッケージ可視性制限下でも Custom Tabs 対応ブラウザを検出できるよう、`<queries>` で `CustomTabsService` を宣言しています。

## 動作環境

- Android 7.0（API 24）以上
- Custom Tabs 対応ブラウザ（Chrome など）。非対応ブラウザしかない場合は通常のブラウザで開く
- Partial Custom Tab はブラウザ側の対応が必要（非対応なら全画面で開く）

## ビルドと実行

Android SDK（compileSdk 37）が必要です。Gradle デーモンは `gradle/gradle-daemon-jvm.properties` の指定により JDK 25 で動き、見つからなければ Gradle が自動でダウンロードします。`local.properties` に `sdk.dir` を設定するか、環境変数 `ANDROID_HOME` を設定してください。

```bash
./gradlew :app:installDebug
```

| 項目 | バージョン |
|---|---|
| Gradle | 9.8.2 |
| Android Gradle Plugin | 9.4.1 |
| Kotlin | 2.4.21 |
| androidx.browser | 1.10.0 |

## 実装上の注意

- **独自メニュー項目の `PendingIntent` は `FLAG_MUTABLE` にする。** ブラウザが表示中の URL を Intent の data に詰めて送るため、IMMUTABLE だと URL を受け取れません。
- **メニュー項目の結果を Toast で出さない。** Custom Tab の表示中はアプリがバックグラウンド扱いになり、通知許可がないと Toast が抑止されます。このサンプルではクリップボードへのコピーにしています。
- **`CustomTabsCallback` は Binder スレッドから呼ばれる。** UI を更新する前にメインスレッドへ切り替えています。
- **Chrome は Custom Tab のツールバーに最小化ボタン（∨）を表示する。** 押すとタブが PiP（小窓）になります。

## 参考

- [Overview of Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)
- [Partial Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs/guide-partial-custom-tabs)
- [androidx.browser.customtabs API リファレンス](https://developer.android.com/reference/androidx/browser/customtabs/package-summary)
