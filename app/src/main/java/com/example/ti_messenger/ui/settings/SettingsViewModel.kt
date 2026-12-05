package com.example.ti_messenger.ui.settings

import android.net.Uri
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

    val userName: StateFlow<String> = prefs.userName.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "Anon")
    val phoneNumber: StateFlow<String> = prefs.phoneNumber.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "+7 777 77 77 7777")
    val bio: StateFlow<String> = prefs.bio.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "Hello, I'm working on TI messenger")

    val profilePic: StateFlow<String?> = prefs.profilePic.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun toggleDarkTheme() {
        viewModelScope.launch { prefs.setDarkTheme(!darkTheme.value) }
    }
    fun setThemeNumber(id: Int) {
        viewModelScope.launch { prefs.setThemeNumber(id) }
    }
    fun setUserName(value: String) {
        viewModelScope.launch { prefs.setUserName(value) }
    }
    fun setPhoneNumber(value: String) {
        viewModelScope.launch { prefs.setPhoneNumber(value) }
    }
    fun setBio(value: String) {
        viewModelScope.launch { prefs.setBio(value) }
    }

    fun setProfilePic(uri: Uri) {
        viewModelScope.launch { prefs.saveProfilePic(uri) }
    }
}