package com.example.customtabs

import android.content.BroadcastReceiver
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.View
import androidx.browser.customtabs.CustomTabsIntent

/**
 * Custom Tab のメニュー項目・アクションボタン・下部ツールバーなどの操作を受ける。
 *
 * Custom Tab 表示中はアプリがバックグラウンド扱いで Toast が抑止されうるため、結果はクリップボードとイベントログに出す。
 */
class CustomTabActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val url = intent.dataString
        when (intent.action) {
            ACTION_MENU_ITEM -> EventLog.add("メニュー項目: $url")
            ACTION_ACTION_BUTTON -> {
                copy(context, url)
                EventLog.add("アクションボタン: コピーしました $url")
            }
            ACTION_SECONDARY_TOOLBAR -> {
                when (intent.getIntExtra(CustomTabsIntent.EXTRA_REMOTEVIEWS_CLICKED_ID, View.NO_ID)) {
                    R.id.secondary_copy -> {
                        copy(context, url)
                        EventLog.add("下部ツールバー: コピーしました $url")
                    }
                    R.id.secondary_log -> EventLog.add("下部ツールバー: $url")
                }
            }
            // URL などは送られてこない
            ACTION_SWIPE_UP -> EventLog.add("下部ツールバーを上スワイプ")
            // 対象のリンクは data ではなく専用の extras で届く
            ACTION_CONTENT_ACTION -> {
                val text = intent.getStringExtra(CustomTabsIntent.EXTRA_CONTEXT_LINK_TEXT)
                val link = intent.getStringExtra(CustomTabsIntent.EXTRA_CONTEXT_LINK_URL)
                EventLog.add("長押しメニュー: 「$text」 $link")
            }
        }
    }

    private fun copy(context: Context, url: String?) {
        url ?: return
        context.getSystemService(ClipboardManager::class.java)
            .setPrimaryClip(ClipData.newPlainText("URL", url))
    }

    companion object {
        const val ACTION_MENU_ITEM = "com.example.customtabs.MENU_ITEM"
        const val ACTION_ACTION_BUTTON = "com.example.customtabs.ACTION_BUTTON"
        const val ACTION_SECONDARY_TOOLBAR = "com.example.customtabs.SECONDARY_TOOLBAR"
        const val ACTION_SWIPE_UP = "com.example.customtabs.SWIPE_UP"
        const val ACTION_CONTENT_ACTION = "com.example.customtabs.CONTENT_ACTION"
    }
}
