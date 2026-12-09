# Samsung Internet での確認結果

[一覧に戻る](README.md)

Pixel 10a（Android API 37）の Samsung Internet で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映されない |
| タイトル | 反映される |
| 閉じるアイコンの差し替え | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に移る |
| `setActionButton` | 表示され、押すと PendingIntent が届く |
| `addMenuItem` | 表示され、押すと PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | メニューの「ブックマークに追加」は残る |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Samsungブラウザで開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ツールバー色そのものが反映されないため、見た目に出ない |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート | 下部シートで開く |
| サイドシート | 横向きでサイドシートになる（縦向きでは下部シート） |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない |
| `CustomTabsCallback.onNavigationEvent` | 届く |
