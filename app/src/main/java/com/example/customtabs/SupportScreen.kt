package com.example.customtabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun SupportScreen(
    browser: Browser?,
    capabilities: List<Capability>,
    observed: ObservedResults?,
    onTry: (CustomTabOptions) -> Unit,
    onOpenDoc: (String) -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        bottomBar = {
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) { Text("戻る") }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("対応状況", style = MaterialTheme.typography.headlineSmall)
            Text(browser?.let { "${it.label}（${it.packageName}）" } ?: "ブラウザが選ばれていません")

            Heading("ブラウザに問い合わせた結果")
            Text(
                "ブラウザが CustomTabsService に宣言している機能です。宣言がなくても動く機能や、宣言があっても一部しか動かない機能があります。",
                style = MaterialTheme.typography.bodySmall,
            )
            capabilities.forEach { capability ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Mark(
                        label = if (capability.supported) "宣言あり" else "宣言なし",
                        outcome = if (capability.supported) Outcome.WORKS else Outcome.IGNORED,
                    )
                    Column {
                        Text(capability.label)
                        Text(capability.api, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Heading("このサンプルで確かめた結果")
            Text(
                when {
                    observed == null ->
                        "このブラウザはまだ確かめていません。「試す」で開いて、反映されるかを見てください。"
                    observed.testedOn.packageName != browser?.packageName ->
                        "${observed.testedOn.label}（${observed.testedOn.packageName}）で確かめた結果です。" +
                            "派生版は新しい機能が先に入っていることがあるため、「試す」で開いて確かめてください。"
                    else ->
                        "問い合わせでは分からない機能を、実際に開いて確かめた結果です。ブラウザのバージョンによって変わることがあります。"
                },
                style = MaterialTheme.typography.bodySmall,
            )
            Feature.entries.forEach { feature ->
                val observation = observed?.observations?.get(feature) ?: Observation(Outcome.UNTESTED)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Mark(observation.outcome.label, observation.outcome)
                    Column(Modifier.weight(1f)) {
                        Text(feature.label)
                        if (observation.note.isNotEmpty()) {
                            Text(observation.note, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    TextButton(onClick = { onTry(feature.tryOptions) }) { Text("試す") }
                }
            }
            if (observed != null) {
                TextButton(onClick = { onOpenDoc(Docs.browser(observed.docPage)) }) {
                    Text("${observed.testedOn.label} の確認結果を詳しく見る")
                }
            } else {
                TextButton(onClick = { onOpenDoc(Docs.BROWSERS) }) { Text("ほかのブラウザの確認結果を見る") }
            }
        }
    }
}

// 押せない表示専用のため、Chip ではなく Surface で作る
@Composable
private fun Mark(label: String, outcome: Outcome) {
    val (container, content) = when (outcome) {
        Outcome.WORKS -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        // テーマの tertiary は error と見分けにくいため、琥珀色を直接指定する
        Outcome.PARTIAL -> Color(0xFFFFE08A) to Color(0xFF3D2E00)
        Outcome.IGNORED -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
        else -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        color = container,
        contentColor = content,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier
            .padding(end = 12.dp)
            .width(80.dp),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 6.dp),
        )
    }
}

@Composable
private fun Heading(text: String) {
    HorizontalDivider(Modifier.padding(top = 8.dp))
    Text(text, style = MaterialTheme.typography.titleMedium)
}
