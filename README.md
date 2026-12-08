# Custom Tabs Sample

[Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)（`androidx.browser`）の主なカスタマイズを1画面で試せるサンプルアプリです。UI は Jetpack Compose で実装しています。

## 機能

| ボタン | 使っている API |
|---|---|
| プリフェッチ (mayLaunchUrl) | `CustomTabsSession.mayLaunchUrl` |
| シンプルに開く | 設定なしの `CustomTabsIntent` |
| カスタマイズして開く | 配色（`setDefaultColorSchemeParams`）、`setShowTitle`、`setUrlBarHidingEnabled`、`setShareState`、`setCloseButtonIcon`、`setCloseButtonPosition`、`setActionButton`、`addMenuItem`、`setBookmarksButtonEnabled`、`setDownloadButtonEnabled`、`setOpenInBrowserButtonState`、`setStartAnimations` / `setExitAnimations` |
| ダーク配色で開く | `setColorScheme`、`setColorSchemeParams`（ダーク用の配色を別に登録） |
| 下部ツールバー付きで開く | `setSecondaryToolbarViews`（RemoteViews）、`setSecondaryToolbarColor` |
| 下部シート (Partial) で開く | `setInitialActivityHeightPx`、`setToolbarCornerRadiusDp`、`setBackgroundInteractionEnabled` |
| サイドシート (Partial) で開く | `setInitialActivityWidthPx`、`setActivitySideSheet*`（ブレークポイント・位置・区切り・角丸・最大化） |
| 履歴を残さず開く (Ephemeral) | `setEphemeralBrowsingEnabled` |

画面下部のイベントログには、次のものを新しい順に表示します。

- ブラウザとの接続状態
- `CustomTabsCallback.onNavigationEvent` で届くイベント（`TAB_SHOWN` / `NAVIGATION_STARTED` / `NAVIGATION_FINISHED` / `TAB_HIDDEN` など）
- アクションボタン・メニュー項目・下部ツールバーの操作（アクションボタンと下部ツールバーの「URL をコピー」は、表示中の URL をクリップボードにもコピーする）

## 構成

```
app/src/main/java/com/example/customtabs/
├── MainActivity.kt              操作画面。onStart / onStop でブラウザに接続・切断する
├── CustomTabsConnector.kt       対応ブラウザへの接続、warmup、セッション作成、mayLaunchUrl、ナビゲーション通知
├── CustomTabLauncher.kt         各ボタンの起動方法
├── CustomTabActionReceiver.kt   アクションボタン・メニュー項目・下部ツールバーの PendingIntent を受ける
└── EventLog.kt                  画面に表示するイベントログ（プロセス単位で保持）
```

`AndroidManifest.xml` では、Android 11 以降のパッケージ可視性制限下でも Custom Tabs 対応ブラウザを検出できるよう、`<queries>` で `CustomTabsService` を宣言しています。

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

## Chrome での確認結果

API 37 のエミュレータ上の Chrome で確認した結果です。ブラウザやバージョンが違うと結果も変わることがあります。

| 機能 | 結果 |
|---|---|
| 配色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に、メニューボタンが左端に移る |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | メニュー上段のブックマーク・ダウンロードアイコンが消える |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in Chrome browser」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用の配色が使われる（ページ本体の配色はサイト次第） |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `setSecondaryToolbarColor` | 反映されない（背景が白のまま） |
| 下部シート + `setBackgroundInteractionEnabled(true)` | シートを開いたまま裏のアプリを操作できる |
| サイドシート | 縦向きのスマートフォンでは、ブレークポイントを 320dp に下げても下部シートになる。横向き（約 914dp）ではサイドシートになる |
| `setEphemeralBrowsingEnabled(true)` | シークレット相当で開き、スクリーンショットが禁止される（真っ黒に写る） |

## 実装上の注意

- **PendingIntent は `FLAG_MUTABLE` にする。** ブラウザが表示中の URL（下部ツールバーでは押された View の ID も）を Intent に詰めて送るため、IMMUTABLE だと受け取れません。
- **操作の結果を Toast で出さない。** Custom Tab の表示中はアプリがバックグラウンド扱いになり、通知許可がないと Toast が抑止されます。このサンプルではクリップボードへのコピーとイベントログで結果を示しています。
- **下部ツールバーの背景色はレイアウト側でも指定する。** `setSecondaryToolbarColor` が反映されないブラウザがあり、白文字が白背景に溶けて見えなくなります。
- **`CustomTabsCallback` は Binder スレッドから呼ばれる。** UI を更新する前にメインスレッドへ切り替えています。
- **Chrome は Custom Tab のツールバーに最小化ボタン（∨）を表示する。** 押すとタブが PiP（小窓）になります。

## 参考

- [Overview of Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)
- [Partial Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs/guide-partial-custom-tabs)
- [androidx.browser.customtabs API リファレンス](https://developer.android.com/reference/androidx/browser/customtabs/package-summary)
