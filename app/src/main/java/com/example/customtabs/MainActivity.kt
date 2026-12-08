package com.example.customtabs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme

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
                }
            }
        }
    }
}
