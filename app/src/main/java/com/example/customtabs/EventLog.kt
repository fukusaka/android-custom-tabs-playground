package com.example.customtabs

import androidx.compose.runtime.mutableStateListOf

// Custom Tab 表示中に BroadcastReceiver が受けた操作も画面に出すため、プロセス単位で保持する
object EventLog {
    val events = mutableStateListOf<String>()

    fun add(event: String) {
        events.add(0, event)
    }
}
