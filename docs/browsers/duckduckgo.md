# DuckDuckGo での確認結果

[一覧に戻る](README.md)

Pixel 10a の DuckDuckGo で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映される |
| タイトル・閉じるアイコン | 変わらない |
| `setCloseButtonPosition(END)` | 閉じるボタンは左端のまま |
| `setActionButton` / `addMenuItem` | どちらも出ない |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in DuckDuckGo」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われない |
| `setSecondaryToolbarViews` | 表示されない |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が出ない |
| 下部シート・サイドシート | 横向きでも Partial にならず全画面で開く |
| `setEphemeralBrowsingEnabled(true)` | 通常どおり開き、スクリーンショットも禁止されない |
