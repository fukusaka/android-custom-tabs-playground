# Chrome での確認結果

[一覧に戻る](README.md)

API 37 のエミュレータ上の Chrome で確認した結果です。ブラウザやバージョンが違うと結果も変わることがあります。

| 機能 | 結果 |
|---|---|
| 配色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | 閉じるボタンが右端に、メニューボタンが左端に移る |
| [`setCloseButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonEnabled(boolean)) | 閉じるボタンが消える |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) / [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | 表示され、押すと URL 付きで PendingIntent が届く |
| [`setBookmarksButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean)) / [`setDownloadButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDownloadButtonEnabled(boolean)) | メニュー上段のブックマーク・ダウンロードアイコンが消える |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | メニューの「Open in Chrome browser」は残る |
| [`setColorScheme(DARK)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int)) + [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams)) | ダーク用の配色が使われる（ページ本体の配色はサイト次第） |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | 表示され、押した View の ID が届く |
| [`setSecondaryToolbarColor`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabColorSchemeParams.Builder#setSecondaryToolbarColor(int)) | 反映されない（背景が白のまま） |
| [`setSecondaryToolbarSwipeUpGesture`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarSwipeUpGesture(android.app.PendingIntent)) | 下部ツールバーを上にスワイプすると PendingIntent が届く（URL などは付かない） |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | リンク長押しメニューに項目が追加され、押すとリンクのテキストと URL が届く |
| 下部シート + [`setBackgroundInteractionEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBackgroundInteractionEnabled(boolean)) | シートを開いたまま裏のアプリを操作できる |
| セッションなしで下部シートを指定 | Partial にならず全画面で開く |
| サイドシート | 縦向きのスマートフォンでは、ブレークポイントを 320dp に下げても下部シートになる。横向き（約 914dp）ではサイドシートになる |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | シークレット相当で開き、スクリーンショットが禁止される（真っ黒に写る） |
| [`setShareIdentityEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setShareIdentityEnabled(boolean)) / [`setInstantAppsEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInstantAppsEnabled(boolean)) / [`setSendToExternalDefaultHandlerEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSendToExternalDefaultHandlerEnabled(boolean)) / [`setInitialNavigationAllowedToLeaveBrowser`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setInitialNavigationAllowedToLeaveBrowser(boolean)) / [`setTranslateLocale`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setTranslateLocale(java.util.Locale)) / [`setNetwork`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setNetwork(android.net.Network)) | 指定しても問題なく開くが、見た目での違いは確認できていない |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（カスタムスキームで戻る） | Auth Tab で開き、`RESULT_OK` とリダイレクト先の URL が返る |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（https で戻る） | 戻り先のホストに `assetlinks.json` を置くと `RESULT_OK` と戻り先の URL が返る。置いていないと `RESULT_VERIFICATION_FAILED` が返る |

## 最小化ボタン

Custom Tab のツールバーで、閉じるボタンの右に最小化ボタン（∨、「タブを最小化」）が表示されます。押すとタブが PiP（小窓）になります。

- アプリから消す API はありません。androidx.browser 1.10.0 にも、Chrome が読む Intent extra にも、最小化に関するものは見当たりませんでした。
- 下部シート・サイドシートで開いたときは表示されません。

Auth Tab の 2 行は Pixel 10a（Android API 37）で確認しました。https で戻って `RESULT_OK` になることは、Chrome 149（Pixel 8a エミュレーター、Android API 35）で `assetlinks.json` を置いた Cloudflare Pages を使って確認しました。
