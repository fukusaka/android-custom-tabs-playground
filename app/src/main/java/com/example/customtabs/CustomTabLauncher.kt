package com.example.customtabs

import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.widget.RemoteViews
import android.widget.Toast
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.browser.customtabs.CustomTabsSession
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap

object CustomTabLauncher {

    private val PURPLE = Color.parseColor("#6750A4")
    private val DARK_SURFACE = Color.parseColor("#1D1B20")
    private val TEAL = Color.parseColor("#00696D")

    fun launchSimple(context: Context, uri: Uri, session: CustomTabsSession?) {
        launch(context, builder(session).build(), uri)
    }

    fun launchCustomized(context: Context, uri: Uri, session: CustomTabsSession?) {
        val colorScheme = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(PURPLE)
            .setNavigationBarColor(PURPLE)
            .build()

        val intent = builder(session)
            .setDefaultColorSchemeParams(colorScheme)
            .setShowTitle(true)
            .setUrlBarHidingEnabled(true)
            .setShareState(CustomTabsIntent.SHARE_STATE_ON)
            .setCloseButtonIcon(bitmap(context, R.drawable.ic_arrow_back))
            .setCloseButtonPosition(CustomTabsIntent.CLOSE_BUTTON_POSITION_END)
            .setActionButton(
                bitmap(context, R.drawable.ic_content_copy),
                context.getString(R.string.action_copy_url),
                actionPendingIntent(context, CustomTabActionReceiver.ACTION_ACTION_BUTTON),
                true,
            )
            .addMenuItem(
                context.getString(R.string.action_log),
                actionPendingIntent(context, CustomTabActionReceiver.ACTION_MENU_ITEM),
            )
            .setBookmarksButtonEnabled(false)
            .setDownloadButtonEnabled(false)
            .setOpenInBrowserButtonState(CustomTabsIntent.OPEN_IN_BROWSER_STATE_OFF)
            .setStartAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            .setExitAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            .build()
        launch(context, intent, uri)
    }

    /** 端末設定によらずダーク配色を使わせ、ダーク用に登録した配色が選ばれることを確かめる。 */
    fun launchDark(context: Context, uri: Uri, session: CustomTabsSession?) {
        val light = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(PURPLE)
            .build()
        val dark = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(DARK_SURFACE)
            .setNavigationBarColor(DARK_SURFACE)
            .setNavigationBarDividerColor(PURPLE)
            .build()

        val intent = builder(session)
            .setColorScheme(CustomTabsIntent.COLOR_SCHEME_DARK)
            .setDefaultColorSchemeParams(light)
            .setColorSchemeParams(CustomTabsIntent.COLOR_SCHEME_DARK, dark)
            .setShowTitle(true)
            .build()
        launch(context, intent, uri)
    }

    fun launchWithSecondaryToolbar(context: Context, uri: Uri, session: CustomTabsSession?) {
        val colorScheme = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(TEAL)
            // 確認した Chrome では反映されなかったため、レイアウト側でも背景色を指定している
            .setSecondaryToolbarColor(TEAL)
            .build()
        val views = RemoteViews(context.packageName, R.layout.secondary_toolbar)

        val intent = builder(session)
            .setDefaultColorSchemeParams(colorScheme)
            .setSecondaryToolbarViews(
                views,
                intArrayOf(R.id.secondary_copy, R.id.secondary_log),
                actionPendingIntent(context, CustomTabActionReceiver.ACTION_SECONDARY_TOOLBAR),
            )
            .build()
        launch(context, intent, uri)
    }

    /** 下部シート表示の Partial Custom Tab。ブラウザ側の対応にはセッションが必要。 */
    fun launchBottomSheet(context: Context, uri: Uri, session: CustomTabsSession?) {
        val heightPx = context.resources.displayMetrics.heightPixels * 2 / 3
        val intent = builder(session)
            .setInitialActivityHeightPx(heightPx, CustomTabsIntent.ACTIVITY_HEIGHT_ADJUSTABLE)
            .setToolbarCornerRadiusDp(16)
            .setBackgroundInteractionEnabled(true)
            .build()
        launch(context, intent, uri)
    }

    /** 画面幅がブレークポイント以上のときだけサイドシートになり、未満なら下部シートで開く。 */
    fun launchSideSheet(context: Context, uri: Uri, session: CustomTabsSession?) {
        val metrics = context.resources.displayMetrics
        val intent = builder(session)
            .setInitialActivityWidthPx(metrics.widthPixels * 2 / 3)
            .setInitialActivityHeightPx(metrics.heightPixels * 2 / 3)
            // スマートフォン縦向きでもサイドシートを確認できるよう既定の 840dp から下げる
            .setActivitySideSheetBreakpointDp(320)
            .setActivitySideSheetPosition(CustomTabsIntent.ACTIVITY_SIDE_SHEET_POSITION_END)
            .setActivitySideSheetDecorationType(CustomTabsIntent.ACTIVITY_SIDE_SHEET_DECORATION_TYPE_DIVIDER)
            .setActivitySideSheetRoundedCornersPosition(CustomTabsIntent.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_TOP)
            .setActivitySideSheetMaximizationEnabled(true)
            .build()
        launch(context, intent, uri)
    }

    fun launchEphemeral(context: Context, uri: Uri, session: CustomTabsSession?) {
        val intent = builder(session)
            .setEphemeralBrowsingEnabled(true)
            .build()
        launch(context, intent, uri)
    }

    private fun builder(session: CustomTabsSession?): CustomTabsIntent.Builder =
        if (session != null) CustomTabsIntent.Builder(session) else CustomTabsIntent.Builder()

    private fun launch(context: Context, intent: CustomTabsIntent, uri: Uri) {
        try {
            // Custom Tabs 非対応ブラウザでも extras が無視されて通常表示になる
            intent.launchUrl(context, uri)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "URL を開けるアプリがありません", Toast.LENGTH_SHORT).show()
        }
    }

    private fun bitmap(context: Context, resId: Int) =
        ContextCompat.getDrawable(context, resId)!!.toBitmap()

    private fun actionPendingIntent(context: Context, action: String): PendingIntent =
        PendingIntent.getBroadcast(
            context,
            action.hashCode(),
            Intent(context, CustomTabActionReceiver::class.java).setAction(action),
            // ブラウザが表示中の URL やタップされた View の ID を詰めるため MUTABLE
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE,
        )
}
