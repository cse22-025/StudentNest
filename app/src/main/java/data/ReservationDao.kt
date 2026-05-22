package data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO for reservation database operations
@Dao
interface ReservationDao {

    // Save a new reservation after payment
    @Insert
    suspend fun insertReservation(reservation: Reservation)

    // Get all reservations for a specific student
    @Query("SELECT * FROM reservations WHERE studentId = :studentId")
    fun getReservationsByStudent(studentId: Int): Flow<List<Reservation>>

    // Check if a listing is already reserved
    @Query("SELECT * FROM reservations WHERE listingId = :listingId")
    suspend fun getReservationByListing(listingId: Int): Reservation?
}