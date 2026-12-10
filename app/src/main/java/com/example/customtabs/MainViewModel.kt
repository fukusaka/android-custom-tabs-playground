package com.example.customtabs

import android.app.Application
import android.content.Context
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

enum class Screen { MAIN, OPTIONS, AUTH_OPTIONS, SUPPORT }

// 画面回転でサービス接続と編集中の設定が失われないよう ViewModel に持たせる。
// 「アクティビティを保持しない」やプロセス終了では ViewModel も破棄されるため、選択内容は SavedStateHandle にも残す
class MainViewModel(
    application: Application,
    private val savedState: SavedStateHandle,
) : AndroidViewModel(application) {

    private val connector = CustomTabsConnector(application, EventLog::add)

    var browsers: List<Browser> by mutableStateOf(BrowserFinder.findCustomTabsBrowsers(application))
        private set

    var selectedBrowser: String? by saved(
        KEY_BROWSER,
        BrowserFinder.defaultPackage(application) ?: browsers.firstOrNull()?.packageName,
    )
        private set

    var url: String by saved(KEY_URL, "https://developer.chrome.com/docs/android/custom-tabs")
    var options: CustomTabOptions by saved(KEY_OPTIONS, CustomTabOptions())
    var authOptions: AuthTabOptions by saved(KEY_AUTH_OPTIONS, AuthTabOptions())
    var screen: Screen by saved(KEY_SCREEN, Screen.MAIN)

    init {
        selectedBrowser?.let(connector::connect)
    }

    // アプリの起動中にブラウザが追加・削除されうるため
    fun refreshBrowsers() {
        browsers = BrowserFinder.findCustomTabsBrowsers(getApplication())
    }

    fun selectBrowser(packageName: String) {
        if (packageName == selectedBrowser) return
        selectedBrowser = packageName
        connector.connect(packageName)
    }

    fun capabilities(): List<Capability> =
        selectedBrowser?.let { BrowserCapabilities.query(getApplication(), it) }.orEmpty()

    fun prefetch() = connector.mayLaunchUrl(url.toUri())

    /** アニメーション指定に ActivityOptions を使うため、Activity の Context を受け取る。 */
    fun launch(activity: Context, options: CustomTabOptions) {
        CustomTabLauncher.launch(activity, url.toUri(), options, selectedBrowser, connector.session)
    }

    fun launchAuth(activity: Context, launcher: ActivityResultLauncher<Intent>, options: AuthTabOptions) {
        AuthTab.launch(activity, launcher, options, selectedBrowser, connector.authSession)
    }

    fun openDoc(activity: Context, docUrl: String) {
        CustomTabLauncher.launch(activity, docUrl.toUri(), CustomTabOptions(), selectedBrowser, connector.session)
    }

    override fun onCleared() {
        connector.unbind()
    }

    private fun <T> saved(key: String, default: T): ReadWriteProperty<Any?, T> {
        val state = mutableStateOf(savedState[key] ?: default)
        return object : ReadWriteProperty<Any?, T> {
            override fun getValue(thisRef: Any?, property: KProperty<*>): T = state.value
            override fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
                state.value = value
                savedState[key] = value
            }
        }
    }

    private companion object {
        const val KEY_BROWSER = "browser"
        const val KEY_URL = "url"
        const val KEY_OPTIONS = "options"
        const val KEY_AUTH_OPTIONS = "authOptions"
        const val KEY_SCREEN = "screen"
    }
}
