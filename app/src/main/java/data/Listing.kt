package data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Database table for accommodation listings
@Entity(tableName = "listings")
data class Listing(

    // Primary key - auto generates unique ID
    @PrimaryKey(autoGenerate = true)
    val listingId: Int = 0,

    // Title of the listing
    val title: String,

    // Monthly rent in Botswana Pula
    val price: Double,

    // Area in Gaborone
    val location: String,

    // Type of accommodation - Room, Flat, House
    val type: String,

    // Amenities like WiFi, Water, Electricity
    val amenities: String,

    // Date the room becomes available
    val availabilityDate: String,

    // Deposit amount in Pula
    val depositAmount: Double,

    // Image file name
    val image: String,

    // Available or Reserved
    val status: String = "Available"
)