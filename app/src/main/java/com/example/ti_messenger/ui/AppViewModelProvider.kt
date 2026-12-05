package com.example.ti_messenger.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ti_messenger.MessengerApplication
import com.example.ti_messenger.ui.chat.ChatViewModel
import com.example.ti_messenger.ui.contacts.ContactsViewModel
import com.example.ti_messenger.ui.settings.SettingsViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer { ChatViewModel(app().messagesRepository) }
        initializer { ContactsViewModel(app().messagesRepository) }
        initializer { SettingsViewModel(app().userPreferencesRepository) }
    }
}

private fun CreationExtras.app() = this[APPLICATION_KEY] as MessengerApplication