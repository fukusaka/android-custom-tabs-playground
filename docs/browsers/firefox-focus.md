# Firefox Focus での確認結果

[一覧に戻る](README.md)

Pixel 10a の Firefox Focus で、プリセットごとに確認した結果です。端末は開発者オプションの「アクティビティを保持しない」が ON の状態です。

| 機能 | 結果 |
|---|---|
| ツールバー色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く。メニュー項目はメニュー最下部に並ぶ |
| `setBookmarksButtonEnabled` / `setDownloadButtonEnabled` | Focus のメニューにはもともとブックマーク・ダウンロードがない |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Firefox Focus で開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われる |
| `setSecondaryToolbarViews` | 表示されない |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向き（約 914dp）でも Partial にならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない（Focus はもともと履歴を残さない） |
| `CustomTabsCallback.onNavigationEvent` | 未確認（「アクティビティを保持しない」によって Custom Tab を開いた時点で ViewModel ごと接続が切れるため） |
