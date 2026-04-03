package com.example.travelplanner.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.PlaceTagCrossRef
import com.example.travelplanner.domain.model.Tag
import com.example.travelplanner.domain.model.Trip
import com.example.travelplanner.domain.model.TripPlaceCrossRef

@Database(
    entities = [
        Trip::class,
        PlaceCard::class,
        TripPlaceCrossRef::class,
        Tag::class,
        PlaceTagCrossRef::class
    ],
    version = 3,
    exportSchema = false
)
abstract class TravelDatabase : RoomDatabase() {

    abstract fun tripDao(): TripDao
    abstract fun placeCardDao(): PlaceCardDao
    abstract fun tripPlaceDao(): TripPlaceDao
    abstract fun tagDao(): TagDao

    companion object {
        @Volatile
        private var INSTANCE: TravelDatabase? = null

        fun getInstance(context: Context): TravelDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?:                 Room.databaseBuilder(
                    context.applicationContext,
                    TravelDatabase::class.java,
                    "travel_planner.db"
                )
                    // v3: tags + place_tags; bump schema — early MVP uses destructive rebuild on migration.
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
