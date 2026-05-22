package data


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// DAO for listing database operations
@Dao
interface ListingDao {

    // Save a new listing
    @Insert
    suspend fun insertListing(listing: Listing)

    // Get ALL listings
    @Query("SELECT * FROM listings")
    fun getAllListings(): Flow<List<Listing>>

    // Filter listings by location
    @Query("SELECT * FROM listings WHERE location = :location")
    fun getListingsByLocation(location: String): Flow<List<Listing>>

    // Filter listings by max price
    @Query("SELECT * FROM listings WHERE price <= :maxPrice")
    fun getListingsByPrice(maxPrice: Double): Flow<List<Listing>>

    // Filter by availability date
    @Query("SELECT * FROM listings WHERE availabilityDate <= :date")
    fun getListingsByDate(date: String): Flow<List<Listing>>

    // Get single listing by ID
    @Query("SELECT * FROM listings WHERE listingId = :listingId")
    suspend fun getListingById(listingId: Int): Listing?

    // Update listing status to Reserved
    @Query("UPDATE listings SET status = 'Reserved' WHERE listingId = :listingId")
    suspend fun reserveListing(listingId: Int)
}