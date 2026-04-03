package com.example.travelplanner.data.repository

import com.example.travelplanner.data.local.TravelDatabase
import com.example.travelplanner.domain.linkpreview.LinkPreviewResult
import com.example.travelplanner.domain.linkpreview.LinkPreviewService
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.PlaceCardWithTags
import com.example.travelplanner.domain.model.PlaceWithTripCountAndTags
import com.example.travelplanner.domain.model.Tag
import com.example.travelplanner.domain.model.Trip
import com.example.travelplanner.domain.model.TripPlaceCrossRef
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class TravelRepository(
    private val database: TravelDatabase,
    private val linkPreviewService: LinkPreviewService
) {

    private val tripDao = database.tripDao()
    private val placeCardDao = database.placeCardDao()
    private val tripPlaceDao = database.tripPlaceDao()
    private val tagDao = database.tagDao()

    fun observeTripsWithPlaceCounts() = tripDao.observeTripsWithPlaceCounts()

    suspend fun insertTrip(trip: Trip): Long = tripDao.insert(trip)

    suspend fun updateTrip(trip: Trip) = tripDao.update(trip)

    suspend fun deleteTrip(trip: Trip) = tripDao.delete(trip)

    /**
     * Deletes a trip and its [trip_places] links only.
     * [PlaceCard] rows are never deleted; places become unassigned for this trip.
     * Join rows are removed explicitly, then the trip row; [TripPlaceCrossRef] also uses
     * ON DELETE CASCADE on [Trip] as a safety net.
     */
    suspend fun deleteTripById(tripId: Long) {
        tripPlaceDao.deleteAllForTrip(tripId)
        tripDao.deleteById(tripId)
    }

    fun observeTrip(tripId: Long): Flow<Trip?> = tripDao.observeTrip(tripId)

    fun observeAllPlaces(): Flow<List<PlaceCard>> = placeCardDao.observeAllPlaces()

    fun observeAllPlacesWithTripCountsAndTags(): Flow<List<PlaceWithTripCountAndTags>> =
        placeCardDao.observeAllPlacesWithTripCountsAndTags()

    fun observePlacesForTripWithTags(tripId: Long): Flow<List<PlaceCardWithTags>> =
        placeCardDao.observePlacesForTripWithTags(tripId)

    fun searchTags(needle: String): Flow<List<Tag>> {
        val n = Tag.normalize(needle)
        if (n.isEmpty()) return flowOf(emptyList())
        return tagDao.observeTagsMatchingNeedle(n)
    }

    suspend fun getTagsForPlace(placeId: Long): List<Tag> = tagDao.getTagsForPlace(placeId)

    /**
     * Inserts or returns existing tag by normalized name (trim, case, whitespace).
     */
    suspend fun getOrCreateTag(displayName: String): Tag {
        val trimmed = displayName.trim()
        val norm = Tag.normalize(trimmed)
        require(norm.isNotEmpty()) { "Tag name is empty" }
        tagDao.getByNormalizedName(norm)?.let { return it }
        return try {
            val id = tagDao.insert(Tag(name = trimmed, nameNormalized = norm))
            tagDao.getById(id)!!
        } catch (_: Exception) {
            tagDao.getByNormalizedName(norm)!!
        }
    }

    suspend fun replaceTagsForPlace(placeId: Long, tagIds: List<Long>) {
        tagDao.replaceTagsForPlace(placeId, tagIds)
    }

    fun observeUnassignedPlaces(): Flow<List<PlaceCard>> =
        placeCardDao.observeUnassignedPlaces()

    fun observePlacesForTrip(tripId: Long): Flow<List<PlaceCard>> =
        placeCardDao.observePlacesForTrip(tripId)

    fun observePlacesNotInTrip(tripId: Long): Flow<List<PlaceCard>> =
        placeCardDao.observePlacesNotInTrip(tripId)

    suspend fun getPlaceCard(id: Long): PlaceCard? = placeCardDao.getPlaceCard(id)

    suspend fun insertPlaceCard(card: PlaceCard): Long = placeCardDao.insert(card)

    suspend fun updatePlaceCard(card: PlaceCard) = placeCardDao.update(card)

    suspend fun deletePlaceCard(card: PlaceCard) = placeCardDao.delete(card)

    suspend fun addPlaceToTrip(placeId: Long, tripId: Long) {
        tripPlaceDao.insert(TripPlaceCrossRef(tripId = tripId, placeId = placeId))
    }

    suspend fun removePlaceFromTrip(placeId: Long, tripId: Long) {
        tripPlaceDao.deleteLink(tripId = tripId, placeId = placeId)
    }

    suspend fun countTripsForPlace(placeId: Long): Int =
        tripPlaceDao.countTripsForPlace(placeId)

    suspend fun fetchLinkPreview(url: String): LinkPreviewResult =
        linkPreviewService.fetchPreview(url)

    suspend fun seedIfEmpty() {
        if (tripDao.count() > 0) return

        val june1 = java.time.LocalDate.of(2025, 6, 1)
            .atStartOfDay(java.time.ZoneOffset.UTC)
            .toInstant().toEpochMilli()
        val june15 = java.time.LocalDate.of(2025, 6, 15)
            .atStartOfDay(java.time.ZoneOffset.UTC)
            .toInstant().toEpochMilli()

        val tripId = tripDao.insert(
            Trip(
                name = "Chicago June Trip",
                startDate = june1,
                endDate = june15
            )
        )

        val pizzaImg =
            "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=800&q=80"
        val riverImg =
            "https://images.unsplash.com/photo-1496564203457-11bb12075d90?w=800&q=80"
        val skydeckImg =
            "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?w=800&q=80"

        placeCardDao.insert(
            PlaceCard(
                title = "Coffee shop bookmark",
                websiteUrl = "https://example.com",
                imageUrl = null,
                notes = "Save ideas here before you add them to a trip.",
                category = null,
                address = null,
                cityName = "Portland",
                stateOrRegion = "OR",
                country = "USA",
                isVisited = false
            )
        )

        val louId = placeCardDao.insert(
            PlaceCard(
                title = "Lou Malnati's",
                websiteUrl = "https://www.loumalnatis.com/",
                imageUrl = pizzaImg,
                notes = "Deep dish on the agenda — book ahead on weekends.",
                category = "Food",
                address = "Multiple locations, Chicago",
                cityName = "Chicago",
                stateOrRegion = "IL",
                country = "USA",
                isVisited = false
            )
        )
        tripPlaceDao.insert(TripPlaceCrossRef(tripId = tripId, placeId = louId))

        val riverId = placeCardDao.insert(
            PlaceCard(
                title = "Chicago Riverwalk",
                websiteUrl = "https://www.chicago.gov/city/en/depts/dca/supp_info/chicago_riverwalk.html",
                imageUrl = riverImg,
                notes = "Evening stroll; good photo spots near Michigan Ave.",
                category = "Outdoors",
                address = "Chicago River, downtown",
                cityName = "Chicago",
                stateOrRegion = "IL",
                country = "USA",
                isVisited = false
            )
        )
        tripPlaceDao.insert(TripPlaceCrossRef(tripId = tripId, placeId = riverId))

        val skyId = placeCardDao.insert(
            PlaceCard(
                title = "Skydeck Chicago",
                websiteUrl = "https://theskydeck.com/",
                imageUrl = skydeckImg,
                notes = "Willis Tower glass ledge — arrive early to beat lines.",
                category = "Activity",
                address = "233 S Wacker Dr, Chicago",
                cityName = "Chicago",
                stateOrRegion = "IL",
                country = "USA",
                isVisited = false
            )
        )
        tripPlaceDao.insert(TripPlaceCrossRef(tripId = tripId, placeId = skyId))

        val madisonId = placeCardDao.insert(
            PlaceCard(
                title = "State Street & Capitol area",
                websiteUrl = "https://visitmadison.com/",
                imageUrl = riverImg,
                notes = "Short side trip — farmers market Saturday mornings.",
                category = null,
                address = "Madison, WI",
                cityName = "Madison",
                stateOrRegion = "WI",
                country = "USA",
                isVisited = false
            )
        )
        tripPlaceDao.insert(TripPlaceCrossRef(tripId = tripId, placeId = madisonId))
    }
}
