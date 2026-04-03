package com.example.travelplanner.domain.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Locale

@Entity(
    tableName = "tags",
    indices = [Index(value = ["nameNormalized"], unique = true)]
)
data class Tag(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    /** Display text (first-seen casing preserved when reasonable). */
    val name: String,
    /** Normalized for uniqueness and search: trim, lowercase, collapse internal whitespace. */
    val nameNormalized: String
) {
    companion object {
        fun normalize(input: String): String {
            return input.trim().lowercase(Locale.US).replace(Regex("\\s+"), " ")
        }
    }
}
