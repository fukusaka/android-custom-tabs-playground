package com.example.customtabs

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.net.toUri
import androidx.lifecycle.AndroidViewModel

enum class Screen { MAIN, OPTIONS }

// 画面回転でサービス接続と編集中の設定が失われないよう ViewModel に持たせる
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val connector = CustomTabsConnector(application, EventLog::add)

    var browsers: List<Browser> by mutableStateOf(BrowserFinder.findCustomTabsBrowsers(application))
        private set

    var selectedBrowser: String? by mutableStateOf(
        BrowserFinder.defaultPackage(application) ?: browsers.firstOrNull()?.packageName,
    )
        private set

    var url by mutableStateOf("https://developer.chrome.com/docs/android/custom-tabs")
    var options by mutableStateOf(CustomTabOptions())
    var screen by mutableStateOf(Screen.MAIN)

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

    fun prefetch() = connector.mayLaunchUrl(url.toUri())

    /** アニメーション指定に ActivityOptions を使うため、Activity の Context を受け取る。 */
    fun launch(activity: Context, options: CustomTabOptions) {
        CustomTabLauncher.launch(activity, url.toUri(), options, selectedBrowser, connector.session)
    }

    override fun onCleared() {
        connector.unbind()
    }
}
