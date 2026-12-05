package com.example.ti_messenger.data

import com.example.ti_messenger.data.local.MessageDao
import com.example.ti_messenger.data.local.MessageEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MessagesRepository(private val dao: MessageDao){

    fun getMessages(contactId: Int): Flow<List<Message>> =
        dao.getMessagesByContact(contactId).map{ list ->
            list.map{ messageEntity ->
                Message(text = messageEntity.text, time = messageEntity.time, userId = messageEntity.userId, id = messageEntity.id)
            }
        }

    fun getAllMessagesByContact(): Flow<Map<Int, List<Message>>> =
        dao.getAllMessages().map{ list ->
            list.groupBy(
                { messageEntity ->
                    messageEntity.contactId },
                { messageEntity ->
                    Message(text = messageEntity.text, time = messageEntity.time, userId = messageEntity.userId, id = messageEntity.id) }
            )
        }

    suspend fun send(contactId: Int, text: String, time: String){
        dao.insert(MessageEntity(contactId = contactId, text = text, time = time, userId = 0))
    }

    suspend fun edit(id: Long, newText: String) = dao.updateText(id, newText)

    suspend fun delete(id: Long) = dao.deleteById(id)

    suspend fun clear(contactId: Int) = dao.deleteByContact(contactId)

    suspend fun count(contactId: Int) = dao.count(contactId)
}