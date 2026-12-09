# ブラウザごとの確認結果

このサンプルで Custom Tabs の各機能を開いて確かめた結果です。ブラウザやバージョンが違うと結果も変わることがあります。

## 一覧

○ 反映される、△ 一部、× 反映されない、－ 該当なし、? 未確認

| 機能 | [Chrome](chrome.md) | [Brave](brave.md) | [Vivaldi](vivaldi.md) | [Edge](edge.md) | [Samsung Internet](samsung-internet.md) | [Firefox](firefox.md) | [Firefox Focus](firefox-focus.md) | [DuckDuckGo](duckduckgo.md) | [Y!ブラウザー](yahoo-browser.md) |
|---|---|---|---|---|---|---|---|---|---|
| ツールバー色・タイトル・閉じるアイコン | ○ | ○ | ○ | △ | △ | ○ | ○ | △ | △ |
| `setCloseButtonPosition(END)` | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| `setActionButton` / `addMenuItem` | ○ | ○ | ○ | △ | ○ | ○ | ○ | × | × |
| `setBookmarksButtonEnabled` / `setDownloadButtonEnabled` | ○ | △ | △ | × | × | × | － | － | － |
| `setOpenInBrowserButtonState(OFF)` | × | × | × | × | × | × | × | × | × |
| ダーク配色 | ○ | ○ | ○ | × | × | ○ | ○ | × | × |
| `setSecondaryToolbarViews` | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| `addCustomContentAction`（リンク） | ○ | ○ | ○ | ○ | × | × | × | × | × |
| 下部シート・サイドシート | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| `setEphemeralBrowsingEnabled(true)` | ○ | ○ | ○ | ○ | × | × | × | × | × |
| `CustomTabsCallback.onNavigationEvent` | ○ | ○ | ○ | ○ | ○ | × | ? | ? | × |

- Chromium ベースの Brave と Vivaldi は、Chrome とほぼ同じ結果です。
- Edge・Samsung Internet はツールバー色を反映しないため、ダーク配色の指定も見た目に出ません。
- Firefox・Firefox Focus は見た目の基本だけ反映し、シート・下部ツールバー・履歴を残さない指定は効きません。
- DuckDuckGo・Y!ブラウザーは、ツールバー色やタイトル以外ほとんど反映しません。
- `setOpenInBrowserButtonState(OFF)` は、確かめたどのブラウザでもメニューの「〜で開く」を消しませんでした。
- 派生版（Chrome Beta / Dev / Canary、Firefox Beta / Nightly など）は確かめていません。アプリの対応状況画面では安定版の結果を当てはめて表示します。

## 宣言している機能

Pixel 10a（Android API 37）に入れたブラウザについて、`CustomTabsService` を持つか（ブラウザ選択に出るか）と、intent-filter に宣言しているカテゴリを調べた結果です。「宣言」は目安で、宣言がなくても動く機能があります（Firefox は何も宣言していませんが、配色の指定は反映されます）。

| ブラウザ | パッケージ名 | 履歴を残さない | ネットワーク指定 | Auth Tab | 配色 | ナビゲーションバー色 | TWA | TWA 全画面 | Web Share Target |
|---|---|---|---|---|---|---|---|---|---|
| Chrome（Beta / Dev / Canary も同じ） | `com.android.chrome` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Edge（Beta も同じ） | `com.microsoft.emmx` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Brave（Beta / Nightly も同じ） | `com.brave.browser` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Vivaldi | `com.vivaldi.browser` | ○ | ○ | ○ | ○ | ○ | ○ | ○ | ○ |
| Samsung Internet（Beta も同じ） | `com.sec.android.app.sbrowser` | － | ○ | － | － | － | ○ | ○ | － |
| DuckDuckGo | `com.duckduckgo.mobile.android` | － | － | － | － | － | － | － | － |
| Y!ブラウザー | `jp.co.yahoo.android.ybrowser` | － | － | － | － | － | － | － | － |
| Firefox（Beta / Nightly も同じ） | `org.mozilla.firefox` | － | － | － | － | － | － | － | － |
| Firefox Focus（Nightly・Klar も同じ） | `org.mozilla.focus` | － | － | － | － | － | － | － | － |

Opera（`com.opera.browser`、Beta・GX・Mini を含む）は `CustomTabsService` を持たないため、Custom Tabs 対応ブラウザとして一覧に出ません。
