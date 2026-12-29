package com.example.travelplanner.`data`.local

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.travelplanner.domain.model.PlaceTagCrossRef
import com.example.travelplanner.domain.model.Tag
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TagDao_Impl(
  __db: RoomDatabase,
) : TagDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTag: EntityInsertAdapter<Tag>

  private val __insertAdapterOfPlaceTagCrossRef: EntityInsertAdapter<PlaceTagCrossRef>
  init {
    this.__db = __db
    this.__insertAdapterOfTag = object : EntityInsertAdapter<Tag>() {
      protected override fun createQuery(): String = "INSERT OR ABORT INTO `tags` (`id`,`name`,`nameNormalized`) VALUES (nullif(?, 0),?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Tag) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        statement.bindText(3, entity.nameNormalized)
      }
    }
    this.__insertAdapterOfPlaceTagCrossRef = object : EntityInsertAdapter<PlaceTagCrossRef>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `place_tags` (`placeId`,`tagId`) VALUES (?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaceTagCrossRef) {
        statement.bindLong(1, entity.placeId)
        statement.bindLong(2, entity.tagId)
      }
    }
  }

  public override suspend fun insert(tag: Tag): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfTag.insertAndReturnId(_connection, tag)
    _result
  }

  public override suspend fun insertLink(crossRef: PlaceTagCrossRef): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfPlaceTagCrossRef.insert(_connection, crossRef)
  }

  public override suspend fun replaceTagsForPlace(placeId: Long, tagIds: List<Long>): Unit = performInTransactionSuspending(__db) {
    super@TagDao_Impl.replaceTagsForPlace(placeId, tagIds)
  }

  public override suspend fun getById(id: Long): Tag? {
    val _sql: String = "SELECT * FROM tags WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfNameNormalized: Int = getColumnIndexOrThrow(_stmt, "nameNormalized")
        val _result: Tag?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _result = Tag(_tmpId,_tmpName,_tmpNameNormalized)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getByNormalizedName(normalized: String): Tag? {
    val _sql: String = "SELECT * FROM tags WHERE nameNormalized = ? LIMIT 1"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, normalized)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfNameNormalized: Int = getColumnIndexOrThrow(_stmt, "nameNormalized")
        val _result: Tag?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _result = Tag(_tmpId,_tmpName,_tmpNameNormalized)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeTagsMatchingNeedle(needle: String): Flow<List<Tag>> {
    val _sql: String = """
        |
        |        SELECT * FROM tags
        |        WHERE nameNormalized LIKE '%' || ? || '%'
        |        ORDER BY name ASC
        |        LIMIT 50
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("tags")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, needle)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfNameNormalized: Int = getColumnIndexOrThrow(_stmt, "nameNormalized")
        val _result: MutableList<Tag> = mutableListOf()
        while (_stmt.step()) {
          val _item: Tag
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _item = Tag(_tmpId,_tmpName,_tmpNameNormalized)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeTagsForPlace(placeId: Long): Flow<List<Tag>> {
    val _sql: String = """
        |
        |        SELECT t.* FROM tags t
        |        INNER JOIN place_tags pt ON t.id = pt.tagId
        |        WHERE pt.placeId = ?
        |        ORDER BY t.name ASC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("tags", "place_tags")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, placeId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfNameNormalized: Int = getColumnIndexOrThrow(_stmt, "nameNormalized")
        val _result: MutableList<Tag> = mutableListOf()
        while (_stmt.step()) {
          val _item: Tag
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _item = Tag(_tmpId,_tmpName,_tmpNameNormalized)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTagsForPlace(placeId: Long): List<Tag> {
    val _sql: String = """
        |
        |        SELECT t.* FROM tags t
        |        INNER JOIN place_tags pt ON t.id = pt.tagId
        |        WHERE pt.placeId = ?
        |        ORDER BY t.name ASC
        |        
        """.trimMargin()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, placeId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfNameNormalized: Int = getColumnIndexOrThrow(_stmt, "nameNormalized")
        val _result: MutableList<Tag> = mutableListOf()
        while (_stmt.step()) {
          val _item: Tag
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _item = Tag(_tmpId,_tmpName,_tmpNameNormalized)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearTagsForPlace(placeId: Long) {
    val _sql: String = "DELETE FROM place_tags WHERE placeId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, placeId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
