# Firefox Focus での確認結果

[一覧に戻る](README.md)

Pixel 10a の Firefox Focus で、プリセットごとに確認した結果です。端末は開発者オプションの「アクティビティを保持しない」が ON の状態です。

| 機能 | 結果 |
|---|---|
| ツールバー色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | 閉じるボタンは左端のまま |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) / [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | 表示され、押すと URL 付きで PendingIntent が届く。メニュー項目はメニュー最下部に並ぶ |
| [`setBookmarksButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean)) / [`setDownloadButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDownloadButtonEnabled(boolean)) | Focus のメニューにはもともとブックマーク・ダウンロードがない |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | メニューの「Firefox Focus で開く」は残る |
| [`setColorScheme(DARK)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int)) + [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams)) | ダーク用のツールバー色が使われる |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | 表示されない |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向き（約 914dp）でも Partial にならず全画面で開く |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | 通常どおり開き、スクリーンショットも禁止されない（Focus はもともと履歴を残さない） |
| [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) | 未確認（「アクティビティを保持しない」によって Custom Tab を開いた時点で ViewModel ごと接続が切れるため） |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（カスタムスキームで戻る） | 通常の Custom Tab で開き、アプリの intent-filter で戻る。Auth Tab の結果は `RESULT_CANCELED`。アプリで開くかの確認が出る |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（https で戻る） | 通常の Custom Tab で開き、リダイレクト先のページをそのまま表示する |

Auth Tab の 2 行は Pixel 10a（Android API 37）で確認しました。
