package com.example.ti_messenger.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ti_messenger.data.UserPreferencesRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val prefs: UserPreferencesRepository): ViewModel(){

    val darkTheme: StateFlow<Boolean> = prefs.darkTheme.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)
    val themeNumber: StateFlow<Int> = prefs.themeNumber.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)
    fun toggleDarkTheme() {
        viewModelScope.launch { prefs.setDarkTheme(!darkTheme.value) }
    }
    fun setThemeNumber(id: Int) {
        viewModelScope.launch { prefs.setThemeNumber(id) }
    }
}