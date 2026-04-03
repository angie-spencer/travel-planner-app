package com.example.travelplanner.domain.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "place_tags",
    primaryKeys = ["placeId", "tagId"],
    foreignKeys = [
        ForeignKey(
            entity = PlaceCard::class,
            parentColumns = ["id"],
            childColumns = ["placeId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Tag::class,
            parentColumns = ["id"],
            childColumns = ["tagId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("placeId"),
        Index("tagId")
    ]
)
data class PlaceTagCrossRef(
    val placeId: Long,
    val tagId: Long
)
