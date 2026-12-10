package com.example.customtabs

import android.content.ComponentName
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.browser.auth.AuthTabCallback
import androidx.browser.auth.AuthTabSession
import androidx.browser.customtabs.CustomTabsCallback
import androidx.browser.customtabs.CustomTabsClient
import androidx.browser.customtabs.CustomTabsServiceConnection
import androidx.browser.customtabs.CustomTabsSession
import androidx.core.content.ContextCompat

/**
 * 指定したブラウザの Custom Tabs サービスへ接続し、warmup・プリフェッチ・ナビゲーション通知を扱う。
 */
class CustomTabsConnector(
    private val context: Context,
    private val onEvent: (String) -> Unit,
) {
    var session: CustomTabsSession? = null
        private set

    /** Auth Tab に対応していないブラウザでは null のまま。 */
    var authSession: AuthTabSession? = null
        private set

    private var connection: CustomTabsServiceConnection? = null

    // コールバックは Binder スレッドから呼ばれる
    private val mainHandler = Handler(Looper.getMainLooper())

    private val callback = object : CustomTabsCallback() {
        override fun onNavigationEvent(navigationEvent: Int, extras: Bundle?) {
            mainHandler.post { onEvent("onNavigationEvent: ${navigationEventName(navigationEvent)}") }
        }
    }

    // executor にメインスレッドを渡すため、ここではスレッドを切り替えない
    private val authCallback = object : AuthTabCallback {
        override fun onNavigationEvent(navigationEvent: Int, extras: Bundle) {
            onEvent("Auth Tab の onNavigationEvent: ${navigationEventName(navigationEvent)}")
        }

        override fun onExtraCallback(callbackName: String, args: Bundle) {
            onEvent("Auth Tab の onExtraCallback: $callbackName")
        }

        override fun onExtraCallbackWithResult(callbackName: String, args: Bundle): Bundle = Bundle.EMPTY

        override fun onWarmupCompleted(extras: Bundle) {
            onEvent("Auth Tab の onWarmupCompleted")
        }
    }

    /** 接続中のブラウザがあれば切断してから [browserPackage] に接続し直す。 */
    fun connect(browserPackage: String) {
        unbind()
        val conn = object : CustomTabsServiceConnection() {
            override fun onCustomTabsServiceConnected(name: ComponentName, client: CustomTabsClient) {
                client.warmup(0L)
                session = client.newSession(callback)
                if (CustomTabsClient.isAuthTabSupported(context, browserPackage)) {
                    authSession = client.newAuthTabSession(authCallback, ContextCompat.getMainExecutor(context))
                }
                mainHandler.post { onEvent("接続しました: $browserPackage") }
            }

            override fun onServiceDisconnected(name: ComponentName) {
                session = null
                authSession = null
                mainHandler.post { onEvent("切断されました: $browserPackage") }
            }
        }
        if (CustomTabsClient.bindCustomTabsService(context, browserPackage, conn)) {
            connection = conn
        } else {
            onEvent("bind に失敗しました: $browserPackage")
        }
    }

    fun unbind() {
        connection?.let { context.unbindService(it) }
        connection = null
        session = null
        authSession = null
    }

    fun mayLaunchUrl(uri: Uri) {
        val accepted = session?.mayLaunchUrl(uri, null, null) ?: false
        onEvent("mayLaunchUrl($uri) = $accepted")
    }

    private fun navigationEventName(event: Int) = when (event) {
        CustomTabsCallback.NAVIGATION_STARTED -> "NAVIGATION_STARTED"
        CustomTabsCallback.NAVIGATION_FINISHED -> "NAVIGATION_FINISHED"
        CustomTabsCallback.NAVIGATION_FAILED -> "NAVIGATION_FAILED"
        CustomTabsCallback.NAVIGATION_ABORTED -> "NAVIGATION_ABORTED"
        CustomTabsCallback.TAB_SHOWN -> "TAB_SHOWN"
        CustomTabsCallback.TAB_HIDDEN -> "TAB_HIDDEN"
        else -> "UNKNOWN($event)"
    }
}
