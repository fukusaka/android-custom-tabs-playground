# 機能

## ブラウザ選択

メイン画面のブラウザ欄を押すと、Custom Tabs に対応したブラウザ（`CustomTabsService` を持つアプリ）がポップアップで一覧表示され、どのブラウザで開くかを選べます。一覧はポップアップを開くたびに取り直すため、アプリの起動中に入れたブラウザも表示されます。最初は既定ブラウザが選ばれた状態になり、選び直すとそのブラウザのサービスに接続し直します。開くときは `Intent#setPackage` で、選んだブラウザに開き先を固定します。

## 設定を選んで開く

`CustomTabsIntent.Builder` のパラメーターを1つずつ選んでから開けます。真偽値の項目は「未指定／ON／OFF」から選び、「未指定」のときは Builder メソッドを呼ばずにブラウザの既定に任せます。

| グループ | 設定できる項目（API） |
|---|---|
| ツールバー | `setShowTitle`、`setUrlBarHidingEnabled`、`setShareState`、`setCloseButtonIcon`、`setCloseButtonPosition`、`setCloseButtonEnabled`、`setActionButton`、`setBookmarksButtonEnabled`、`setDownloadButtonEnabled`、`setOpenInBrowserButtonState` |
| 配色 | `setColorScheme`、`setDefaultColorSchemeParams` / `setColorSchemeParams`（ツールバー・ナビゲーションバー・区切り線・下部ツールバーの色、ダーク時のツールバー色） |
| メニュー・追加 UI | `addMenuItem`、`setSecondaryToolbarViews`、`setSecondaryToolbarSwipeUpGesture`、`addCustomContentAction`（リンク長押しメニュー）、`setStartAnimations` / `setExitAnimations` |
| Partial Custom Tab | `setInitialActivityHeightPx`（高さの変更可否）、`setToolbarCornerRadiusDp`、`setBackgroundInteractionEnabled`、`setInitialActivityWidthPx`、`setActivitySideSheet*`（ブレークポイント・位置・装飾・角丸・最大化） |
| 挙動 | `setEphemeralBrowsingEnabled`、`setShareIdentityEnabled`、`setInstantAppsEnabled`、`setSendToExternalDefaultHandlerEnabled`、`setInitialNavigationAllowedToLeaveBrowser`、`setTranslateLocale`、`setNetwork`、セッションの有無 |

非推奨の API（`setToolbarColor`、`addDefaultShareMenuItem`、`enableUrlBarHiding`、`addToolbarItem` など）と、ライブラリ内部向けの `setPendingSession` は対象外です。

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

- **ブラウザに問い合わせた結果**：`CustomTabsClient.isEphemeralBrowsingSupported` / `isSetNetworkSupported` / `isAuthTabSupported` と、`CustomTabsService` の intent-filter に宣言されたカテゴリ（配色・ナビゲーションバーの色・Trusted Web Activity・Web Share Target）を調べます。宣言は目安で、Firefox は何も宣言していなくても配色の指定が反映されます。
- **このサンプルで確かめた結果**：問い合わせでは分からない機能について、[ブラウザごとの確認結果](browsers/README.md)を表示します。派生版（Chrome Beta や Firefox Nightly など）には安定版の結果を当てはめ、その旨を表示します。確かめていないブラウザは「未確認」になります。各行の「試す」で、その機能だけを設定して開けます。

## イベントログ

メイン画面の下部に、次のものを新しい順に表示します。

- ブラウザとの接続状態と `mayLaunchUrl` の結果
- `CustomTabsCallback.onNavigationEvent` で届くイベント（`TAB_SHOWN` / `NAVIGATION_STARTED` / `NAVIGATION_FINISHED` / `TAB_HIDDEN` など）
- アクションボタン、メニュー項目、下部ツールバー、上スワイプ、リンク長押しメニューの操作（アクションボタンと下部ツールバーの「URL をコピー」は、表示中の URL をクリップボードにもコピーする）
