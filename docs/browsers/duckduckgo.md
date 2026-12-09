# DuckDuckGo での確認結果

[一覧に戻る](README.md)

Pixel 10a の DuckDuckGo で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映される |
| タイトル・閉じるアイコン | 変わらない |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | 閉じるボタンは左端のまま |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) / [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | どちらも出ない |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | メニューの「Open in DuckDuckGo」は残る |
| [`setColorScheme(DARK)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorScheme(int)) + [`setColorSchemeParams`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setColorSchemeParams(int,androidx.browser.customtabs.CustomTabColorSchemeParams)) | ダーク用のツールバー色が使われない |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | 表示されない |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向きでも Partial にならず全画面で開く |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | 通常どおり開き、スクリーンショットも禁止されない |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（カスタムスキームで戻る） | ページを読み込まず、クエリのカスタムスキームの値（`com.example.customtabs`）をホスト名として開こうとする |
| [`AuthTabIntent`](https://developer.android.com/reference/androidx/browser/auth/AuthTabIntent)（https で戻る） | 通常の Custom Tab で開き、リダイレクト先のページをそのまま表示する |

Auth Tab の 2 行は Pixel 10a（Android API 37）で確認しました。
