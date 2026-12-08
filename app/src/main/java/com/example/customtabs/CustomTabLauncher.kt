package com.example.customtabs

import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.Uri
import android.widget.RemoteViews
import android.widget.Toast
import androidx.browser.customtabs.CustomContentAction
import androidx.browser.customtabs.CustomTabColorSchemeParams
import androidx.browser.customtabs.CustomTabsIntent
import androidx.browser.customtabs.CustomTabsSession
import androidx.core.content.ContextCompat
import androidx.core.graphics.drawable.toBitmap
import java.util.Locale

object CustomTabLauncher {

    fun launch(
        context: Context,
        uri: Uri,
        options: CustomTabOptions,
        browserPackage: String?,
        session: CustomTabsSession?,
    ) {
        val intent = build(context, options, session?.takeIf { options.useSession })
        browserPackage?.let { intent.intent.setPackage(it) }
        try {
            // Custom Tabs 非対応ブラウザでも extras が無視されて通常表示になる
            intent.launchUrl(context, uri)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(context, "URL を開けるアプリがありません", Toast.LENGTH_SHORT).show()
        }
    }

    private fun build(context: Context, o: CustomTabOptions, session: CustomTabsSession?): CustomTabsIntent {
        val builder = if (session != null) CustomTabsIntent.Builder(session) else CustomTabsIntent.Builder()

        // ツールバー
        o.showTitle.value?.let(builder::setShowTitle)
        o.urlBarHiding.value?.let(builder::setUrlBarHidingEnabled)
        builder.setShareState(o.shareState.value)
        if (o.customCloseIcon) builder.setCloseButtonIcon(bitmap(context, R.drawable.ic_arrow_back))
        builder.setCloseButtonPosition(o.closeButtonPosition.value)
        o.closeButtonEnabled.value?.let(builder::setCloseButtonEnabled)
        if (o.actionButton) {
            builder.setActionButton(
                bitmap(context, R.drawable.ic_content_copy),
                context.getString(R.string.action_copy_url),
                pendingIntent(context, CustomTabActionReceiver.ACTION_ACTION_BUTTON),
                true,
            )
        }
        o.bookmarksButton.value?.let(builder::setBookmarksButtonEnabled)
        o.downloadButton.value?.let(builder::setDownloadButtonEnabled)
        builder.setOpenInBrowserButtonState(o.openInBrowserState.value)

        // 配色
        builder.setColorScheme(o.colorScheme.value)
        builder.setDefaultColorSchemeParams(
            colorParams(o.toolbarColor, o.navigationBarColor, o.navigationBarDividerColor, o.secondaryToolbarColor),
        )
        o.darkToolbarColor.argb?.let {
            builder.setColorSchemeParams(
                CustomTabsIntent.COLOR_SCHEME_DARK,
                colorParams(o.darkToolbarColor, o.navigationBarColor, o.navigationBarDividerColor, o.secondaryToolbarColor),
            )
        }

        // 追加 UI
        if (o.menuItem) {
            builder.addMenuItem(
                context.getString(R.string.action_log),
                pendingIntent(context, CustomTabActionReceiver.ACTION_MENU_ITEM),
            )
        }
        if (o.secondaryToolbar) {
            // 確認した Chrome では setSecondaryToolbarColor が反映されず白背景に白文字となったため、View 側でも塗る
            val views = RemoteViews(context.packageName, R.layout.secondary_toolbar).apply {
                val background = o.secondaryToolbarColor.argb ?: o.toolbarColor.argb ?: FALLBACK_SECONDARY_TOOLBAR_COLOR
                setInt(R.id.secondary_root, "setBackgroundColor", background)
            }
            builder.setSecondaryToolbarViews(
                views,
                intArrayOf(R.id.secondary_copy, R.id.secondary_log),
                pendingIntent(context, CustomTabActionReceiver.ACTION_SECONDARY_TOOLBAR),
            )
        }
        if (o.secondaryToolbarSwipeUp) {
            builder.setSecondaryToolbarSwipeUpGesture(
                pendingIntent(context, CustomTabActionReceiver.ACTION_SWIPE_UP),
            )
        }
        if (o.contentAction) {
            builder.addCustomContentAction(
                CustomContentAction.Builder(
                    CONTENT_ACTION_ID,
                    context.getString(R.string.action_log),
                    pendingIntent(context, CustomTabActionReceiver.ACTION_CONTENT_ACTION),
                    CustomTabsIntent.CONTENT_TARGET_TYPE_LINK,
                ).build(),
            )
        }
        if (o.customAnimations) {
            builder.setStartAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            builder.setExitAnimations(context, android.R.anim.slide_in_left, android.R.anim.slide_out_right)
        }

        // Partial Custom Tab
        val metrics = context.resources.displayMetrics
        if (o.sheet != Sheet.NONE) {
            builder.setInitialActivityHeightPx(metrics.heightPixels * 2 / 3, o.heightResize.value)
            o.backgroundInteraction.value?.let(builder::setBackgroundInteractionEnabled)
        }
        if (o.sheet == Sheet.SIDE) {
            builder.setInitialActivityWidthPx(metrics.widthPixels * 2 / 3)
            o.sideSheetBreakpoint.dp?.let(builder::setActivitySideSheetBreakpointDp)
            builder.setActivitySideSheetPosition(o.sideSheetPosition.value)
            builder.setActivitySideSheetDecorationType(o.sideSheetDecoration.value)
            builder.setActivitySideSheetRoundedCornersPosition(o.sideSheetCorners.value)
            o.sideSheetMaximization.value?.let(builder::setActivitySideSheetMaximizationEnabled)
        }
        o.cornerRadius.dp?.let(builder::setToolbarCornerRadiusDp)

        // 挙動
        o.ephemeral.value?.let(builder::setEphemeralBrowsingEnabled)
        o.shareIdentity.value?.let(builder::setShareIdentityEnabled)
        o.instantApps.value?.let(builder::setInstantAppsEnabled)
        o.sendToExternalDefaultHandler.value?.let(builder::setSendToExternalDefaultHandlerEnabled)
        o.initialNavigationAllowedToLeaveBrowser.value?.let(builder::setInitialNavigationAllowedToLeaveBrowser)
        o.translateLocale.tag?.let { builder.setTranslateLocale(Locale.forLanguageTag(it)) }
        if (o.bindToActiveNetwork) {
            context.getSystemService(ConnectivityManager::class.java).activeNetwork?.let(builder::setNetwork)
        }

        return builder.build()
    }

    private fun colorParams(
        toolbar: ColorChoice,
        navigationBar: ColorChoice,
        navigationBarDivider: ColorChoice,
        secondaryToolbar: ColorChoice,
    ): CustomTabColorSchemeParams {
        val params = CustomTabColorSchemeParams.Builder()
        toolbar.argb?.let(params::setToolbarColor)
        navigationBar.argb?.let(params::setNavigationBarColor)
        navigationBarDivider.argb?.let(params::setNavigationBarDividerColor)
        secondaryToolbar.argb?.let(params::setSecondaryToolbarColor)
        return params.build()
    }

    private fun bitmap(context: Context, resId: Int) =
        ContextCompat.getDrawable(context, resId)!!.toBitmap()

    private fun pendingIntent(context: Context, action: String): PendingIntent =
        PendingIntent.getBroadcast(
            context,
            action.hashCode(),
            Intent(context, CustomTabActionReceiver::class.java).setAction(action),
            // ブラウザが表示中の URL やタップされた View の ID を詰めるため MUTABLE
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE,
        )

    private const val CONTENT_ACTION_ID = 1
    private const val FALLBACK_SECONDARY_TOOLBAR_COLOR = 0xFF49454F.toInt()
}
