package com.example.customtabs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {

    private val events = mutableStateListOf<String>()
    private lateinit var connector: CustomTabsConnector

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        connector = CustomTabsConnector(applicationContext) { events.add(0, it) }

        setContent {
            MaterialTheme {
                CustomTabsScreen(
                    browserPackage = connector.browserPackage,
                    events = events,
                    onPrefetch = { connector.mayLaunchUrl(it.toUri()) },
                    onLaunchSimple = { CustomTabLauncher.launchSimple(this, it.toUri(), connector.session) },
                    onLaunchCustomized = { CustomTabLauncher.launchCustomized(this, it.toUri(), connector.session) },
                    onLaunchPartial = { CustomTabLauncher.launchPartial(this, it.toUri(), connector.session) },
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
    onLaunchSimple: (String) -> Unit,
    onLaunchCustomized: (String) -> Unit,
    onLaunchPartial: (String) -> Unit,
) {
    var url by rememberSaveable { mutableStateOf("https://developer.chrome.com/docs/android/custom-tabs") }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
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
            Button(onClick = { onLaunchSimple(url) }, modifier = Modifier.fillMaxWidth()) {
                Text("シンプルに開く")
            }
            Button(onClick = { onLaunchCustomized(url) }, modifier = Modifier.fillMaxWidth()) {
                Text("カスタマイズして開く")
            }
            Button(onClick = { onLaunchPartial(url) }, modifier = Modifier.fillMaxWidth()) {
                Text("Partial Custom Tab で開く")
            }

            HorizontalDivider()
            Text("イベントログ", style = MaterialTheme.typography.titleSmall)
            LazyColumn {
                items(events) { Text(it, style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}
