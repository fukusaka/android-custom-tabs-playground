# Edge での確認結果

[一覧に戻る](README.md)

Pixel 10a（Android API 37）の Edge で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映されない |
| タイトル | 反映される |
| 閉じるアイコンの差し替え | 反映されない |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に移る |
| `setActionButton` | 出ない |
| `addMenuItem` | 表示され、押すと PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | ブックマーク（☆）もダウンロード（↓）も残る |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Chrome ブラウザーで開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ツールバー色そのものが反映されないため、見た目に出ない |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が追加される |
| 下部シート | 下部シートで開く |
| サイドシート | 横向きでサイドシートになる（縦向きでは下部シート） |
| `setEphemeralBrowsingEnabled(true)` | スクリーンショットが禁止される |
| `CustomTabsCallback.onNavigationEvent` | 届く |

## 最小化ボタン

Chrome と同じく、閉じるボタンの右に最小化ボタンが表示されます。アプリから消す API はありません。
