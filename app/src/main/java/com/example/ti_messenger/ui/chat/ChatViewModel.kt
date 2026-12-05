package com.example.ti_messenger.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ti_messenger.data.ChatUiState
import com.example.ti_messenger.data.MessagesRepository
import com.example.ti_messenger.data.ScrollPositions
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModel(private val repository: MessagesRepository) : ViewModel() {

    private val chatInfo = MutableStateFlow(ChatUiState())

    private val messages = chatInfo.map{it.id}.distinctUntilChanged().flatMapLatest{repository.getMessages(it)}

    val uiState: StateFlow<ChatUiState> = combine(chatInfo, messages) { info, history ->
        info.copy(messagesHistory = history)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ChatUiState())

    fun setChat(id: Int, profilePicture: Int, nickname: String) {
        val saved = ScrollPositions.scrollPositions[id]
        chatInfo.value = ChatUiState(
            id = id,
            profilePicture = profilePicture,
            nickname = nickname,
            scrollPos = saved ?: 0
        )
        if (saved == null) {
            viewModelScope.launch {
                val size = repository.count(id)
                ScrollPositions.scrollPositions[id] = size
                chatInfo.update { if (it.id == id) it.copy(scrollPos = size) else it }
            }
        }
    }

    fun sendMessage(message: String){
        if (message == "") return
        val chatId = chatInfo.value.id
        viewModelScope.launch {
            repository.send(chatId, message.trim(), currentTime())
            val size = repository.count(chatId)
            chatInfo.update { it.copy(scrollPos = size) }
        }
    }

    fun editMessage(id: Long, newText: String) {
        if (newText == "") return
        viewModelScope.launch { repository.edit(id, newText.trim()) }
    }

    fun deleteMessage(id: Long){
        viewModelScope.launch { repository.delete(id) }
    }

    fun clearMessages(){
        val chatId = chatInfo.value.id
        viewModelScope.launch { repository.clear(chatId) }
    }

    fun saveScrollPosition(id: Int, position: Int){
        ScrollPositions.scrollPositions[id] = position
    }

    fun currentTime(): String{
        val calendar = Calendar.getInstance()
        return "%02d:%02d".format(calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE))
    }
}