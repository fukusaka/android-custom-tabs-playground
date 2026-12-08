package com.example.customtabs

import androidx.browser.customtabs.CustomTabsIntent

interface Choice {
    val label: String
}

/** UNSET のときは対応する Builder メソッドを呼ばず、ブラウザの既定に任せる。 */
enum class Toggle(override val label: String, val value: Boolean?) : Choice {
    UNSET("未指定", null), ON("ON", true), OFF("OFF", false),
}

enum class ShareState(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.SHARE_STATE_DEFAULT),
    ON("ON", CustomTabsIntent.SHARE_STATE_ON),
    OFF("OFF", CustomTabsIntent.SHARE_STATE_OFF),
}

enum class CloseButtonPosition(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.CLOSE_BUTTON_POSITION_DEFAULT),
    START("左", CustomTabsIntent.CLOSE_BUTTON_POSITION_START),
    END("右", CustomTabsIntent.CLOSE_BUTTON_POSITION_END),
}

enum class OpenInBrowserState(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.OPEN_IN_BROWSER_STATE_DEFAULT),
    ON("ON", CustomTabsIntent.OPEN_IN_BROWSER_STATE_ON),
    OFF("OFF", CustomTabsIntent.OPEN_IN_BROWSER_STATE_OFF),
}

enum class ColorScheme(override val label: String, val value: Int) : Choice {
    SYSTEM("端末設定", CustomTabsIntent.COLOR_SCHEME_SYSTEM),
    LIGHT("ライト", CustomTabsIntent.COLOR_SCHEME_LIGHT),
    DARK("ダーク", CustomTabsIntent.COLOR_SCHEME_DARK),
}

enum class ColorChoice(override val label: String, val argb: Int?) : Choice {
    UNSET("未指定", null),
    PURPLE("紫", 0xFF6750A4.toInt()),
    TEAL("青緑", 0xFF00696D.toInt()),
    DARK("黒", 0xFF1D1B20.toInt()),
    ORANGE("橙", 0xFFE65100.toInt()),
}

enum class Sheet(override val label: String) : Choice {
    NONE("全画面"), BOTTOM("下部シート"), SIDE("サイドシート"),
}

enum class HeightResize(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.ACTIVITY_HEIGHT_DEFAULT),
    ADJUSTABLE("変更可", CustomTabsIntent.ACTIVITY_HEIGHT_ADJUSTABLE),
    FIXED("固定", CustomTabsIntent.ACTIVITY_HEIGHT_FIXED),
}

enum class CornerRadius(override val label: String, val dp: Int?) : Choice {
    UNSET("未指定", null), ZERO("0dp", 0), MEDIUM("8dp", 8), LARGE("16dp", 16),
}

enum class SideSheetBreakpoint(override val label: String, val dp: Int?) : Choice {
    UNSET("未指定", null), SMALL("320dp", 320), MEDIUM("600dp", 600),
}

enum class SideSheetPosition(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.ACTIVITY_SIDE_SHEET_POSITION_DEFAULT),
    START("左", CustomTabsIntent.ACTIVITY_SIDE_SHEET_POSITION_START),
    END("右", CustomTabsIntent.ACTIVITY_SIDE_SHEET_POSITION_END),
}

enum class SideSheetDecoration(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.ACTIVITY_SIDE_SHEET_DECORATION_TYPE_DEFAULT),
    NONE("なし", CustomTabsIntent.ACTIVITY_SIDE_SHEET_DECORATION_TYPE_NONE),
    SHADOW("影", CustomTabsIntent.ACTIVITY_SIDE_SHEET_DECORATION_TYPE_SHADOW),
    DIVIDER("区切り線", CustomTabsIntent.ACTIVITY_SIDE_SHEET_DECORATION_TYPE_DIVIDER),
}

enum class SideSheetCorners(override val label: String, val value: Int) : Choice {
    DEFAULT("既定", CustomTabsIntent.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_DEFAULT),
    NONE("なし", CustomTabsIntent.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_NONE),
    TOP("上", CustomTabsIntent.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_TOP),
}

enum class TranslateLocale(override val label: String, val tag: String?) : Choice {
    UNSET("未指定", null), JA("日本語", "ja"), EN("英語", "en"),
}

// SavedStateHandle で Bundle に保存するため Serializable にする
data class CustomTabOptions(
    // ツールバー
    val showTitle: Toggle = Toggle.UNSET,
    val urlBarHiding: Toggle = Toggle.UNSET,
    val shareState: ShareState = ShareState.DEFAULT,
    val customCloseIcon: Boolean = false,
    val closeButtonPosition: CloseButtonPosition = CloseButtonPosition.DEFAULT,
    val closeButtonEnabled: Toggle = Toggle.UNSET,
    val actionButton: Boolean = false,
    val bookmarksButton: Toggle = Toggle.UNSET,
    val downloadButton: Toggle = Toggle.UNSET,
    val openInBrowserState: OpenInBrowserState = OpenInBrowserState.DEFAULT,
    // 配色
    val colorScheme: ColorScheme = ColorScheme.SYSTEM,
    val toolbarColor: ColorChoice = ColorChoice.UNSET,
    val navigationBarColor: ColorChoice = ColorChoice.UNSET,
    val navigationBarDividerColor: ColorChoice = ColorChoice.UNSET,
    val secondaryToolbarColor: ColorChoice = ColorChoice.UNSET,
    val darkToolbarColor: ColorChoice = ColorChoice.UNSET,
    // 追加 UI
    val menuItem: Boolean = false,
    val secondaryToolbar: Boolean = false,
    val secondaryToolbarSwipeUp: Boolean = false,
    val contentAction: Boolean = false,
    val customAnimations: Boolean = false,
    // Partial Custom Tab
    val sheet: Sheet = Sheet.NONE,
    val heightResize: HeightResize = HeightResize.DEFAULT,
    val cornerRadius: CornerRadius = CornerRadius.UNSET,
    val backgroundInteraction: Toggle = Toggle.UNSET,
    val sideSheetBreakpoint: SideSheetBreakpoint = SideSheetBreakpoint.UNSET,
    val sideSheetPosition: SideSheetPosition = SideSheetPosition.DEFAULT,
    val sideSheetDecoration: SideSheetDecoration = SideSheetDecoration.DEFAULT,
    val sideSheetCorners: SideSheetCorners = SideSheetCorners.DEFAULT,
    val sideSheetMaximization: Toggle = Toggle.UNSET,
    // 挙動
    val ephemeral: Toggle = Toggle.UNSET,
    val shareIdentity: Toggle = Toggle.UNSET,
    val instantApps: Toggle = Toggle.UNSET,
    val sendToExternalDefaultHandler: Toggle = Toggle.UNSET,
    val initialNavigationAllowedToLeaveBrowser: Toggle = Toggle.UNSET,
    val translateLocale: TranslateLocale = TranslateLocale.UNSET,
    val bindToActiveNetwork: Boolean = false,
    val useSession: Boolean = true,
) : java.io.Serializable

enum class Preset(override val label: String, val options: CustomTabOptions) : Choice {
    SIMPLE("シンプル", CustomTabOptions()),
    CUSTOMIZED(
        "カスタマイズ",
        CustomTabOptions(
            showTitle = Toggle.ON,
            urlBarHiding = Toggle.ON,
            shareState = ShareState.ON,
            customCloseIcon = true,
            closeButtonPosition = CloseButtonPosition.END,
            actionButton = true,
            bookmarksButton = Toggle.OFF,
            downloadButton = Toggle.OFF,
            openInBrowserState = OpenInBrowserState.OFF,
            toolbarColor = ColorChoice.PURPLE,
            navigationBarColor = ColorChoice.PURPLE,
            menuItem = true,
            customAnimations = true,
        ),
    ),
    DARK(
        "ダーク配色",
        CustomTabOptions(
            showTitle = Toggle.ON,
            colorScheme = ColorScheme.DARK,
            toolbarColor = ColorChoice.PURPLE,
            darkToolbarColor = ColorChoice.DARK,
            navigationBarColor = ColorChoice.DARK,
            navigationBarDividerColor = ColorChoice.PURPLE,
        ),
    ),
    SECONDARY_TOOLBAR(
        "下部ツールバー",
        CustomTabOptions(
            toolbarColor = ColorChoice.TEAL,
            secondaryToolbarColor = ColorChoice.TEAL,
            secondaryToolbar = true,
            secondaryToolbarSwipeUp = true,
        ),
    ),
    BOTTOM_SHEET(
        "下部シート",
        CustomTabOptions(
            sheet = Sheet.BOTTOM,
            heightResize = HeightResize.ADJUSTABLE,
            cornerRadius = CornerRadius.LARGE,
            backgroundInteraction = Toggle.ON,
        ),
    ),
    SIDE_SHEET(
        "サイドシート",
        CustomTabOptions(
            sheet = Sheet.SIDE,
            // スマートフォンでも確認できるよう既定の 840dp から下げる
            sideSheetBreakpoint = SideSheetBreakpoint.SMALL,
            sideSheetPosition = SideSheetPosition.END,
            sideSheetDecoration = SideSheetDecoration.DIVIDER,
            sideSheetCorners = SideSheetCorners.TOP,
            sideSheetMaximization = Toggle.ON,
        ),
    ),
    EPHEMERAL("履歴を残さない", CustomTabOptions(ephemeral = Toggle.ON)),
}
