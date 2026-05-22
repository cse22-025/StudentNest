package data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Database table for chat messages
@Entity(tableName = "chats")
data class Chat(

    // Primary key
    @PrimaryKey(autoGenerate = true)
    val messageId: Int = 0,

    // Which student sent the message
    val studentId: Int,

    // Which landlord received the message
    val landlordId: Int,

    // The actual message content
    val message: String,

    // When the message was sent
    val dateSent: String
)