package data

    import androidx.room.Entity
    import androidx.room.PrimaryKey

    // This annotation tells Room this is a database table
    @Entity(tableName = "students")
    data class Student(

        // Primary key - auto generates unique ID for each student
        @PrimaryKey(autoGenerate = true)
        val studentId: Int = 0,

        // Student's full name
        val name: String,

        // Student's phone number
        val phoneNumber: String,

        // Student's national ID
        val idNumber: String,

        // Login username
        val username: String,

        // Login password
        val password: String
    )