# ブラウザごとの確認結果

このサンプルで Custom Tabs の各機能を開いて確かめた結果です。ブラウザやバージョンが違うと結果も変わることがあります。

## 一覧

○ 反映される、△ 一部、× 反映されない、－ 該当なし、? 未確認

| 機能 | [Chrome](chrome.md) | [Brave](brave.md) | [Vivaldi](vivaldi.md) | [Edge](edge.md) | [Samsung Internet](samsung-internet.md) | [Firefox](firefox.md) | [Firefox Focus](firefox-focus.md) | [DuckDuckGo](duckduckgo.md) | [Y!ブラウザー](yahoo-browser.md) |
|---|---|---|---|---|---|---|---|---|---|
| ツールバー色・タイトル・閉じるアイコン | ○ | ○ | ○ | △ | △ | ○ | ○ | △ | △ |
| [`setCloseButtonPosition(END)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setCloseButtonPosition(int)) | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| [`setActionButton`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setActionButton(android.graphics.Bitmap,java.lang.String,android.app.PendingIntent)) / [`addMenuItem`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addMenuItem(java.lang.String,android.app.PendingIntent)) | ○ | ○ | ○ | △ | ○ | ○ | ○ | × | × |
| [`setBookmarksButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setBookmarksButtonEnabled(boolean)) / [`setDownloadButtonEnabled`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setDownloadButtonEnabled(boolean)) | ○ | △ | △ | × | × | × | － | － | － |
| [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) | × | × | × | × | × | × | × | × | × |
| ダーク配色 | ○ | ○ | ○ | × | × | ○ | ○ | × | × |
| [`setSecondaryToolbarViews`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setSecondaryToolbarViews(android.widget.RemoteViews,int%5B%5D,android.app.PendingIntent)) | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| [`addCustomContentAction`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#addCustomContentAction(androidx.browser.customtabs.CustomContentAction))（リンク） | ○ | ○ | ○ | ○ | × | × | × | × | × |
| 下部シート・サイドシート | ○ | ○ | ○ | ○ | ○ | × | × | × | × |
| [`setEphemeralBrowsingEnabled(true)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setEphemeralBrowsingEnabled(boolean)) | ○ | ○ | ○ | ○ | × | × | × | × | × |
| [`CustomTabsCallback.onNavigationEvent`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsCallback#onNavigationEvent(int,android.os.Bundle)) | ○ | ○ | ○ | ○ | ○ | × | ? | ? | × |

- Chromium ベースの Brave と Vivaldi は、Chrome とほぼ同じ結果です。
- Edge・Samsung Internet はツールバー色を反映しないため、ダーク配色の指定も見た目に出ません。
- Firefox・Firefox Focus は見た目の基本だけ反映し、シート・下部ツールバー・履歴を残さない指定は効きません。
- DuckDuckGo・Y!ブラウザーは、ツールバー色やタイトル以外ほとんど反映しません。
- [`setOpenInBrowserButtonState(OFF)`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsIntent.Builder#setOpenInBrowserButtonState(int)) は、確かめたどのブラウザでもメニューの「〜で開く」を消しませんでした。
- 派生版（Chrome Beta / Dev / Canary、Firefox Beta / Nightly など）は確かめていません。アプリの対応状況画面では安定版の結果を当てはめて表示します。

## 宣言している機能

Pixel 10a（Android API 37）に入れたブラウザについて、[`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService) を持つか（ブラウザ選択に出るか）と、intent-filter に宣言しているカテゴリを調べた結果です。宣言は目安で、実際の動きとずれることがあります（[宣言と実際の動きがずれる理由](#宣言と実際の動きがずれる理由)）。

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

Opera（`com.opera.browser`、Beta・GX・Mini を含む）は [`CustomTabsService`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsService) を持たないため、Custom Tabs 対応ブラウザとして一覧に出ません。

### 宣言と実際の動きがずれる理由

- **カテゴリは、ブラウザが自分でマニフェストに書き足すものです。** 実装とは結びついていないため、対応していても書かないことも、対応していないのに書くこともできます。
- **カテゴリは Chrome の機能と一緒に作られてきました。** Chrome チームが機能と同時に androidx.browser にカテゴリを足し、Chromium のマニフェストにも宣言を書きます。Edge・Brave・Vivaldi は Chromium のマニフェストを受け継ぐため、すべてを宣言しています。Edge がツールバー色を反映しないのに配色を宣言しているのはこのためです。
- **Firefox は別に作られた実装で、カテゴリを 1 つも宣言していません。** [マニフェスト](https://github.com/mozilla-firefox/firefox/blob/20b94d9178a23d6aca2ba864e2e2f2991b234c3a/mobile/android/fenix/app/src/main/AndroidManifest.xml#L773-L780)のサービス（`org.mozilla.fenix.customtabs.CustomTabsService`）にはアクションしか書かれていませんが、ツールバー色やダーク配色の extra は読んで反映します。Mozilla がわざと書いていないのかは分かりません。

そのため、[`isEphemeralBrowsingSupported`](https://developer.android.com/reference/androidx/browser/customtabs/CustomTabsClient#isEphemeralBrowsingSupported(android.content.Context,java.lang.String)) などの問い合わせは目安にしかなりません。Firefox の配色のように「対応していない」と出ても動くものや、Edge の配色のように「対応している」と出ても反映されないものがあります。実際に動くかは、開いて確かめる必要があります。
