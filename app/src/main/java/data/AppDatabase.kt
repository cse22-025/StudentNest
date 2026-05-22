package data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// Tells Room about all our tables and version number
@Database(
    entities = [Student::class, Listing::class,
        Reservation::class, Chat::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Connect each DAO
    abstract fun studentDao(): StudentDao
    abstract fun listingDao(): ListingDao
    abstract fun reservationDao(): ReservationDao
    abstract fun chatDao(): ChatDao

    companion object {
        // Only one instance of database exists at a time
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "studentnest_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}