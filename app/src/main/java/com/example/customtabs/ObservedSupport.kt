package com.example.customtabs

enum class Outcome(val label: String) {
    WORKS("対応"),
    PARTIAL("一部"),
    IGNORED("非対応"),
    NOT_APPLICABLE("該当なし"),
    UNTESTED("未確認"),
}

data class Observation(val outcome: Outcome, val note: String = "")

/** [testedOn] は実際に確かめたブラウザ。派生版を選んだときは安定版になる。[docPage] は docs/browsers/ のファイル名。 */
data class ObservedResults(
    val testedOn: Browser,
    val docPage: String,
    val observations: Map<Feature, Observation>,
)

sealed interface Trial {
    data class Tab(val options: CustomTabOptions) : Trial
    data class Auth(val redirect: AuthRedirect) : Trial
}

/** 問い合わせ API では分からない機能。[trial] はその機能を試すための開き方。 */
enum class Feature(val label: String, val trial: Trial) {
    TOOLBAR("ツールバー色・タイトル・閉じるアイコン", Preset.CUSTOMIZED.options),
    CLOSE_BUTTON_END("閉じるボタンを右端に置く", CustomTabOptions(closeButtonPosition = CloseButtonPosition.END)),
    ACTION_AND_MENU("アクションボタン・メニュー項目", CustomTabOptions(actionButton = true, menuItem = true)),
    HIDE_BOOKMARK_DOWNLOAD(
        "ブックマーク・ダウンロードを隠す",
        CustomTabOptions(bookmarksButton = Toggle.OFF, downloadButton = Toggle.OFF),
    ),
    OPEN_IN_BROWSER_OFF(
        "「ブラウザで開く」を隠す",
        CustomTabOptions(openInBrowserState = OpenInBrowserState.OFF),
    ),
    DARK_SCHEME("ダーク配色", Preset.DARK.options),
    SECONDARY_TOOLBAR("下部ツールバー・上スワイプ", Preset.SECONDARY_TOOLBAR.options),
    CONTENT_ACTION("リンク長押しメニュー", CustomTabOptions(contentAction = true)),
    BOTTOM_SHEET("下部シート", Preset.BOTTOM_SHEET.options),
    SIDE_SHEET("サイドシート", Preset.SIDE_SHEET.options),
    EPHEMERAL("履歴を残さない（スクリーンショット禁止）", Preset.EPHEMERAL.options),
    NAVIGATION_EVENT("ページ遷移の通知（onNavigationEvent）", Preset.SIMPLE.options),
    AUTH_TAB_SCHEME("Auth Tab（カスタムスキームで戻る）", Trial.Auth(AuthRedirect.CUSTOM_SCHEME)),
    AUTH_TAB_HTTPS("Auth Tab（https で戻る）", Trial.Auth(AuthRedirect.HTTPS)),
    ;

    constructor(label: String, options: CustomTabOptions) : this(label, Trial.Tab(options))
}

/** このサンプルで実際に開いて確かめた結果。docs/browsers/ の確認結果と同じ内容。 */
object ObservedSupport {

    fun of(packageName: String?): ObservedResults? = results.firstOrNull { packageName in it.packages }?.results

    private const val AUTH_FALLBACK = "通常の Custom Tab で開き、アプリの intent-filter で戻る"
    private val AUTH_HTTPS_UNVERIFIED =
        Observation(Outcome.UNTESTED, "assetlinks.json を置いていないため、RESULT_VERIFICATION_FAILED になるところまで確認")
    private val AUTH_HTTPS_NOT_CAPTURED =
        Observation(Outcome.IGNORED, "通常の Custom Tab で開き、リダイレクト先のページをそのまま表示する")

    private val CHROME = mapOf(
        Feature.TOOLBAR to Observation(Outcome.WORKS),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.WORKS),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.WORKS),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "メニューに残る"),
        Feature.DARK_SCHEME to Observation(Outcome.WORKS),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.WORKS, "背景色は RemoteViews 側で塗る必要がある"),
        Feature.CONTENT_ACTION to Observation(Outcome.WORKS),
        Feature.BOTTOM_SHEET to Observation(Outcome.WORKS, "セッションが必要"),
        Feature.SIDE_SHEET to Observation(Outcome.WORKS, "横向きのみ。縦向きでは下部シートになる"),
        Feature.EPHEMERAL to Observation(Outcome.WORKS),
        Feature.NAVIGATION_EVENT to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_HTTPS to Observation(Outcome.WORKS, "戻り先のホストに assetlinks.json を置くと RESULT_OK が返る"),
    )

    private val FIREFOX = mapOf(
        Feature.TOOLBAR to Observation(Outcome.WORKS),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.IGNORED, "左端のまま"),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.IGNORED, "「Bookmark page」が残る"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Open in Firefox」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.WORKS),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.IGNORED, "表示されない"),
        Feature.CONTENT_ACTION to Observation(Outcome.IGNORED, "メニューに出ない"),
        Feature.BOTTOM_SHEET to Observation(Outcome.IGNORED, "全画面で開く"),
        Feature.SIDE_SHEET to Observation(Outcome.IGNORED, "横向きでも全画面で開く"),
        Feature.EPHEMERAL to Observation(Outcome.IGNORED, "スクリーンショットを撮れる"),
        Feature.NAVIGATION_EVENT to Observation(Outcome.IGNORED, "届かない"),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.IGNORED, AUTH_FALLBACK),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_NOT_CAPTURED,
    )

    private val FOCUS = mapOf(
        Feature.TOOLBAR to Observation(Outcome.WORKS),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.IGNORED, "左端のまま"),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.NOT_APPLICABLE, "メニューにもともとない"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Firefox Focus で開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.WORKS),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.IGNORED, "表示されない"),
        Feature.CONTENT_ACTION to Observation(Outcome.IGNORED, "メニューに出ない"),
        Feature.BOTTOM_SHEET to Observation(Outcome.IGNORED, "全画面で開く"),
        Feature.SIDE_SHEET to Observation(Outcome.IGNORED, "横向きでも全画面で開く"),
        Feature.EPHEMERAL to Observation(Outcome.IGNORED, "スクリーンショットを撮れる。もともと履歴は残らない"),
        Feature.NAVIGATION_EVENT to Observation(Outcome.UNTESTED),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.IGNORED, "$AUTH_FALLBACK。アプリで開くかの確認が出る"),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_NOT_CAPTURED,
    )

    private val DUCKDUCKGO = mapOf(
        Feature.TOOLBAR to Observation(Outcome.PARTIAL, "ツールバー色だけ反映。タイトルと閉じるアイコンは変わらない"),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.IGNORED, "左端のまま"),
        Feature.ACTION_AND_MENU to Observation(Outcome.IGNORED, "どちらも出ない"),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.NOT_APPLICABLE, "メニューにもともとない"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Open in DuckDuckGo」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.IGNORED, "ダーク用のツールバー色が使われない"),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.IGNORED, "表示されない"),
        Feature.CONTENT_ACTION to Observation(Outcome.IGNORED, "メニューに出ない"),
        Feature.BOTTOM_SHEET to Observation(Outcome.IGNORED, "全画面で開く"),
        Feature.SIDE_SHEET to Observation(Outcome.IGNORED, "横向きでも全画面で開く"),
        Feature.EPHEMERAL to Observation(Outcome.IGNORED, "スクリーンショットを撮れる"),
        Feature.NAVIGATION_EVENT to Observation(Outcome.UNTESTED),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.IGNORED, "クエリにカスタムスキームの URL を含むページを開けない"),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_NOT_CAPTURED,
    )

    private val EDGE = mapOf(
        Feature.TOOLBAR to Observation(Outcome.PARTIAL, "タイトルだけ反映。ツールバー色と閉じるアイコンは変わらない"),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.WORKS),
        Feature.ACTION_AND_MENU to Observation(Outcome.PARTIAL, "メニュー項目は出るが、アクションボタンは出ない"),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.IGNORED, "ブックマークもダウンロードも残る"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Chrome ブラウザーで開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.IGNORED, "ツールバー色そのものが反映されない"),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.WORKS),
        Feature.CONTENT_ACTION to Observation(Outcome.WORKS),
        Feature.BOTTOM_SHEET to Observation(Outcome.WORKS),
        Feature.SIDE_SHEET to Observation(Outcome.WORKS, "横向きのみ"),
        Feature.EPHEMERAL to Observation(Outcome.WORKS),
        Feature.NAVIGATION_EVENT to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_UNVERIFIED,
    )

    private val BRAVE = mapOf(
        Feature.TOOLBAR to Observation(Outcome.WORKS),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.WORKS),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.PARTIAL, "ブックマークは消えるが、ダウンロードは残る"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Chrome ブラウザで開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.WORKS),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.WORKS),
        Feature.CONTENT_ACTION to Observation(Outcome.WORKS),
        Feature.BOTTOM_SHEET to Observation(Outcome.WORKS),
        Feature.SIDE_SHEET to Observation(Outcome.WORKS, "横向きのみ"),
        Feature.EPHEMERAL to Observation(Outcome.WORKS),
        Feature.NAVIGATION_EVENT to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_UNVERIFIED,
    )

    private val VIVALDI = mapOf(
        Feature.TOOLBAR to Observation(Outcome.WORKS),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.WORKS),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.PARTIAL, "ブックマークは消えるが、ダウンロードは残る"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Vivaldi で開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.WORKS),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.WORKS),
        Feature.CONTENT_ACTION to Observation(Outcome.WORKS),
        Feature.BOTTOM_SHEET to Observation(Outcome.WORKS),
        Feature.SIDE_SHEET to Observation(Outcome.WORKS, "横向きのみ"),
        Feature.EPHEMERAL to Observation(Outcome.WORKS),
        Feature.NAVIGATION_EVENT to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_UNVERIFIED,
    )

    private val SAMSUNG = mapOf(
        Feature.TOOLBAR to Observation(Outcome.PARTIAL, "タイトルと閉じるアイコンは反映。ツールバー色は変わらない"),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.WORKS),
        Feature.ACTION_AND_MENU to Observation(Outcome.WORKS),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.IGNORED, "「ブックマークに追加」が残る"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「Samsungブラウザで開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.IGNORED, "ツールバー色そのものが反映されない"),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.WORKS),
        Feature.CONTENT_ACTION to Observation(Outcome.IGNORED, "メニューに出ない"),
        Feature.BOTTOM_SHEET to Observation(Outcome.WORKS),
        Feature.SIDE_SHEET to Observation(Outcome.WORKS, "横向きのみ"),
        Feature.EPHEMERAL to Observation(Outcome.IGNORED, "スクリーンショットを撮れる"),
        Feature.NAVIGATION_EVENT to Observation(Outcome.WORKS),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.IGNORED, AUTH_FALLBACK),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_NOT_CAPTURED,
    )

    private val YAHOO = mapOf(
        Feature.TOOLBAR to Observation(Outcome.PARTIAL, "ツールバー色とタイトルは反映。閉じるアイコンは変わらない"),
        Feature.CLOSE_BUTTON_END to Observation(Outcome.IGNORED, "左端のまま"),
        Feature.ACTION_AND_MENU to Observation(Outcome.IGNORED, "どちらも出ない"),
        Feature.HIDE_BOOKMARK_DOWNLOAD to Observation(Outcome.NOT_APPLICABLE, "メニューにもともとない"),
        Feature.OPEN_IN_BROWSER_OFF to Observation(Outcome.IGNORED, "「ブラウザーで開く」が残る"),
        Feature.DARK_SCHEME to Observation(Outcome.IGNORED, "ダーク用のツールバー色が使われない"),
        Feature.SECONDARY_TOOLBAR to Observation(Outcome.IGNORED, "代わりに Y!ブラウザーの検索バーが出る"),
        Feature.CONTENT_ACTION to Observation(Outcome.IGNORED, "メニューに出ない"),
        Feature.BOTTOM_SHEET to Observation(Outcome.IGNORED, "全画面で開く"),
        Feature.SIDE_SHEET to Observation(Outcome.IGNORED, "横向きでも全画面で開く"),
        Feature.EPHEMERAL to Observation(Outcome.IGNORED, "スクリーンショットを撮れる"),
        Feature.NAVIGATION_EVENT to Observation(Outcome.IGNORED, "届かない"),
        Feature.AUTH_TAB_SCHEME to Observation(Outcome.IGNORED, AUTH_FALLBACK),
        Feature.AUTH_TAB_HTTPS to AUTH_HTTPS_NOT_CAPTURED,
    )

    private class Family(val packages: Set<String>, val results: ObservedResults)

    // 派生版は安定版と同じエンジン・UI のため、安定版で確かめた結果を当てはめる
    private val results = listOf(
        Family(
            setOf("com.android.chrome", "com.chrome.beta", "com.chrome.dev", "com.chrome.canary"),
            ObservedResults(Browser("com.android.chrome", "Chrome"), "chrome.md", CHROME),
        ),
        Family(
            setOf("org.mozilla.firefox", "org.mozilla.firefox_beta", "org.mozilla.fenix"),
            ObservedResults(Browser("org.mozilla.firefox", "Firefox"), "firefox.md", FIREFOX),
        ),
        Family(
            setOf("org.mozilla.focus", "org.mozilla.focus.beta", "org.mozilla.focus.nightly", "org.mozilla.klar"),
            ObservedResults(Browser("org.mozilla.focus", "Firefox Focus"), "firefox-focus.md", FOCUS),
        ),
        Family(
            setOf("com.duckduckgo.mobile.android"),
            ObservedResults(Browser("com.duckduckgo.mobile.android", "DuckDuckGo"), "duckduckgo.md", DUCKDUCKGO),
        ),
        Family(
            setOf("com.microsoft.emmx", "com.microsoft.emmx.beta"),
            ObservedResults(Browser("com.microsoft.emmx", "Edge"), "edge.md", EDGE),
        ),
        Family(
            setOf("com.brave.browser", "com.brave.browser_beta", "com.brave.browser_nightly"),
            ObservedResults(Browser("com.brave.browser", "Brave"), "brave.md", BRAVE),
        ),
        Family(
            setOf("com.vivaldi.browser"),
            ObservedResults(Browser("com.vivaldi.browser", "Vivaldi"), "vivaldi.md", VIVALDI),
        ),
        Family(
            setOf("com.sec.android.app.sbrowser", "com.sec.android.app.sbrowser.beta"),
            ObservedResults(Browser("com.sec.android.app.sbrowser", "Samsung Internet"), "samsung-internet.md", SAMSUNG),
        ),
        Family(
            setOf("jp.co.yahoo.android.ybrowser"),
            ObservedResults(Browser("jp.co.yahoo.android.ybrowser", "Y!ブラウザー"), "yahoo-browser.md", YAHOO),
        ),
    )
}
