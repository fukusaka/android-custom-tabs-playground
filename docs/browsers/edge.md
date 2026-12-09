# Edge での確認結果

[一覧に戻る](README.md)

Pixel 10a（Android API 37）の Edge で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映されない |
| タイトル | 反映される |
| 閉じるアイコンの差し替え | 反映されない |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | 閉じるボタンが右端に移る |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) | 出ない |
| [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | 表示され、押すと PendingIntent が届く |
| [`setBookmarksButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean)) / [`setDownloadButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDownloadButtonEnabled(boolean)) | ブックマーク（☆）もダウンロード（↓）も残る |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | メニューの「Chrome ブラウザーで開く」は残る |
| [`setColorScheme(DARK)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int)) + [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams)) | ツールバー色そのものが反映されないため、見た目に出ない |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | 表示され、押した View の ID が届く |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | リンク長押しメニューに項目が追加される |
| 下部シート | 下部シートで開く |
| サイドシート | 横向きでサイドシートになる（縦向きでは下部シート） |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | スクリーンショットが禁止される |
| [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) | 届く |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（カスタムスキームで戻る） | Auth Tab で開き、`RESULT_OK` とリダイレクト先の URL が返る |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（https で戻る） | `assetlinks.json` を置いていないため `RESULT_VERIFICATION_FAILED` が返る（所有を確認できたときは未確認） |

## 最小化ボタン

Chrome と同じく、閉じるボタンの右に最小化ボタンが表示されます。アプリから消す API はありません。

Auth Tab の 2 行は Pixel 10a（Android API 37）で確認しました。
