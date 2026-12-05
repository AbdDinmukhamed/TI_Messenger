package com.example.ti_messenger.ui.contacts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ti_messenger.data.Contact
import com.example.ti_messenger.data.ContactsRepository
import com.example.ti_messenger.data.Message
import com.example.ti_messenger.data.MessagesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

class ContactsViewModel(repository: MessagesRepository) : ViewModel() {
    private val _contacts = MutableStateFlow(ContactsRepository.contacts)
    val contacts: StateFlow<List<Contact>> = _contacts.asStateFlow()

    val messagesByContact: StateFlow<Map<Int, List<Message>>> = repository
        .getAllMessagesByContact()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())
}