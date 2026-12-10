package com.example.customtabs

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.util.Base64
import androidx.activity.result.ActivityResultLauncher
import androidx.browser.auth.AuthTabColorSchemeParams
import androidx.browser.auth.AuthTabIntent
import androidx.browser.auth.AuthTabSession
import androidx.browser.customtabs.CustomTabsClient
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import androidx.core.net.toUri
import java.security.SecureRandom

enum class AuthRedirect(override val label: String) : Choice {
    CUSTOM_SCHEME("カスタムスキーム"),
    HTTPS("https"),
}

/** Auth Tab の開き方。UNSET の項目は対応する Builder メソッドを呼ばない。 */
// SavedStateHandle で Bundle に保存するため Serializable にする
data class AuthTabOptions(
    val redirect: AuthRedirect = AuthRedirect.CUSTOM_SCHEME,
    val ephemeral: Toggle = Toggle.UNSET,
    val colorScheme: ColorScheme = ColorScheme.SYSTEM,
    val toolbarColor: ColorChoice = ColorChoice.UNSET,
    val darkToolbarColor: ColorChoice = ColorChoice.UNSET,
    val navigationBarColor: ColorChoice = ColorChoice.UNSET,
    val navigationBarDividerColor: ColorChoice = ColorChoice.UNSET,
    val customCloseIcon: Boolean = false,
    val useSession: Boolean = false,
) : java.io.Serializable

/** アプリに戻ってきた経路。 */
enum class AuthReturn(val label: String) {
    AUTH_TAB("Auth Tab が結果として返した"),
    INTENT_FILTER("アプリの intent-filter（AuthRedirectActivity）で受けた"),
}

/** 直近に開いた Auth Tab と、その戻り方。画面にまとめて出すために持つ。 */
data class AuthAttempt(
    val browserPackage: String?,
    /** null はブラウザを選んでいないため分からない。 */
    val authTabSupported: Boolean?,
    val redirect: AuthRedirect,
    val redirectUri: String,
    val usedSession: Boolean,
    val returnedVia: AuthReturn? = null,
    val resultCode: String? = null,
    val returnedUri: String? = null,
    val stateCheck: String? = null,
) {
    /** 戻り方を一言で。 */
    val summary: String
        get() = when {
            returnedVia == AuthReturn.AUTH_TAB -> "Auth Tab がリダイレクトを捕まえ、結果としてアプリに返した"
            returnedVia == AuthReturn.INTENT_FILTER ->
                "リダイレクトが Auth Tab の結果ではなく、アプリの intent-filter に届いた（Auth Tab 非対応のブラウザで起きる）"
            resultCode == "RESULT_VERIFICATION_FAILED" -> "https の戻り先の所有を確認できなかった（assetlinks.json と署名が合わない）"
            resultCode == "RESULT_VERIFICATION_TIMED_OUT" -> "https の戻り先の所有の確認が時間切れになった"
            resultCode == "RESULT_CANCELED" && redirect == AuthRedirect.HTTPS && authTabSupported == false ->
                "ブラウザが Auth Tab に対応していないため、https の戻りは捕まえられずに閉じた"
            resultCode == "RESULT_CANCELED" -> "リダイレクトせずに閉じた（閉じるボタンや戻る操作）"
            resultCode != null -> "想定していない結果コードが返った"
            else -> "まだ戻っていない"
        }
}

object AuthTab {
    const val SCHEME = "com.example.customtabs"

    private val base = BuildConfig.AUTH_BASE_URL.toUri()
    private val loginPage = "${BuildConfig.AUTH_BASE_URL}/auth/"

    // https で戻るときは、このホストの /.well-known/assetlinks.json でアプリの所有を確かめる
    private val httpsHost = base.host.orEmpty()
    // Cloudflare Pages は .html を付けた URL を付けない URL へ転送するため、転送後と同じパスにする
    private val httpsPath = "${base.path.orEmpty()}/auth/callback"

    // 送った state を結果と照らし合わせるために覚えておく。
    // 実際のアプリではプロセスが終わっても失われないように永続化する
    private var pendingState: String? = null

    var lastAttempt: AuthAttempt? by mutableStateOf(null)
        private set

    fun launch(
        context: Context,
        launcher: ActivityResultLauncher<Intent>,
        options: AuthTabOptions,
        browserPackage: String?,
        session: AuthTabSession?,
    ) {
        val builder = AuthTabIntent.Builder()
        options.ephemeral.value?.let(builder::setEphemeralBrowsingEnabled)
        builder.setColorScheme(options.colorScheme.value)
        builder.setDefaultColorSchemeParams(colorParams(options.toolbarColor, options))
        options.darkToolbarColor.argb?.let {
            builder.setColorSchemeParams(ColorScheme.DARK.value, colorParams(options.darkToolbarColor, options))
        }
        if (options.customCloseIcon) {
            builder.setCloseButtonIcon(ContextCompat.getDrawable(context, R.drawable.ic_arrow_back)!!.toBitmap())
        }
        val usedSession = options.useSession && session != null
        if (options.useSession) {
            if (session != null) builder.setSession(session) else EventLog.add("Auth Tab のセッションがないため、セッションなしで開く")
        }
        val intent = builder.build()
        browserPackage?.let { intent.intent.setPackage(it) }

        val redirectUri = when (options.redirect) {
            AuthRedirect.CUSTOM_SCHEME -> "$SCHEME://callback"
            AuthRedirect.HTTPS -> "https://$httpsHost$httpsPath"
        }
        val state = newState()
        pendingState = state
        val page = loginPage.toUri().buildUpon()
            .appendQueryParameter("redirect_uri", redirectUri)
            .appendQueryParameter("state", state)
            .build()
        lastAttempt = AuthAttempt(
            browserPackage = browserPackage,
            authTabSupported = browserPackage?.let { CustomTabsClient.isAuthTabSupported(context, it) },
            redirect = options.redirect,
            redirectUri = redirectUri,
            usedSession = usedSession,
        )
        try {
            when (options.redirect) {
                AuthRedirect.CUSTOM_SCHEME -> intent.launch(launcher, page, SCHEME)
                AuthRedirect.HTTPS -> intent.launch(launcher, page, httpsHost, httpsPath)
            }
        } catch (e: ActivityNotFoundException) {
            pendingState = null
            lastAttempt = null
            EventLog.add("Auth Tab を開けるアプリがありません")
        }
    }

    /** registerActivityResultLauncher のコールバックから呼ぶ。 */
    fun onAuthResult(result: AuthTabIntent.AuthResult) {
        val code = when (result.resultCode) {
            AuthTabIntent.RESULT_OK -> "RESULT_OK"
            AuthTabIntent.RESULT_CANCELED -> "RESULT_CANCELED"
            AuthTabIntent.RESULT_VERIFICATION_FAILED -> "RESULT_VERIFICATION_FAILED"
            AuthTabIntent.RESULT_VERIFICATION_TIMED_OUT -> "RESULT_VERIFICATION_TIMED_OUT"
            else -> "RESULT_UNKNOWN_CODE"
        }
        EventLog.add("Auth Tab の結果: $code ${result.resultUri ?: ""}".trimEnd())
        val attempt = lastAttempt ?: return
        if (result.resultCode == AuthTabIntent.RESULT_OK) {
            lastAttempt = attempt.copy(
                returnedVia = AuthReturn.AUTH_TAB,
                resultCode = code,
                returnedUri = result.resultUri?.toString(),
                stateCheck = checkState(result.resultUri),
            )
        } else {
            // intent-filter で受けたあとに Custom Tab が閉じると RESULT_CANCELED が届くため、戻り方は上書きしない
            lastAttempt = attempt.copy(resultCode = code)
        }
    }

    /** Auth Tab 非対応のブラウザから、カスタムスキームへのリダイレクトを intent-filter で受けたときに呼ぶ。 */
    fun onIntentFilterRedirect(uri: Uri?) {
        EventLog.add("intent-filter でリダイレクトを受けた: $uri")
        val attempt = lastAttempt ?: return
        lastAttempt = attempt.copy(
            returnedVia = AuthReturn.INTENT_FILTER,
            returnedUri = uri?.toString(),
            stateCheck = checkState(uri),
        )
    }

    private fun checkState(uri: Uri?): String {
        val expected = pendingState
        val state = uri?.getQueryParameter("state")
        val error = uri?.getQueryParameter("error")
        val code = uri?.getQueryParameter("code")
        val message = when {
            uri == null -> "戻った URL がない"
            expected == null -> "照合できない（送った state が残っていない）"
            state != expected -> "一致しないため受け付けない（送った値: $expected、戻った値: ${state ?: "なし"}）"
            error != null -> "一致。ログインは失敗した: error=$error"
            code != null -> "一致。code を受け取った: $code"
            else -> "一致。code も error もない"
        }
        EventLog.add("state の照合: $message")
        // 同じ state を 2 度受け付けない
        if (state != null && state == expected) pendingState = null
        return message
    }

    private fun colorParams(toolbar: ColorChoice, options: AuthTabOptions): AuthTabColorSchemeParams {
        val params = AuthTabColorSchemeParams.Builder()
        toolbar.argb?.let(params::setToolbarColor)
        options.navigationBarColor.argb?.let(params::setNavigationBarColor)
        options.navigationBarDividerColor.argb?.let(params::setNavigationBarDividerColor)
        return params.build()
    }

    private fun newState(): String {
        val bytes = ByteArray(16).also(SecureRandom()::nextBytes)
        return Base64.encodeToString(bytes, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)
    }
}
