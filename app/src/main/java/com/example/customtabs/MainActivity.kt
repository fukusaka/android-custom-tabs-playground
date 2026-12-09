package com.example.customtabs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.remember

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                when (viewModel.screen) {
                    Screen.MAIN -> MainScreen(
                        viewModel = viewModel,
                        onLaunch = { viewModel.launch(this, it) },
                        onOpenDoc = { viewModel.openDoc(this, it) },
                    )
                    Screen.OPTIONS -> {
                        BackHandler { viewModel.screen = Screen.MAIN }
                        OptionsScreen(
                            options = viewModel.options,
                            onOptionsChange = { viewModel.options = it },
                            onLaunch = { viewModel.launch(this, viewModel.options) },
                            onBack = { viewModel.screen = Screen.MAIN },
                        )
                    }
                    Screen.SUPPORT -> {
                        BackHandler { viewModel.screen = Screen.MAIN }
                        val browser = viewModel.browsers.find { it.packageName == viewModel.selectedBrowser }
                        SupportScreen(
                            browser = browser,
                            capabilities = remember(browser) { viewModel.capabilities() },
                            observed = ObservedSupport.of(browser?.packageName),
                            onTry = { viewModel.launch(this, it) },
                            onOpenDoc = { viewModel.openDoc(this, it) },
                            onBack = { viewModel.screen = Screen.MAIN },
                        )
                    }
                }
            }
        }
    }
}
