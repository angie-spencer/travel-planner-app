package com.example.travelplanner.domain.model

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trips")
data class Trip(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val startDate: Long? = null,
    val endDate: Long? = null
)

data class TripWithPlaceCount(
    @Embedded val trip: Trip,
    @ColumnInfo(name = "placeCount") val placeCount: Int
)
