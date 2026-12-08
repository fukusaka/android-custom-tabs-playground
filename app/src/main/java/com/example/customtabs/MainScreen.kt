package com.example.customtabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onLaunch: (CustomTabOptions) -> Unit,
) {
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

            Text("ブラウザ", style = MaterialTheme.typography.titleSmall)
            if (viewModel.browsers.isEmpty()) {
                Text("Custom Tabs 対応ブラウザが見つかりません", style = MaterialTheme.typography.bodySmall)
            }
            viewModel.browsers.forEach { browser ->
                BrowserRow(
                    browser = browser,
                    selected = browser.packageName == viewModel.selectedBrowser,
                    onClick = { viewModel.selectBrowser(browser.packageName) },
                )
            }

            OutlinedTextField(
                value = viewModel.url,
                onValueChange = { viewModel.url = it },
                label = { Text("URL") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedButton(onClick = viewModel::prefetch, modifier = Modifier.fillMaxWidth()) {
                Text("プリフェッチ (mayLaunchUrl)")
            }
            FilledTonalButton(
                onClick = { viewModel.screen = Screen.OPTIONS },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("設定を選んで開く")
            }
            Preset.entries.forEach { preset ->
                Button(onClick = { onLaunch(preset.options) }, modifier = Modifier.fillMaxWidth()) {
                    Text("${preset.label}で開く")
                }
            }

            HorizontalDivider()
            Text("イベントログ", style = MaterialTheme.typography.titleSmall)
            EventLog.events.forEach { Text(it, style = MaterialTheme.typography.bodySmall) }
        }
    }
}

@Composable
private fun BrowserRow(browser: Browser, selected: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton),
    ) {
        RadioButton(selected = selected, onClick = null)
        Column(Modifier.padding(start = 8.dp)) {
            Text(browser.label)
            Text(browser.packageName, style = MaterialTheme.typography.bodySmall)
        }
    }
}
