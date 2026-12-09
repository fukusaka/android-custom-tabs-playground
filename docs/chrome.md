# Chrome での確認結果

[一覧に戻る](README.md)

API 37 のエミュレータ上の Chrome で確認した結果です。ブラウザやバージョンが違うと結果も変わることがあります。

| 機能 | 結果 |
|---|---|
| 配色・タイトル・閉じるアイコン・共有ボタン | 反映される |
| `setCloseButtonPosition(END)` | 閉じるボタンが右端に、メニューボタンが左端に移る |
| `setCloseButtonEnabled(false)` | 閉じるボタンが消える |
| `setActionButton` / `addMenuItem` | 表示され、押すと URL 付きで PendingIntent が届く |
| `setBookmarksButtonEnabled(false)` / `setDownloadButtonEnabled(false)` | メニュー上段のブックマーク・ダウンロードアイコンが消える |
| `setOpenInBrowserButtonState(OFF)` | メニューの「Open in Chrome browser」は残る |
| `setColorScheme(DARK)` + `setColorSchemeParams` | ダーク用の配色が使われる（ページ本体の配色はサイト次第） |
| `setSecondaryToolbarViews` | 表示され、押した View の ID が届く |
| `setSecondaryToolbarColor` | 反映されない（背景が白のまま） |
| `setSecondaryToolbarSwipeUpGesture` | 下部ツールバーを上にスワイプすると PendingIntent が届く（URL などは付かない） |
| `addCustomContentAction`（リンク） | リンク長押しメニューに項目が追加され、押すとリンクのテキストと URL が届く |
| 下部シート + `setBackgroundInteractionEnabled(true)` | シートを開いたまま裏のアプリを操作できる |
| セッションなしで下部シートを指定 | Partial にならず全画面で開く |
| サイドシート | 縦向きのスマートフォンでは、ブレークポイントを 320dp に下げても下部シートになる。横向き（約 914dp）ではサイドシートになる |
| `setEphemeralBrowsingEnabled(true)` | シークレット相当で開き、スクリーンショットが禁止される（真っ黒に写る） |
| `setShareIdentityEnabled` / `setInstantAppsEnabled` / `setSendToExternalDefaultHandlerEnabled` / `setInitialNavigationAllowedToLeaveBrowser` / `setTranslateLocale` / `setNetwork` | 指定しても問題なく開くが、見た目での違いは確認できていない |

## 最小化ボタン

Custom Tab のツールバーで、閉じるボタンの右に最小化ボタン（∨、「タブを最小化」）が表示されます。押すとタブが PiP（小窓）になります。

- アプリから消す API はありません。androidx.browser 1.10.0 にも、Chrome が読む Intent extra にも、最小化に関するものは見当たりませんでした。
- 下部シート・サイドシートで開いたときは表示されません。
