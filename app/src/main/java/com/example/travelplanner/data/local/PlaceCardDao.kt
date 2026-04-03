package com.example.travelplanner.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.PlaceCardWithTags
import com.example.travelplanner.domain.model.PlaceWithTripCountAndTags
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaceCardDao {

    @Query("SELECT * FROM place_cards ORDER BY createdAt DESC")
    fun observeAllPlaces(): Flow<List<PlaceCard>>

    @Query(
        """
        SELECT p.* FROM place_cards p
        INNER JOIN trip_places tp ON p.id = tp.placeId
        WHERE tp.tripId = :tripId
        ORDER BY p.createdAt DESC
        """
    )
    fun observePlacesForTrip(tripId: Long): Flow<List<PlaceCard>>

    @Query(
        """
        SELECT * FROM place_cards
        WHERE id NOT IN (SELECT placeId FROM trip_places)
        ORDER BY createdAt DESC
        """
    )
    fun observeUnassignedPlaces(): Flow<List<PlaceCard>>

    @Query(
        """
        SELECT * FROM place_cards
        WHERE id NOT IN (SELECT placeId FROM trip_places WHERE tripId = :tripId)
        ORDER BY title COLLATE NOCASE ASC
        """
    )
    fun observePlacesNotInTrip(tripId: Long): Flow<List<PlaceCard>>

    @Transaction
    @Query(
        """
        SELECT place_cards.*,
            (SELECT COUNT(*) FROM trip_places tp WHERE tp.placeId = place_cards.id) AS tripCount
        FROM place_cards
        ORDER BY place_cards.createdAt DESC
        """
    )
    fun observeAllPlacesWithTripCountsAndTags(): Flow<List<PlaceWithTripCountAndTags>>

    @Transaction
    @Query(
        """
        SELECT p.* FROM place_cards p
        INNER JOIN trip_places tp ON p.id = tp.placeId
        WHERE tp.tripId = :tripId
        ORDER BY p.createdAt DESC
        """
    )
    fun observePlacesForTripWithTags(tripId: Long): Flow<List<PlaceCardWithTags>>

    @Query("SELECT * FROM place_cards WHERE id = :id")
    suspend fun getPlaceCard(id: Long): PlaceCard?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(card: PlaceCard): Long

    @Update
    suspend fun update(card: PlaceCard)

    @Delete
    suspend fun delete(card: PlaceCard)
}
