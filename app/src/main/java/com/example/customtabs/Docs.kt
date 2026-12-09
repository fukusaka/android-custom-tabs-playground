package com.example.customtabs

// アプリに Markdown を同梱すると更新のたびにビルドが要るため、GitHub 上の最新版を開く
object Docs {
    private const val BASE = "https://github.com/fukusaka/android-custom-tabs-playground/blob/main"

    const val README = "$BASE/README.md"
    const val BROWSERS = "$BASE/docs/browsers/README.md"

    const val AUTH_PAGE = "https://fukusaka.github.io/android-custom-tabs-playground/auth/"

    fun browser(page: String) = "$BASE/docs/browsers/$page"
}
