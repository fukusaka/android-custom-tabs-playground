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

[`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent) を使って、ログイン役のページ（[`web/auth/index.html`](../web/auth/index.html)）を開きます。メイン画面の「Auth Tab で開く」は既定の設定で開き、「Auth Tab の設定を選んで開く」では次の項目を選べます。

- **戻り先**：カスタムスキーム（`com.example.customtabs://callback`）か、https（`<authBaseUrl>/auth/callback`）
- **閉じるアイコン**：[`setCloseButtonIcon`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent.Builder#setCloseButtonIcon(android.graphics.Bitmap))
- **配色**：[`setColorScheme`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent.Builder#setColorScheme(int))、[`AuthTabColorSchemeParams`](https://developer.android.com/reference/androidx/browser/auth/AuthTabColorSchemeParams) のツールバー色・ナビゲーションバー色・区切り線色（ダーク時のツールバー色も別に指定できる）
- **履歴を残さない**：[`setEphemeralBrowsingEnabled`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent.Builder#setEphemeralBrowsingEnabled(boolean))
- **セッション**：[`CustomTabsClient.newAuthTabSession`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#newAuthTabSession(androidx.browser.auth.AuthTabCallback,java.util.concurrent.Executor)) で作ったセッションを [`setSession`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent.Builder#setSession(androidx.browser.auth.AuthTabSession)) で渡し、[`AuthTabCallback`](https://developer.android.com/reference/androidx/browser/auth/AuthTabCallback) に届くナビゲーションイベントをイベントログに出す。セッションは Auth Tab に対応しているブラウザに接続したときだけ作る

### どう戻ったかの確かめ方

Auth Tab のボタンのすぐ下と、Auth Tab の設定画面に、直近の試行をまとめたカードが出ます。

| 項目 | 内容 |
|---|---|
| まとめ | 戻り方を一言で（例：「Auth Tab がリダイレクトを捕まえ、結果としてアプリに返した」「リダイレクトせずに閉じた」） |
| ブラウザ | 開いたブラウザと、[`isAuthTabSupported`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#isAuthTabSupported(android.content.Context,java.lang.String)) の結果（対応なら Auth Tab、非対応なら通常の Custom Tab で開く） |
| 戻り先 | カスタムスキームか https か、と実際の URL |
| 戻り方 | Auth Tab が結果として返した（[`registerActivityResultLauncher`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent#registerActivityResultLauncher(androidx.activity.result.ActivityResultCaller,androidx.activity.result.ActivityResultCallback)) のコールバック）か、アプリの intent-filter（`AuthRedirectActivity`）で受けたか |
| 結果コード | `RESULT_OK` / `RESULT_CANCELED` / `RESULT_VERIFICATION_FAILED` / `RESULT_VERIFICATION_TIMED_OUT` |
| 戻った URL・state の照合 | 戻ってきた URL と、送った `state` との照合結果 |

非対応のブラウザでは、intent-filter でリダイレクトを受けたあと、Custom Tab が閉じて `RESULT_CANCELED` が届きます。このときも戻り方は「intent-filter で受けた」のままにし、結果コードだけを更新します。

### ログイン役のページと結果の確かめ方

アプリは開くたびにランダムな `state` を作り、`redirect_uri` と一緒にページへ渡します。ページには 3 つのボタンがあります。

- **ログインする**：`code` と、受け取った `state` を付けて戻る
- **拒否する**：`error=access_denied` と `state` を付けて戻る
- **state を書き換えて戻る**：`state` を別の値にして戻る

アプリは戻ってきた URL の `state` を送った値と照らし合わせ、一致したときだけ `code` や `error` を受け付けます。照合の結果は Auth Tab の結果コードと一緒にイベントログに出ます。送った `state` はプロセス内に持っているだけなので、途中でプロセスが終わると照合できません。

Auth Tab に対応していないブラウザは、通常の Custom Tab として開きます。そのため、カスタムスキームへのリダイレクトは `AuthRedirectActivity` の intent-filter で受け、同じように照合してから Custom Tab を閉じてアプリに戻ります。

### ページの配信

`web/` を配信した場所を `gradle.properties` の `authBaseUrl` に書きます（末尾の `/` は付けない）。手元だけで試すときは、ビルド時に上書きできます。

```bash
./gradlew :app:installDebug -PauthBaseUrl=http://localhost:8765
```

```bash
adb reverse tcp:8765 tcp:8765 && python3 -m http.server 8765 --directory web
```

https で戻る場合は、Auth Tab が戻り先のホストの `/.well-known/assetlinks.json` でアプリの所有を確かめます。[`web/.well-known/assetlinks.json`](../web/.well-known/assetlinks.json) には、共有の debug 鍵の SHA-256 を書いてあります。鍵はリポジトリに置いていません。持っている人は、`local.properties` にパスを書くと、debug ビルドがその鍵で署名されます。

```properties
sharedDebugKeystore=/Users/<you>/.android/custom-tabs-playground-debug.keystore
# パスワードと別名を変えたときだけ書く（既定は android / androiddebugkey / android）
# sharedDebugKeystorePassword=
# sharedDebugKeyAlias=
# sharedDebugKeyPassword=
```

書いていなければ、マシンごとの `~/.android/debug.keystore` で署名します。この場合、https で戻ると `RESULT_VERIFICATION_FAILED` になります。鍵を持っていない人は、次の「インストールページ」から共有の鍵で署名した APK を入れてください。

署名の違うビルドが端末に入っていると上書きインストールできないため、一度アンインストールしてから入れ直してください。

所有の確認には、`web/` をルートとして https で配信する必要があります。ローカルサーバーでは確かめられません。`authBaseUrl` の既定値は、`web/` を配信している Cloudflare Pages（`https://android-custom-tabs-playground.pages.dev`）です。Cloudflare Pages は `.html` を付けた URL を付けない URL へ転送するため、https の戻り先は `/auth/callback` にしています。

### インストールページ

[`https://android-custom-tabs-playground.pages.dev/install/`](https://android-custom-tabs-playground.pages.dev/install/) から、共有の debug 鍵で署名した APK をダウンロードできます。PC で開くとページの URL の QR コードが出るので、Android 端末のカメラで読むとそのままページを開けます。ページにはビルドしたコミットと署名の SHA-256 も出ます。

### 配信のしかた

`web/` を変えたときや APK を更新するときは、[`scripts/deploy-web.sh`](../scripts/deploy-web.sh) で配信します。

```bash
scripts/deploy-web.sh
```

スクリプトは次の順に進みます。共有の鍵（`sharedDebugKeystore`）がない場合と、APK の署名が `assetlinks.json` と一致しない場合は、配信せずに止まります。

1. debug ビルドを作る
2. APK の署名が `assetlinks.json` の指紋と一致するか確かめる
3. `web/` を `build/site/` にコピーし、APK・QR コード（`qrencode` で作る）・ビルド情報を `install/` に足す
4. [wrangler](https://developers.cloudflare.com/workers/wrangler/)（Cloudflare の CLI）で `build/site/` を Cloudflare Pages に配信する

`web/` だけを wrangler で直接配信すると、`install/` の APK と QR コードが消えるので、必ずスクリプトを使ってください。初回は `npx wrangler login` で Cloudflare にログインします。

## ドキュメント

メイン画面の「ドキュメント」から、README と[ブラウザごとの確認結果](browsers/README.md)を開けます。アプリに同梱せず、GitHub 上の最新版を選んでいるブラウザの Custom Tab で開きます。

## イベントログ

メイン画面の下部に、次のものを新しい順に表示します。

- ブラウザとの接続状態と [`mayLaunchUrl`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsSession#mayLaunchUrl(android.net.Uri,android.os.Bundle,java.util.List%3Candroid.os.Bundle%3E)) の結果
- [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) で届くイベント（[`TAB_SHOWN`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#TAB_SHOWN) / [`NAVIGATION_STARTED`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#NAVIGATION_STARTED) / [`NAVIGATION_FINISHED`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#NAVIGATION_FINISHED) / [`TAB_HIDDEN`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#TAB_HIDDEN) など）
- アクションボタン、メニュー項目、下部ツールバー、上スワイプ、リンク長押しメニューの操作（アクションボタンと下部ツールバーの「URL をコピー」は、表示中の URL をクリップボードにもコピーする）
