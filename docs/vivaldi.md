# Vivaldi での確認結果

[一覧に戻る](README.md)

Pixel 10a（Android API 37）の Vivaldi で、プリセットごとに確認した結果です。

| 機能 | 結果 |
|---|---|
| ツールバー色 | 反映される |
| タイトル | 反映される |
| 閉じるアイコンの差し替え | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に移る |
| `setActionButton` | 表示され、押すと PendingIntent が届く |
| `addMenuItem` | 表示され、押すと PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | ブックマーク（☆）は消えるが、ダウンロード（↓）は残る |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Vivaldi で開く」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用のツールバー色が使われる |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が追加される |
| 下部シート | 下部シートで開く |
| サイドシート | 横向きでサイドシートになる（縦向きでは下部シート） |
| `setEphemeralBrowsingEnabled(true)` | スクリーンショットが禁止される |
| `CustomTabsCallback.onNavigationEvent` | 届く |

Chromium ベースで、Chrome とほぼ同じ結果です。違いはブックマーク・ダウンロードの非表示が一部しか効かないことです。
