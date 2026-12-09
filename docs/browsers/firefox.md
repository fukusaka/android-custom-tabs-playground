# Firefox での確認結果

[一覧に戻る](README.md)

API 37 のエミュレータに Firefox 161.0.1 を入れ、プリセットごとに確認した結果です。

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
