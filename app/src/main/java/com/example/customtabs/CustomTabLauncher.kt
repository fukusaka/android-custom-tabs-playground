package com.example.customtabs

import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.widget.Toast
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.browser.customtabs.CustomTabsSession
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap

object CustomTabLauncher {

    fun launchSimple(context: Context, uri: Uri, session: CustomTabsSession?) {
        val intent = builder(session).build()
        launch(context, intent, uri)
    }

    fun launchCustomized(context: Context, uri: Uri, session: CustomTabsSession?) {
        val colorScheme = CustomTabColorSchemeParams.Builder()
            .setToolbarColor(Color.parseColor("#6750A4"))
            .setNavigationBarColor(Color.parseColor("#6750A4"))
            .build()
        val closeIcon = ContextCompat.getDrawable(context, R.drawable.ic_arrow_back)!!.toBitmap()

        val intent = builder(session)
            .setDefaultColorSchemeParams(colorScheme)
            .setShowTitle(true)
            .setUrlBarHidingEnabled(true)
            .setShareState(CustomTabsIntent.SHARE_STATE_ON)
            .setCloseButtonIcon(closeIcon)
            .addMenuItem(context.getString(R.string.menu_copy_url), menuPendingIntent(context))
            .setStartAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            .setExitAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            .build()
        launch(context, intent, uri)
    }

    /** 下部シート表示の Partial Custom Tab。ブラウザ側の対応にはセッションが必要。 */
    fun launchPartial(context: Context, uri: Uri, session: CustomTabsSession?) {
        val heightPx = context.resources.displayMetrics.heightPixels * 2 / 3
        val intent = builder(session)
            .setInitialActivityHeightPx(heightPx, CustomTabsIntent.ACTIVITY_HEIGHT_ADJUSTABLE)
            .setToolbarCornerRadiusDp(16)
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

    private fun menuPendingIntent(context: Context): PendingIntent =
        PendingIntent.getBroadcast(
            context,
            0,
            Intent(context, MenuActionReceiver::class.java),
            // ブラウザが表示中の URL を data に詰めるため MUTABLE
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE,
        )
}
