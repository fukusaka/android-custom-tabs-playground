# 機能

## ブラウザ選択

メイン画面のブラウザ欄を押すと、Custom Tabs に対応したブラウザ（[`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService) を持つアプリ）がポップアップで一覧表示され、どのブラウザで開くかを選べます。一覧はポップアップを開くたびに取り直すため、アプリの起動中に入れたブラウザも表示されます。最初は既定ブラウザが選ばれた状態になり、選び直すとそのブラウザのサービスに接続し直します。開くときは [`Intent#setPackage`](https://developer.android.com/reference/android/content/Intent#setPackage(java.lang.String)) で、選んだブラウザに開き先を固定します。

## 設定を選んで開く

[`CustomTabsIntent.Builder`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder) のパラメーターを1つずつ選んでから開けます。真偽値の項目は「未指定／ON／OFF」から選び、「未指定」のときは Builder メソッドを呼ばずにブラウザの既定に任せます。

| グループ | 設定できる項目（API） |
|---|---|
| ツールバー | [`setShowTitle`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setShowTitle(boolean))、[`setUrlBarHidingEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setUrlBarHidingEnabled(boolean))、[`setShareState`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setShareState(int))、[`setCloseButtonIcon`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonIcon(android.graphics.Bitmap))、[`setCloseButtonPosition`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int))、[`setCloseButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonEnabled(boolean))、[`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent))、[`setBookmarksButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean))、[`setDownloadButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDownloadButtonEnabled(boolean))、[`setOpenInBrowserButtonState`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) |
| 配色 | [`setColorScheme`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int))、[`setDefaultColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDefaultColorSchemeParams(androidx.browser.customtabs.CustomTabColorSchemeParams)) / [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams))（ツールバー・ナビゲーションバー・区切り線・下部ツールバーの色、ダーク時のツールバー色） |
| メニュー・追加 UI | [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent))、[`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent))、[`setSecondaryToolbarSwipeUpGesture`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarSwipeUpGesture(android.app.PendingIntent))、[`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク長押しメニュー）、[`setStartAnimations`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setStartAnimations(android.content.Context,int,int)) / [`setExitAnimations`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setExitAnimations(android.content.Context,int,int)) |
| Partial Custom Tab | [`setInitialActivityHeightPx`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInitialActivityHeightPx(int))（高さの変更可否）、[`setToolbarCornerRadiusDp`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setToolbarCornerRadiusDp(int))、[`setBackgroundInteractionEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBackgroundInteractionEnabled(boolean))、[`setInitialActivityWidthPx`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInitialActivityWidthPx(int))、[`setActivitySideSheet*`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder)（ブレークポイント・位置・装飾・角丸・最大化） |
| 挙動 | [`setEphemeralBrowsingEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean))、[`setShareIdentityEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setShareIdentityEnabled(boolean))、[`setInstantAppsEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInstantAppsEnabled(boolean))、[`setSendToExternalDefaultHandlerEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSendToExternalDefaultHandlerEnabled(boolean))、[`setInitialNavigationAllowedToLeaveBrowser`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInitialNavigationAllowedToLeaveBrowser(boolean))、[`setTranslateLocale`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setTranslateLocale(java.util.Locale))、[`setNetwork`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setNetwork(android.net.Network))、セッションの有無 |

非推奨の API（[`setToolbarColor`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setToolbarColor(int))、[`addDefaultShareMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addDefaultShareMenuItem())、[`enableUrlBarHiding`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#enableUrlBarHiding())、[`addToolbarItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addToolbarItem(int,android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) など）と、ライブラリ内部向けの [`setPendingSession`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setPendingSession(androidx.browser.customtabs.CustomTabsSession.PendingSession)) は対象外です。

## プリセット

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

## 対応状況

メイン画面の「このブラウザの対応状況」で、選んでいるブラウザの対応状況を一覧にします。

- **ブラウザに問い合わせた結果**：[`CustomTabsClient.isEphemeralBrowsingSupported`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#isEphemeralBrowsingSupported(android.content.Context,java.lang.String)) / [`isSetNetworkSupported`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#isSetNetworkSupported(android.content.Context,java.lang.String)) / [`isAuthTabSupported`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#isAuthTabSupported(android.content.Context,java.lang.String)) と、[`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService) の intent-filter に宣言されたカテゴリ（配色・ナビゲーションバーの色・Trusted Web Activity・Web Share Target）を調べます。宣言は目安で、Firefox は何も宣言していなくても配色の指定が反映されます。
- **このサンプルで確かめた結果**：問い合わせでは分からない機能について、[ブラウザごとの確認結果](browsers/README.md)を表示します。派生版（Chrome Beta や Firefox Nightly など）には安定版の結果を当てはめ、その旨を表示します。確かめていないブラウザは「未確認」になります。各行の「試す」で、その機能だけを設定して開けます。

一覧の下のリンクから、そのブラウザの確認結果のページを開けます。

## Auth Tab

メイン画面の「Auth Tab で開く」で、[`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent) を使ってログイン役のページ（[`docs/auth/index.html`](auth/index.html)、GitHub Pages で配信）を開きます。戻り先は 2 通りから選べます。

- **カスタムスキーム**：`com.example.customtabs://callback`
- **https**：`https://fukusaka.github.io/android-custom-tabs-playground/auth/callback.html`。`fukusaka.github.io` には `assetlinks.json` を置いていないため、所有の確認に失敗します。

ページの「ログインする」を押すと、戻り先に `code` を付けて移ります。Auth Tab が返した結果コードと URL はイベントログに出ます。

Auth Tab に対応していないブラウザは、通常の Custom Tab として開きます。そのため、カスタムスキームへのリダイレクトは `AuthRedirectActivity` の intent-filter で受けてログに出し、Custom Tab を閉じてアプリに戻ります。

## ドキュメント

メイン画面の「ドキュメント」から、README と[ブラウザごとの確認結果](browsers/README.md)を開けます。アプリに同梱せず、GitHub 上の最新版を選んでいるブラウザの Custom Tab で開きます。

## イベントログ

メイン画面の下部に、次のものを新しい順に表示します。

- ブラウザとの接続状態と [`mayLaunchUrl`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsSession#mayLaunchUrl(android.net.Uri,android.os.Bundle,java.util.List%3Candroid.os.Bundle%3E)) の結果
- [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) で届くイベント（[`TAB_SHOWN`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#TAB_SHOWN) / [`NAVIGATION_STARTED`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#NAVIGATION_STARTED) / [`NAVIGATION_FINISHED`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#NAVIGATION_FINISHED) / [`TAB_HIDDEN`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#TAB_HIDDEN) など）
- アクションボタン、メニュー項目、下部ツールバー、上スワイプ、リンク長押しメニューの操作（アクションボタンと下部ツールバーの「URL をコピー」は、表示中の URL をクリップボードにもコピーする）
