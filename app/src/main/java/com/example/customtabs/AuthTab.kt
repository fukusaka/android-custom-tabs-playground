package com.example.customtabs

import android.content.ActivityNotFoundException
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.browser.auth.AuthTabIntent
import androidx.core.net.toUri

enum class AuthRedirect(val label: String) {
    CUSTOM_SCHEME("カスタムスキーム"),
    HTTPS("https"),
}

object AuthTab {
    const val SCHEME = "com.example.customtabs"

    // このホストには assetlinks.json を置いていないため、所有の確認に失敗する
    private const val HTTPS_HOST = "fukusaka.github.io"
    private const val HTTPS_PATH = "/android-custom-tabs-playground/auth/callback.html"

    fun launch(launcher: ActivityResultLauncher<Intent>, redirect: AuthRedirect, browserPackage: String?) {
        val intent = AuthTabIntent.Builder().build()
        browserPackage?.let { intent.intent.setPackage(it) }
        val redirectUri = when (redirect) {
            AuthRedirect.CUSTOM_SCHEME -> "$SCHEME://callback"
            AuthRedirect.HTTPS -> "https://$HTTPS_HOST$HTTPS_PATH"
        }
        val page = Docs.AUTH_PAGE.toUri().buildUpon().appendQueryParameter("redirect_uri", redirectUri).build()
        try {
            when (redirect) {
                AuthRedirect.CUSTOM_SCHEME -> intent.launch(launcher, page, SCHEME)
                AuthRedirect.HTTPS -> intent.launch(launcher, page, HTTPS_HOST, HTTPS_PATH)
            }
        } catch (e: ActivityNotFoundException) {
            EventLog.add("Auth Tab を開けるアプリがありません")
        }
    }

    fun describe(result: AuthTabIntent.AuthResult): String {
        val code = when (result.resultCode) {
            AuthTabIntent.RESULT_OK -> "RESULT_OK"
            AuthTabIntent.RESULT_CANCELED -> "RESULT_CANCELED"
            AuthTabIntent.RESULT_VERIFICATION_FAILED -> "RESULT_VERIFICATION_FAILED"
            AuthTabIntent.RESULT_VERIFICATION_TIMED_OUT -> "RESULT_VERIFICATION_TIMED_OUT"
            else -> "RESULT_UNKNOWN_CODE"
        }
        return "Auth Tab の結果: $code ${result.resultUri ?: ""}".trimEnd()
    }
}
