package com.example.customtabs

import android.content.ComponentName
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.browser.customtabs.CustomTabsCallback
import androidx.browser.customtabs.CustomTabsClient
import androidx.browser.customtabs.CustomTabsServiceConnection
import androidx.browser.customtabs.CustomTabsSession

/**
 * Custom Tabs 対応ブラウザのサービスへ接続し、warmup・プリフェッチ・ナビゲーション通知を扱う。
 */
class CustomTabsConnector(
    private val context: Context,
    private val onEvent: (String) -> Unit,
) {
    /** Custom Tabs に対応したブラウザがなければ null。 */
    val browserPackage: String? = CustomTabsClient.getPackageName(context, null)

    var session: CustomTabsSession? = null
        private set

    private var connection: CustomTabsServiceConnection? = null

    // コールバックは Binder スレッドから呼ばれる
    private val mainHandler = Handler(Looper.getMainLooper())

    private val callback = object : CustomTabsCallback() {
        override fun onNavigationEvent(navigationEvent: Int, extras: Bundle?) {
            val name = when (navigationEvent) {
                NAVIGATION_STARTED -> "NAVIGATION_STARTED"
                NAVIGATION_FINISHED -> "NAVIGATION_FINISHED"
                NAVIGATION_FAILED -> "NAVIGATION_FAILED"
                NAVIGATION_ABORTED -> "NAVIGATION_ABORTED"
                TAB_SHOWN -> "TAB_SHOWN"
                TAB_HIDDEN -> "TAB_HIDDEN"
                else -> "UNKNOWN($navigationEvent)"
            }
            mainHandler.post { onEvent("onNavigationEvent: $name") }
        }
    }

    fun bind() {
        if (connection != null) return
        val pkg = browserPackage ?: run {
            onEvent("Custom Tabs 対応ブラウザが見つかりません")
            return
        }
        val conn = object : CustomTabsServiceConnection() {
            override fun onCustomTabsServiceConnected(name: ComponentName, client: CustomTabsClient) {
                client.warmup(0L)
                session = client.newSession(callback)
                mainHandler.post { onEvent("接続しました: $pkg") }
            }

            override fun onServiceDisconnected(name: ComponentName) {
                session = null
                mainHandler.post { onEvent("切断されました: $pkg") }
            }
        }
        if (CustomTabsClient.bindCustomTabsService(context, pkg, conn)) {
            connection = conn
        } else {
            onEvent("bind に失敗しました: $pkg")
        }
    }

    fun unbind() {
        connection?.let { context.unbindService(it) }
        connection = null
        session = null
    }

    fun mayLaunchUrl(uri: Uri) {
        val accepted = session?.mayLaunchUrl(uri, null, null) ?: false
        onEvent("mayLaunchUrl($uri) = $accepted")
    }
}
