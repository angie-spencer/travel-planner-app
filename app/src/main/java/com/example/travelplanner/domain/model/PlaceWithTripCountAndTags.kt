package com.example.travelplanner.domain.model

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation

data class PlaceWithTripCountAndTags(
    @Embedded val place: PlaceCard,
    @ColumnInfo(name = "tripCount") val tripCount: Int,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        entity = Tag::class,
        associateBy = Junction(
            value = PlaceTagCrossRef::class,
            parentColumn = "placeId",
            entityColumn = "tagId"
        )
    )
    val tags: List<Tag>
)
