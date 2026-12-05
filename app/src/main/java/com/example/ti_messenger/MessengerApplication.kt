package com.example.ti_messenger

import android.app.Application
import androidx.room.Room
import com.example.ti_messenger.data.MessagesRepository
import com.example.ti_messenger.data.UserPreferencesRepository
import com.example.ti_messenger.data.local.MessengerDatabase
import com.example.ti_messenger.data.local.SeedCallback

class MessengerApplication: Application(){
    val userPreferencesRepository by lazy { UserPreferencesRepository(this) }

    val messagesRepository by lazy {
        val db = Room.databaseBuilder(this, MessengerDatabase::class.java, "messenger.db").addCallback(SeedCallback).build()
        MessagesRepository(db.messageDao())
    }
}