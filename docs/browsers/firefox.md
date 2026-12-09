# Firefox での確認結果

[一覧に戻る](README.md)

API 37 のエミュレータに Firefox 161.0.1 を入れ、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色・タイトル・閉じるアイコン | 反映される |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | 閉じるボタンは左端のまま |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) / [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | 表示され、押すと URL 付きで PendingIntent が届く。メニュー項目はメニュー最下部に並ぶ |
| [`setBookmarksButtonEnabled(false)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean)) | メニューの「Bookmark page」は残る |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | メニューの「Open in Firefox」は残る |
| [`setColorScheme(DARK)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int)) + [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams)) | ダーク用のツールバー色が使われる |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | 表示されない |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート | Partial にならず全画面で開く |
| サイドシート | 横向き（約 914dp）でもサイドシートにならず全画面で開く |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | 通常どおり開き、スクリーンショットも禁止されない |
| [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) | 届かない（接続とセッション作成はできる） |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（カスタムスキームで戻る） | 通常の Custom Tab で開き、アプリの intent-filter で戻る。Auth Tab の結果は `RESULT_CANCELED` |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（https で戻る） | 通常の Custom Tab で開き、リダイレクト先のページをそのまま表示する |

Auth Tab の 2 行は Pixel 10a（Android API 37）で確認しました。
