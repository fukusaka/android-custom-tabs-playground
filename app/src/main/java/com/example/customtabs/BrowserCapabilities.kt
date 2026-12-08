package com.example.customtabs

import android.content.Context
import android.content.Intent
import androidx.browser.customtabs.CustomTabsClient
import androidx.browser.customtabs.CustomTabsService

data class Capability(val label: String, val api: String, val supported: Boolean)

/** ブラウザが CustomTabsService の intent-filter に宣言している対応機能を調べる。 */
object BrowserCapabilities {

    fun query(context: Context, packageName: String): List<Capability> = listOf(
        Capability(
            "履歴を残さないモード",
            "isEphemeralBrowsingSupported",
            CustomTabsClient.isEphemeralBrowsingSupported(context, packageName),
        ),
        Capability(
            "ネットワークの指定",
            "isSetNetworkSupported",
            CustomTabsClient.isSetNetworkSupported(context, packageName),
        ),
        Capability(
            "Auth Tab",
            "isAuthTabSupported",
            CustomTabsClient.isAuthTabSupported(context, packageName),
        ),
        category(context, packageName, "配色の指定", CustomTabsService.CATEGORY_COLOR_SCHEME_CUSTOMIZATION),
        category(context, packageName, "ナビゲーションバーの色", CustomTabsService.CATEGORY_NAVBAR_COLOR_CUSTOMIZATION),
        category(context, packageName, "Trusted Web Activity", CustomTabsService.TRUSTED_WEB_ACTIVITY_CATEGORY),
        category(
            context,
            packageName,
            "Trusted Web Activity の全画面モード",
            CustomTabsService.CATEGORY_TRUSTED_WEB_ACTIVITY_IMMERSIVE_MODE,
        ),
        category(context, packageName, "Web Share Target", CustomTabsService.CATEGORY_WEB_SHARE_TARGET_V2),
    )

    private fun category(context: Context, packageName: String, label: String, category: String): Capability {
        val intent = Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION)
            .addCategory(category)
            .setPackage(packageName)
        val supported = context.packageManager.queryIntentServices(intent, 0).isNotEmpty()
        return Capability(label, category.substringAfterLast('.'), supported)
    }
}
