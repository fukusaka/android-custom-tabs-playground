package com.example.customtabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** [AuthTabIntent.Builder][androidx.browser.auth.AuthTabIntent.Builder] の設定を選んで Auth Tab を開く。 */
@Composable
fun AuthOptionsScreen(
    options: AuthTabOptions,
    onOptionsChange: (AuthTabOptions) -> Unit,
    onLaunch: () -> Unit,
    onBack: () -> Unit,
) {
    val o = options
    val set = onOptionsChange

    Scaffold(
        bottomBar = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                OutlinedButton(onClick = onBack, modifier = Modifier.weight(1f)) { Text("戻る") }
                OutlinedButton(onClick = { set(AuthTabOptions()) }, modifier = Modifier.weight(1f)) { Text("リセット") }
                Button(onClick = onLaunch, modifier = Modifier.weight(1.5f)) { Text("この設定で開く") }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text("Auth Tab の設定を選んで開く", style = MaterialTheme.typography.headlineSmall)
            Text(
                "ログイン役のページ：${BuildConfig.AUTH_BASE_URL}/auth/",
                style = MaterialTheme.typography.bodySmall,
            )
            AuthResultCard(AuthTab.lastAttempt, Modifier.padding(top = 8.dp))

            Section("戻り先")
            ChoiceRow("リダイレクト", o.redirect) { set(o.copy(redirect = it)) }

            Section("ツールバー")
            SwitchRow("閉じるアイコンを差し替え", o.customCloseIcon) { set(o.copy(customCloseIcon = it)) }

            Section("配色")
            ChoiceRow("配色モード", o.colorScheme) { set(o.copy(colorScheme = it)) }
            ChoiceRow("ツールバー色", o.toolbarColor) { set(o.copy(toolbarColor = it)) }
            ChoiceRow("ツールバー色（ダーク時）", o.darkToolbarColor) { set(o.copy(darkToolbarColor = it)) }
            ChoiceRow("ナビゲーションバー色", o.navigationBarColor) { set(o.copy(navigationBarColor = it)) }
            ChoiceRow("ナビゲーションバー区切り線色", o.navigationBarDividerColor) {
                set(o.copy(navigationBarDividerColor = it))
            }

            Section("挙動")
            ChoiceRow("履歴を残さない (Ephemeral)", o.ephemeral) { set(o.copy(ephemeral = it)) }
            SwitchRow("セッションを使う（ナビゲーションをログに出す）", o.useSession) { set(o.copy(useSession = it)) }
        }
    }
}
