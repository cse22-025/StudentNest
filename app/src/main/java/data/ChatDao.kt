package data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO for chat database operations
@Dao
interface ChatDao {

    // Save a new message
    @Insert
    suspend fun insertMessage(chat: Chat)

    // Get all messages between student and landlord
    @Query("SELECT * FROM chats WHERE studentId = :studentId AND landlordId = :landlordId")
    fun getMessages(studentId: Int, landlordId: Int): Flow<List<Chat>>
}