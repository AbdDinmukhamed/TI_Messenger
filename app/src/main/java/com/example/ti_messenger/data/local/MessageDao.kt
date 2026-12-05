package com.example.ti_messenger.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Insert suspend fun insert(message: MessageEntity): Long

    @Insert suspend fun insertAll(messages: List<MessageEntity>)

    @Query("SELECT * FROM messages WHERE contactId = :contactId ORDER BY id")
    fun getMessagesByContact(contactId: Int): Flow<List<MessageEntity>>

    @Query("SELECT * FROM messages ORDER BY id")
    fun getAllMessages(): Flow<List<MessageEntity>>

    @Query("SELECT COUNT(*) FROM messages WHERE contactId = :contactId")
    suspend fun count(contactId: Int): Int

    @Query("UPDATE messages SET text = :text WHERE id = :id")
    suspend fun updateText(id: Long, text: String)

    @Query("DELETE FROM messages WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM messages WHERE contactId = :contactId")
    suspend fun deleteByContact(contactId: Int)
}