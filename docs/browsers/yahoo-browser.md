# Y!ブラウザー での確認結果

[一覧に戻る](README.md)

Pixel 10a（Android API 37）の Y!ブラウザー で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映される |
| タイトル | 反映される |
| 閉じるアイコンの差し替え | 変わらない |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` | 出ない |
| `addMenuItem` | 出ない |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | メニューにもともとない |
| `setOpenInBrowserButtonState(OFF)` | メニューの「ブラウザーで開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われない |
| `setSecondaryToolbarViews` | 表示されず、代わりに Y!ブラウザーの検索バーが出る |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート | Partial にならず全画面で開く |
| サイドシート | 横向きでも Partial にならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない |
| `CustomTabsCallback.onNavigationEvent` | 届かない |
