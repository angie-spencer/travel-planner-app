package com.example.travelplanner.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.travelplanner.domain.model.TripPlaceCrossRef

@Dao
interface TripPlaceDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(ref: TripPlaceCrossRef)

    @Query("DELETE FROM trip_places WHERE tripId = :tripId AND placeId = :placeId")
    suspend fun deleteLink(tripId: Long, placeId: Long)

    /** Removes all place links for a trip (call before deleting the trip row, or rely on FK CASCADE). */
    @Query("DELETE FROM trip_places WHERE tripId = :tripId")
    suspend fun deleteAllForTrip(tripId: Long)

    @Query("SELECT COUNT(*) FROM trip_places WHERE placeId = :placeId")
    suspend fun countTripsForPlace(placeId: Long): Int
}
