package com.example.ti_messenger.data.local

import android.database.sqlite.SQLiteDatabase
import androidx.core.content.contentValuesOf
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.ti_messenger.data.DemoMessagesRepository

object SeedCallback: RoomDatabase.Callback(){
    override fun onCreate(db: SupportSQLiteDatabase){
        DemoMessagesRepository.messageHistory.forEach{ (contactId, messages) ->
            messages.forEach{ message ->
                db.insert(
                    table = "messages",
                    conflictAlgorithm = SQLiteDatabase.CONFLICT_NONE,
                    values = contentValuesOf(
                        "contactId" to contactId,
                        "text" to message.text,
                        "time" to message.time,
                        "userId" to message.userId
                    )
                )
            }
        }
    }
}