package com.example.travelplanner.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.travelplanner.domain.model.Trip
import com.example.travelplanner.domain.model.TripWithPlaceCount
import kotlinx.coroutines.flow.Flow

@Dao
interface TripDao {

    @Query(
        """
        SELECT trips.*,
            (SELECT COUNT(*) FROM trip_places WHERE trip_places.tripId = trips.id) AS placeCount
        FROM trips
        ORDER BY trips.id DESC
        """
    )
    fun observeTripsWithPlaceCounts(): Flow<List<TripWithPlaceCount>>

    @Query("SELECT * FROM trips WHERE id = :id")
    fun observeTrip(id: Long): Flow<Trip?>

    @Query("SELECT COUNT(*) FROM trips")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(trip: Trip): Long

    @Update
    suspend fun update(trip: Trip)

    @Delete
    suspend fun delete(trip: Trip)

    @Query("DELETE FROM trips WHERE id = :tripId")
    suspend fun deleteById(tripId: Long)
}
