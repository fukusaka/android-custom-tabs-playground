package com.example.customtabs

import android.content.Context
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.browser.customtabs.CustomTabsSession
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri

private typealias Launch = (Context, Uri, CustomTabsSession?) -> Unit

private val LAUNCHERS: List<Pair<String, Launch>> = listOf(
    "シンプルに開く" to CustomTabLauncher::launchSimple,
    "カスタマイズして開く" to CustomTabLauncher::launchCustomized,
    "ダーク配色で開く" to CustomTabLauncher::launchDark,
    "下部ツールバー付きで開く" to CustomTabLauncher::launchWithSecondaryToolbar,
    "下部シート (Partial) で開く" to CustomTabLauncher::launchBottomSheet,
    "サイドシート (Partial) で開く" to CustomTabLauncher::launchSideSheet,
    "履歴を残さず開く (Ephemeral)" to CustomTabLauncher::launchEphemeral,
)

class MainActivity : ComponentActivity() {

    private lateinit var connector: CustomTabsConnector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        connector = CustomTabsConnector(applicationContext, EventLog::add)

        setContent {
            MaterialTheme {
                CustomTabsScreen(
                    browserPackage = connector.browserPackage,
                    events = EventLog.events,
                    onPrefetch = { connector.mayLaunchUrl(it.toUri()) },
                    onLaunch = { launch, url -> launch(this, url.toUri(), connector.session) },
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        connector.bind()
    }

    override fun onStop() {
        super.onStop()
        connector.unbind()
    }
}

@Composable
private fun CustomTabsScreen(
    browserPackage: String?,
    events: List<String>,
    onPrefetch: (String) -> Unit,
    onLaunch: (Launch, String) -> Unit,
) {
    var url by rememberSaveable { mutableStateOf("https://developer.chrome.com/docs/android/custom-tabs") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Custom Tabs Sample", style = MaterialTheme.typography.headlineSmall)
            Text("ブラウザ: ${browserPackage ?: "非対応"}", style = MaterialTheme.typography.bodySmall)

            OutlinedTextField(
                value = url,
                onValueChange = { url = it },
                label = { Text("URL") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedButton(onClick = { onPrefetch(url) }, modifier = Modifier.fillMaxWidth()) {
                Text("プリフェッチ (mayLaunchUrl)")
            }
            LAUNCHERS.forEach { (label, launch) ->
                Button(onClick = { onLaunch(launch, url) }, modifier = Modifier.fillMaxWidth()) {
                    Text(label)
                }
            }

            HorizontalDivider()
            Text("イベントログ", style = MaterialTheme.typography.titleSmall)
            events.forEach { Text(it, style = MaterialTheme.typography.bodySmall) }
        }
    }
}
