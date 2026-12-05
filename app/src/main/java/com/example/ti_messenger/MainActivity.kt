package com.example.ti_messenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ti_messenger.ui.AppViewModelProvider
import com.example.ti_messenger.ui.settings.SettingsViewModel
import com.example.ti_messenger.ui.theme.TI_MessengerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsViewModel: SettingsViewModel = viewModel(factory = AppViewModelProvider.Factory)
            val darkTheme = settingsViewModel.darkTheme.collectAsStateWithLifecycle()

            TI_MessengerTheme(darkTheme = darkTheme.value) {
                MessengerApp(onThemeSwitch = settingsViewModel::toggleDarkTheme)
            }
        }
    }
}

