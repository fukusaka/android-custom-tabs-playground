package com.example.customtabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun OptionsScreen(
    options: CustomTabOptions,
    onOptionsChange: (CustomTabOptions) -> Unit,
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
                OutlinedButton(onClick = { set(CustomTabOptions()) }, modifier = Modifier.weight(1f)) { Text("リセット") }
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
            Text("設定を選んで開く", style = MaterialTheme.typography.headlineSmall)

            Text("プリセットから始める", style = MaterialTheme.typography.labelLarge)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Preset.entries.forEach { AssistChip(onClick = { set(it.options) }, label = { Text(it.label) }) }
            }

            Section("ツールバー")
            ChoiceRow("タイトル表示", o.showTitle) { set(o.copy(showTitle = it)) }
            ChoiceRow("スクロールで URL バーを隠す", o.urlBarHiding) { set(o.copy(urlBarHiding = it)) }
            ChoiceRow("共有ボタン", o.shareState) { set(o.copy(shareState = it)) }
            SwitchRow("閉じるアイコンを差し替え", o.customCloseIcon) { set(o.copy(customCloseIcon = it)) }
            ChoiceRow("閉じるボタンの位置", o.closeButtonPosition) { set(o.copy(closeButtonPosition = it)) }
            ChoiceRow("閉じるボタン", o.closeButtonEnabled) { set(o.copy(closeButtonEnabled = it)) }
            SwitchRow("アクションボタン（URL をコピー）", o.actionButton) { set(o.copy(actionButton = it)) }
            ChoiceRow("ブックマークボタン", o.bookmarksButton) { set(o.copy(bookmarksButton = it)) }
            ChoiceRow("ダウンロードボタン", o.downloadButton) { set(o.copy(downloadButton = it)) }
            ChoiceRow("ブラウザで開くボタン", o.openInBrowserState) { set(o.copy(openInBrowserState = it)) }

            Section("配色")
            ChoiceRow("配色モード", o.colorScheme) { set(o.copy(colorScheme = it)) }
            ChoiceRow("ツールバー色", o.toolbarColor) { set(o.copy(toolbarColor = it)) }
            ChoiceRow("ツールバー色（ダーク時）", o.darkToolbarColor) { set(o.copy(darkToolbarColor = it)) }
            ChoiceRow("ナビゲーションバー色", o.navigationBarColor) { set(o.copy(navigationBarColor = it)) }
            ChoiceRow("ナビゲーションバー区切り線色", o.navigationBarDividerColor) { set(o.copy(navigationBarDividerColor = it)) }
            ChoiceRow("下部ツールバー色", o.secondaryToolbarColor) { set(o.copy(secondaryToolbarColor = it)) }

            Section("メニュー・追加 UI")
            SwitchRow("メニュー項目（ログに記録）", o.menuItem) { set(o.copy(menuItem = it)) }
            SwitchRow("下部ツールバー", o.secondaryToolbar) { set(o.copy(secondaryToolbar = it)) }
            SwitchRow("下部ツールバーの上スワイプ", o.secondaryToolbarSwipeUp) { set(o.copy(secondaryToolbarSwipeUp = it)) }
            SwitchRow("リンク長押しメニューに項目を追加", o.contentAction) { set(o.copy(contentAction = it)) }
            SwitchRow("開閉アニメーション", o.customAnimations) { set(o.copy(customAnimations = it)) }

            Section("Partial Custom Tab")
            ChoiceRow("表示形式", o.sheet) { set(o.copy(sheet = it)) }
            ChoiceRow("高さの変更", o.heightResize) { set(o.copy(heightResize = it)) }
            ChoiceRow("ツールバーの角丸", o.cornerRadius) { set(o.copy(cornerRadius = it)) }
            ChoiceRow("裏のアプリを操作可能にする", o.backgroundInteraction) { set(o.copy(backgroundInteraction = it)) }
            ChoiceRow("サイドシートになる画面幅", o.sideSheetBreakpoint) { set(o.copy(sideSheetBreakpoint = it)) }
            ChoiceRow("サイドシートの位置", o.sideSheetPosition) { set(o.copy(sideSheetPosition = it)) }
            ChoiceRow("サイドシートの装飾", o.sideSheetDecoration) { set(o.copy(sideSheetDecoration = it)) }
            ChoiceRow("サイドシートの角丸", o.sideSheetCorners) { set(o.copy(sideSheetCorners = it)) }
            ChoiceRow("サイドシートの最大化", o.sideSheetMaximization) { set(o.copy(sideSheetMaximization = it)) }

            Section("挙動")
            ChoiceRow("履歴を残さない (Ephemeral)", o.ephemeral) { set(o.copy(ephemeral = it)) }
            ChoiceRow("アプリの身元をページに伝える", o.shareIdentity) { set(o.copy(shareIdentity = it)) }
            ChoiceRow("Instant Apps", o.instantApps) { set(o.copy(instantApps = it)) }
            ChoiceRow("外部アプリへの受け渡しを既定ハンドラに任せる", o.sendToExternalDefaultHandler) {
                set(o.copy(sendToExternalDefaultHandler = it))
            }
            ChoiceRow("初回の遷移でブラウザ外に出ることを許可", o.initialNavigationAllowedToLeaveBrowser) {
                set(o.copy(initialNavigationAllowedToLeaveBrowser = it))
            }
            ChoiceRow("翻訳先の言語", o.translateLocale) { set(o.copy(translateLocale = it)) }
            SwitchRow("現在のネットワークに固定 (setNetwork)", o.bindToActiveNetwork) { set(o.copy(bindToActiveNetwork = it)) }
            SwitchRow("セッションを使う", o.useSession) { set(o.copy(useSession = it)) }
        }
    }
}

@Composable
internal fun Section(title: String) {
    HorizontalDivider(Modifier.padding(top = 12.dp))
    Text(title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 4.dp))
}

@Composable
internal inline fun <reified T> ChoiceRow(
    label: String,
    selected: T,
    crossinline onSelect: (T) -> Unit,
) where T : Enum<T>, T : Choice {
    Column {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            enumValues<T>().forEach { choice ->
                FilterChip(
                    selected = choice == selected,
                    onClick = { onSelect(choice) },
                    label = { Text(choice.label) },
                )
            }
        }
    }
}

@Composable
internal fun SwitchRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
