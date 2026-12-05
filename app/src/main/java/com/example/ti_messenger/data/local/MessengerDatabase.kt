package com.example.ti_messenger.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [MessageEntity::class], version = 1, exportSchema = false)
abstract class MessengerDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao
}