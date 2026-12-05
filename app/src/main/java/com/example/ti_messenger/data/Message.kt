package com.example.ti_messenger.data

data class Message(
    val text: String,
    val time: String,
    val userId: Int,
    val id: Long = 0
)