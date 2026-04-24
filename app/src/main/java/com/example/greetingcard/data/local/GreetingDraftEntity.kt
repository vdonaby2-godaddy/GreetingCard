package com.example.greetingcard.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "greeting_draft")
data class GreetingDraftEntity(
    @PrimaryKey val id: Int = SINGLE_ROW_ID,
    val recipientName: String,
    val message: String,
    val updatedAtMillis: Long,
) {
    companion object {
        const val SINGLE_ROW_ID = 1
    }
}
