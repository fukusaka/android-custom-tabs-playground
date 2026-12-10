package com.example.customtabs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** 直近に開いた Auth Tab が、どのブラウザでどう開き、どう戻ってきたかをまとめて出す。 */
@Composable
fun AuthResultCard(attempt: AuthAttempt?, modifier: Modifier = Modifier) {
    if (attempt == null) return
    OutlinedCard(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("直近の Auth Tab", style = MaterialTheme.typography.titleSmall)
            Text(attempt.summary, style = MaterialTheme.typography.bodyMedium)

            val opened = when (attempt.authTabSupported) {
                true -> "Auth Tab に対応（Auth Tab で開く）"
                false -> "Auth Tab に非対応（通常の Custom Tab で開く）"
                null -> "ブラウザを選んでいないため不明"
            }
            Item("ブラウザ", "${attempt.browserPackage ?: "既定"}：$opened")
            Item("戻り先", "${attempt.redirect.label}（${attempt.redirectUri}）")
            if (attempt.usedSession) Item("セッション", "使った")
            Item("戻り方", attempt.returnedVia?.label ?: "なし")
            Item("結果コード", attempt.resultCode ?: "まだ届いていない")
            attempt.returnedUri?.let { Item("戻った URL", it) }
            attempt.stateCheck?.let { Item("state の照合", it) }
        }
    }
}

@Composable
private fun Item(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(value, style = MaterialTheme.typography.bodySmall)
    }
}
