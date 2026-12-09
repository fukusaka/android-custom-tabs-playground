# Custom Tabs Playground

[Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)（`androidx.browser`）のカスタマイズを試せるサンプルアプリです。UI は Jetpack Compose で実装しています。

## 機能

### ブラウザ選択

メイン画面のブラウザ欄を押すと、Custom Tabs に対応したブラウザ（`CustomTabsService` を持つアプリ）がポップアップで一覧表示され、どのブラウザで開くかを選べます。一覧はポップアップを開くたびに取り直すため、アプリの起動中に入れたブラウザも表示されます。最初は既定ブラウザが選ばれた状態になり、選び直すとそのブラウザのサービスに接続し直します。開くときは `Intent#setPackage` で、選んだブラウザに開き先を固定します。

### 設定を選んで開く

`CustomTabsIntent.Builder` のパラメーターを1つずつ選んでから開けます。真偽値の項目は「未指定／ON／OFF」から選び、「未指定」のときは Builder メソッドを呼ばずにブラウザの既定に任せます。

| グループ | 設定できる項目（API） |
|---|---|
| ツールバー | `setShowTitle`、`setUrlBarHidingEnabled`、`setShareState`、`setCloseButtonIcon`、`setCloseButtonPosition`、`setCloseButtonEnabled`、`setActionButton`、`setBookmarksButtonEnabled`、`setDownloadButtonEnabled`、`setOpenInBrowserButtonState` |
| 配色 | `setColorScheme`、`setDefaultColorSchemeParams` / `setColorSchemeParams`（ツールバー・ナビゲーションバー・区切り線・下部ツールバーの色、ダーク時のツールバー色） |
| メニュー・追加 UI | `addMenuItem`、`setSecondaryToolbarViews`、`setSecondaryToolbarSwipeUpGesture`、`addCustomContentAction`（リンク長押しメニュー）、`setStartAnimations` / `setExitAnimations` |
| Partial Custom Tab | `setInitialActivityHeightPx`（高さの変更可否）、`setToolbarCornerRadiusDp`、`setBackgroundInteractionEnabled`、`setInitialActivityWidthPx`、`setActivitySideSheet*`（ブレークポイント・位置・装飾・角丸・最大化） |
| 挙動 | `setEphemeralBrowsingEnabled`、`setShareIdentityEnabled`、`setInstantAppsEnabled`、`setSendToExternalDefaultHandlerEnabled`、`setInitialNavigationAllowedToLeaveBrowser`、`setTranslateLocale`、`setNetwork`、セッションの有無 |

非推奨の API（`setToolbarColor`、`addDefaultShareMenuItem`、`enableUrlBarHiding`、`addToolbarItem` など）と、ライブラリ内部向けの `setPendingSession` は対象外です。

### プリセット

よく使う組み合わせをボタン1つで開けます。設定画面の「プリセットから始める」で読み込んでから、一部だけ変えることもできます。

| プリセット | 内容 |
|---|---|
| シンプル | 何も設定しない |
| カスタマイズ | ツールバー色、タイトル、共有ボタン、閉じるボタンの差し替えと右端配置、アクションボタン、メニュー項目、ブックマーク・ダウンロードボタン非表示、アニメーション |
| ダーク配色 | ダーク配色を強制し、ダーク用の配色を登録 |
| 下部ツールバー | 下部ツールバーと上スワイプ |
| 下部シート | 画面の 2/3 の高さの下部シート、裏のアプリを操作可能 |
| サイドシート | ブレークポイント 320dp、右側、区切り線、上の角丸、最大化ボタン |
| 履歴を残さない | Ephemeral |

### 対応状況

メイン画面の「このブラウザの対応状況」で、選んでいるブラウザの対応状況を一覧にします。

- **ブラウザに問い合わせた結果**：`CustomTabsClient.isEphemeralBrowsingSupported` / `isSetNetworkSupported` / `isAuthTabSupported` と、`CustomTabsService` の intent-filter に宣言されたカテゴリ（配色・ナビゲーションバーの色・Trusted Web Activity・Web Share Target）を調べます。宣言は目安で、Firefox は何も宣言していなくても配色の指定が反映されます。
- **このサンプルで確かめた結果**：問い合わせでは分からない機能について、下の「確認結果」の内容を表示します。Chrome・Firefox・Firefox Focus・DuckDuckGo・Edge・Brave・Vivaldi・Samsung Internet・Y!ブラウザーの結果を表示し、派生版（Chrome Beta / Dev / Canary、Firefox Beta / Nightly、Firefox Focus Beta / Nightly、Firefox Klar、Edge Beta、Brave Beta / Nightly、Samsung Internet Beta）には安定版の結果を当てはめ、その旨を表示します。それ以外のブラウザは「未確認」になります。各行の「試す」で、その機能だけを設定して開けます。

### イベントログ

メイン画面の下部に、次のものを新しい順に表示します。

- ブラウザとの接続状態と `mayLaunchUrl` の結果
- `CustomTabsCallback.onNavigationEvent` で届くイベント（`TAB_SHOWN` / `NAVIGATION_STARTED` / `NAVIGATION_FINISHED` / `TAB_HIDDEN` など）
- アクションボタン、メニュー項目、下部ツールバー、上スワイプ、リンク長押しメニューの操作（アクションボタンと下部ツールバーの「URL をコピー」は、表示中の URL をクリップボードにもコピーする）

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

## Custom Tabs 対応ブラウザと宣言している機能

Pixel 10a（Android API 37）に入れたブラウザについて、`CustomTabsService` を持つか（ブラウザ選択に出るか）と、intent-filter に宣言しているカテゴリを調べた結果です。「宣言」は目安で、宣言がなくても動く機能があります（Firefox は何も宣言していませんが、配色の指定は反映されます）。

| ブラウザ | パッケージ名 | 履歴を残さない | ネットワーク指定 | Auth Tab | 配色 | ナビゲーションバー色 | TWA | TWA 全画面 | Web Share Target |
|---|---|---|---|---|---|---|---|---|---|
| Chrome（Beta / Dev / Canary も同じ） | `com.android.chrome` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Edge（Beta も同じ） | `com.microsoft.emmx` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Brave（Beta / Nightly も同じ） | `com.brave.browser` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Vivaldi | `com.vivaldi.browser` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Samsung Internet（Beta も同じ） | `com.sec.android.app.sbrowser` | － | ○ | － | － | － | ○ | ○ | － |
| DuckDuckGo | `com.duckduckgo.mobile.android` | － | － | － | － | － | － | － | － |
| Y!ブラウザー | `jp.co.yahoo.android.ybrowser` | － | － | － | － | － | － | － | － |
| Firefox（Beta / Nightly も同じ） | `org.mozilla.firefox` | － | － | － | － | － | － | － | － |
| Firefox Focus（Nightly・Klar も同じ） | `org.mozilla.focus` | － | － | － | － | － | － | － | － |

Opera（`com.opera.browser`、Beta・GX・Mini を含む）は `CustomTabsService` を持たないため、Custom Tabs 対応ブラウザとして一覧に出ません。

## Chrome での確認結果

API 37 のエミュレータ上の Chrome で確認した結果です。ブラウザやバージョンが違うと結果も変わることがあります。

| 機能 | 結果 |
|---|---|
| 配色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に、メニューボタンが左端に移る |
| `setCloseButtonEnabled(false)` | 閉じるボタンが消える |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | メニュー上段のブックマーク・ダウンロードアイコンが消える |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in Chrome browser」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用の配色が使われる（ページ本体の配色はサイト次第） |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `setSecondaryToolbarColor` | 反映されない（背景が白のまま） |
| `setSecondaryToolbarSwipeUpGesture` | 下部ツールバーを上にスワイプすると PendingIntent が届く（URL などは付かない） |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が追加され、押すとリンクのテキストと URL が届く |
| 下部シート + `setBackgroundInteractionEnabled(true)` | シートを開いたまま裏のアプリを操作できる |
| セッションなしで下部シートを指定 | Partial にならず全画面で開く |
| サイドシート | 縦向きのスマートフォンでは、ブレークポイントを 320dp に下げても下部シートになる。横向き（約 914dp）ではサイドシートになる |
| `setEphemeralBrowsingEnabled(true)` | シークレット相当で開き、スクリーンショットが禁止される（真っ黒に写る） |
| `setShareIdentityEnabled` / `setInstantAppsEnabled` / `setSendToExternalDefaultHandlerEnabled` / `setInitialNavigationAllowedToLeaveBrowser` / `setTranslateLocale` / `setNetwork` | 指定しても問題なく開くが、見た目での違いは確認できていない |

ブラウザ選択は、実機（Pixel 10a）で Chrome と Firefox Focus を切り替えて確認しました。選んだブラウザに接続し直し、そのブラウザの Custom Tab で開きます。

## Firefox での確認結果

同じエミュレータに Firefox 161.0.1 を入れ、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色・タイトル・閉じるアイコン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く。メニュー項目はメニュー最下部に並ぶ |
| `setBookmarksButtonEnabled(false)` | メニューの「Bookmark page」は残る |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in Firefox」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われる |
| `setSecondaryToolbarViews` | 表示されない |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート | Partial にならず全画面で開く |
| サイドシート | 横向き（約 914dp）でもサイドシートにならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない |
| `CustomTabsCallback.onNavigationEvent` | 届かない（接続とセッション作成はできる） |

## Firefox Focus での確認結果

Pixel 10a の Firefox Focus で、プリセットごとに確認した結果です。端末は開発者オプションの「アクティビティを保持しない」が ON の状態です。

| 機能 | 結果 |
|---|---|
| ツールバー色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く。メニュー項目はメニュー最下部に並ぶ |
| `setBookmarksButtonEnabled` / `setDownloadButtonEnabled` | Focus のメニューにはもともとブックマーク・ダウンロードがない |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Firefox Focus で開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われる |
| `setSecondaryToolbarViews` | 表示されない |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向き（約 914dp）でも Partial にならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない（Focus はもともと履歴を残さない） |
| `CustomTabsCallback.onNavigationEvent` | 未確認（「アクティビティを保持しない」によって Custom Tab を開いた時点で ViewModel ごと接続が切れるため） |

## DuckDuckGo での確認結果

Pixel 10a の DuckDuckGo で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映される |
| タイトル・閉じるアイコン | 変わらない |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` / `addMenuItem` | どちらも出ない |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in DuckDuckGo」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われない |
| `setSecondaryToolbarViews` | 表示されない |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向きでも Partial にならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない |

## Edge・Brave・Vivaldi・Samsung Internet・Y!ブラウザーでの確認結果

Pixel 10a で、プリセットごとに確認した結果です（○ 反映される、△ 一部、× 反映されない、－ 該当なし、? 未確認）。

| 機能 | Edge | Brave | Vivaldi | Samsung Internet | Y!ブラウザー |
|---|---|---|---|---|---|
| ツールバー色 | × | ○ | ○ | × | ○ |
| タイトル | ○ | ○ | ○ | ○ | ○ |
| 閉じるアイコンの差し替え | × | ○ | ○ | ○ | × |
| `setCloseButtonPosition(END)` | ○ | ○ | ○ | ○ | × |
| `setActionButton` | × | ○ | ○ | ○ | × |
| `addMenuItem` | ○ | ○ | ○ | ○ | × |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | ×（☆ も ↓ も残る） | △（☆ は消え、↓ は残る） | △（☆ は消え、↓ は残る） | ×（「ブックマークに追加」が残る） | － |
| `setOpenInBrowserButtonState(OFF)` | × | × | × | × | × |
| `setColorScheme(DARK)` + `setColorSchemeParams` | × | ○ | ○ | × | × |
| `setSecondaryToolbarViews` | ○ | ○ | ○ | ○ | ×（Y!ブラウザーの検索バーが出る） |
| `addCustomContentAction`（リンク） | ○ | ○ | ○ | × | × |
| 下部シート | ○ | ○ | ○ | ○ | × |
| サイドシート（横向き） | ○ | ○ | ○ | ○ | × |
| `setEphemeralBrowsingEnabled(true)` | ○ | ○ | ○ | × | × |
| `CustomTabsCallback.onNavigationEvent` | ○ | ○ | ○ | ○ | × |

- Chromium ベースの Brave と Vivaldi は、Chrome とほぼ同じ結果です。
- Edge・Samsung Internet はツールバー色を反映しないため、ダーク配色の指定も見た目に出ません。
- Y!ブラウザーは、ツールバー色とタイトル以外ほとんど反映しません。
- `setOpenInBrowserButtonState(OFF)` は、確かめたどのブラウザでもメニューの「〜で開く」を消しませんでした。

## 実装上の注意

- **PendingIntent は `FLAG_MUTABLE` にする。** ブラウザが表示中の URL（下部ツールバーでは押された View の ID も）を Intent に詰めて送るため、IMMUTABLE だと受け取れません。
- **ブラウザから届く情報の入れ場所は操作ごとに違う。** アクションボタン・メニュー項目・下部ツールバーは Intent の data に表示中の URL が入ります。リンク長押しメニューは `EXTRA_CONTEXT_LINK_URL` / `EXTRA_CONTEXT_LINK_TEXT` に対象リンクが入り、data は空です。上スワイプには何も付きません。
- **操作の結果を Toast で出さない。** Custom Tab の表示中はアプリがバックグラウンド扱いになり、通知許可がないと Toast が抑止されます。このサンプルではクリップボードへのコピーとイベントログで結果を示しています。
- **下部ツールバーの背景色は RemoteViews 側でも塗る。** `setSecondaryToolbarColor` が反映されないブラウザがあり、白文字が白背景に溶けて見えなくなります。
- **選択内容は SavedStateHandle にも保存する。** Custom Tab の表示中は呼び出し元の Activity がバックグラウンドになり、「アクティビティを保持しない」やメモリ不足で破棄されることがあります。ViewModel だけに持たせると、戻ったときに選んだブラウザや設定が初期値に戻ります。
- **Partial Custom Tab にはセッションが必要。** ブラウザへの接続前やセッションなしで開くと全画面になります。
- **`CustomTabsCallback` は Binder スレッドから呼ばれる。** UI を更新する前にメインスレッドへ切り替えています。
- **Chrome は Custom Tab のツールバーで、閉じるボタンの右に最小化ボタン（∨、「タブを最小化」）を表示する。** 押すとタブが PiP（小窓）になります。
  - アプリから消す API はありません。androidx.browser 1.10.0 にも、Chrome が読む Intent extra にも、最小化に関するものは見当たりませんでした。
  - 下部シート・サイドシートで開いたときは表示されません。
  - Edge も同じ位置に最小化ボタンを表示します。

## 参考

- [Overview of Android Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs)
- [Partial Custom Tabs](https://developer.chrome.com/docs/android/custom-tabs/guide-partial-custom-tabs)
- [androidx.browser.customtabs API リファレンス](https://developer.android.com/reference/androidx/browser/customtabs/package-summary)
