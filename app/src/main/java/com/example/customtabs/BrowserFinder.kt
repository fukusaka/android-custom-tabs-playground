package com.example.customtabs

import android.content.Context
import android.content.Intent
import androidx.browser.customtabs.CustomTabsClient
import androidx.browser.customtabs.CustomTabsService

data class Browser(val packageName: String, val label: String)

object BrowserFinder {

    fun findCustomTabsBrowsers(context: Context): List<Browser> {
        val pm = context.packageManager
        return pm.queryIntentServices(Intent(CustomTabsService.ACTION_CUSTOM_TABS_CONNECTION), 0)
            .map { it.serviceInfo.packageName }
            .distinct()
            .map { pkg -> Browser(pkg, pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString()) }
    }

    /** 既定ブラウザが Custom Tabs に対応していればそれを、なければ対応ブラウザのいずれかを返す。 */
    fun defaultPackage(context: Context): String? = CustomTabsClient.getPackageName(context, null)
}
