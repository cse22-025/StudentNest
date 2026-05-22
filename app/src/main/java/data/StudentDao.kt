package data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

// DAO for student database operations
@Dao
interface StudentDao {

    // Save a new student to database
    @Insert
    suspend fun insertStudent(student: Student)

    // Find a student by username and password for login
    @Query("SELECT * FROM students WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): Student?

    // Check if username already exists
    @Query("SELECT * FROM students WHERE username = :username")
    suspend fun getStudentByUsername(username: String): Student?

    // Get student by ID
    @Query("SELECT * FROM students WHERE studentId = :studentId")
    suspend fun getStudentById(studentId: Int): Student?
}