package data
import androidx.room.Entity
import androidx.room.PrimaryKey

// Database table for room reservations
@Entity(tableName = "reservations")
data class Reservation(

    // Primary key
    @PrimaryKey(autoGenerate = true)
    val reservationId: Int = 0,

    // Links to which student made the reservation
    val studentId: Int,

    // Links to which listing was reserved
    val listingId: Int,

    // Amount paid as deposit
    val depositAmount: Double,

    // Generated receipt number e.g. RCP-2026-001
    val receiptNumber: String,

    // Date reservation was made
    val reservationDate: String,

    // Always "Confirmed" after payment
    val status: String = "Confirmed"
)