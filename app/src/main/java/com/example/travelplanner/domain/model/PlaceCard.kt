package com.example.travelplanner.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "place_cards")
data class PlaceCard(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val websiteUrl: String? = null,
    val imageUrl: String? = null,
    val notes: String? = null,
    val category: String? = null,
    val address: String? = null,
    val cityName: String? = null,
    val stateOrRegion: String? = null,
    val country: String? = null,
    val isVisited: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
