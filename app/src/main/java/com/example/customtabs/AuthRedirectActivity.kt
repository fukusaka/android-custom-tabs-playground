package com.example.customtabs

import android.app.Activity
import android.content.Intent
import android.os.Bundle

// Auth Tab 非対応のブラウザは通常の Custom Tab で開くため、カスタムスキームへのリダイレクトはここに届く
class AuthRedirectActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AuthTab.onIntentFilterRedirect(intent.data)
        // CLEAR_TOP で上に積まれた Custom Tab を閉じる
        startActivity(
            Intent(this, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP),
        )
        finish()
    }
}
