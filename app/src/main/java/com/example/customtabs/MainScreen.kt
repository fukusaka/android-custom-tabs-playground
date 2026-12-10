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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onLaunch: (CustomTabOptions) -> Unit,
    onLaunchAuth: (AuthTabOptions) -> Unit,
    onOpenDoc: (String) -> Unit,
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
            Text("Custom Tabs Playground", style = MaterialTheme.typography.headlineSmall)

            var showPicker by rememberSaveable { mutableStateOf(false) }
            val selected = viewModel.browsers.find { it.packageName == viewModel.selectedBrowser }
            OutlinedCard(
                onClick = {
                    viewModel.refreshBrowsers()
                    showPicker = true
                },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("ブラウザ（タップして変更）", style = MaterialTheme.typography.labelMedium)
                    Text(selected?.label ?: "Custom Tabs 対応ブラウザが見つかりません")
                    selected?.let { Text(it.packageName, style = MaterialTheme.typography.bodySmall) }
                }
            }
            if (showPicker) {
                BrowserPickerDialog(
                    browsers = viewModel.browsers,
                    selectedPackage = viewModel.selectedBrowser,
                    onSelect = {
                        viewModel.selectBrowser(it)
                        showPicker = false
                    },
                    onDismiss = { showPicker = false },
                )
            }

            OutlinedButton(
                onClick = { viewModel.screen = Screen.SUPPORT },
                enabled = viewModel.selectedBrowser != null,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("このブラウザの対応状況")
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
            FilledTonalButton(
                onClick = { viewModel.screen = Screen.AUTH_OPTIONS },
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Auth Tab の設定を選んで開く")
            }
            AuthRedirect.entries.forEach { redirect ->
                OutlinedButton(
                    onClick = { onLaunchAuth(AuthTabOptions(redirect = redirect)) },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Auth Tab で開く（${redirect.label}で戻る）")
                }
            }
            AuthResultCard(AuthTab.lastAttempt)

            HorizontalDivider()
            Text("ドキュメント", style = MaterialTheme.typography.titleSmall)
            Row {
                TextButton(onClick = { onOpenDoc(Docs.README) }) { Text("README") }
                TextButton(onClick = { onOpenDoc(Docs.BROWSERS) }) { Text("ブラウザごとの確認結果") }
            }

            HorizontalDivider()
            Text("イベントログ", style = MaterialTheme.typography.titleSmall)
            EventLog.events.forEach { Text(it, style = MaterialTheme.typography.bodySmall) }
        }
    }
}

@Composable
private fun BrowserPickerDialog(
    browsers: List<Browser>,
    selectedPackage: String?,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("ブラウザを選択") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                if (browsers.isEmpty()) Text("見つかりません")
                browsers.forEach { browser ->
                    BrowserRow(
                        browser = browser,
                        selected = browser.packageName == selectedPackage,
                        onClick = { onSelect(browser.packageName) },
                    )
                }
            }
        },
        confirmButton = {},
        dismissButton = { TextButton(onClick = onDismiss) { Text("閉じる") } },
    )
}

@Composable
private fun BrowserRow(browser: Browser, selected: Boolean, onClick: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .selectable(selected = selected, onClick = onClick, role = Role.RadioButton)
            .padding(vertical = 8.dp),
    ) {
        RadioButton(selected = selected, onClick = null)
        Column(Modifier.padding(start = 8.dp)) {
            Text(browser.label)
            Text(browser.packageName, style = MaterialTheme.typography.bodySmall)
        }
    }
}
