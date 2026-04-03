package com.example.travelplanner.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.travelplanner.domain.model.PlaceTagCrossRef
import com.example.travelplanner.domain.model.Tag
import kotlinx.coroutines.flow.Flow

@Dao
interface TagDao {

    @Query("SELECT * FROM tags WHERE id = :id")
    suspend fun getById(id: Long): Tag?

    @Query("SELECT * FROM tags WHERE nameNormalized = :normalized LIMIT 1")
    suspend fun getByNormalizedName(normalized: String): Tag?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(tag: Tag): Long

    /**
     * Case-insensitive partial match on normalized name (e.g. %query%).
     */
    @Query(
        """
        SELECT * FROM tags
        WHERE nameNormalized LIKE '%' || :needle || '%'
        ORDER BY name ASC
        LIMIT 50
        """
    )
    fun observeTagsMatchingNeedle(needle: String): Flow<List<Tag>>

    @Query(
        """
        SELECT t.* FROM tags t
        INNER JOIN place_tags pt ON t.id = pt.tagId
        WHERE pt.placeId = :placeId
        ORDER BY t.name ASC
        """
    )
    fun observeTagsForPlace(placeId: Long): Flow<List<Tag>>

    @Query(
        """
        SELECT t.* FROM tags t
        INNER JOIN place_tags pt ON t.id = pt.tagId
        WHERE pt.placeId = :placeId
        ORDER BY t.name ASC
        """
    )
    suspend fun getTagsForPlace(placeId: Long): List<Tag>

    @Query("DELETE FROM place_tags WHERE placeId = :placeId")
    suspend fun clearTagsForPlace(placeId: Long)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLink(crossRef: PlaceTagCrossRef)

    @Transaction
    suspend fun replaceTagsForPlace(placeId: Long, tagIds: List<Long>) {
        clearTagsForPlace(placeId)
        for (tagId in tagIds) {
            insertLink(PlaceTagCrossRef(placeId = placeId, tagId = tagId))
        }
    }
}
