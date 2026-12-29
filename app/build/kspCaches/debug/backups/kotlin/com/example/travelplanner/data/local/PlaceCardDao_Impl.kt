package com.example.travelplanner.`data`.local

import androidx.collection.LongSparseArray
import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.room.util.recursiveFetchLongSparseArray
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.SQLiteStatement
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.PlaceCardWithTags
import com.example.travelplanner.domain.model.PlaceWithTripCountAndTags
import com.example.travelplanner.domain.model.Tag
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class PlaceCardDao_Impl(
  __db: RoomDatabase,
) : PlaceCardDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfPlaceCard: EntityInsertAdapter<PlaceCard>

  private val __deleteAdapterOfPlaceCard: EntityDeleteOrUpdateAdapter<PlaceCard>

  private val __updateAdapterOfPlaceCard: EntityDeleteOrUpdateAdapter<PlaceCard>
  init {
    this.__db = __db
    this.__insertAdapterOfPlaceCard = object : EntityInsertAdapter<PlaceCard>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `place_cards` (`id`,`title`,`websiteUrl`,`imageUrl`,`notes`,`category`,`address`,`cityName`,`stateOrRegion`,`country`,`isVisited`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: PlaceCard) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpWebsiteUrl: String? = entity.websiteUrl
        if (_tmpWebsiteUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpWebsiteUrl)
        }
        val _tmpImageUrl: String? = entity.imageUrl
        if (_tmpImageUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpImageUrl)
        }
        val _tmpNotes: String? = entity.notes
        if (_tmpNotes == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpNotes)
        }
        val _tmpCategory: String? = entity.category
        if (_tmpCategory == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpCategory)
        }
        val _tmpAddress: String? = entity.address
        if (_tmpAddress == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAddress)
        }
        val _tmpCityName: String? = entity.cityName
        if (_tmpCityName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpCityName)
        }
        val _tmpStateOrRegion: String? = entity.stateOrRegion
        if (_tmpStateOrRegion == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpStateOrRegion)
        }
        val _tmpCountry: String? = entity.country
        if (_tmpCountry == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpCountry)
        }
        val _tmp: Int = if (entity.isVisited) 1 else 0
        statement.bindLong(11, _tmp.toLong())
        statement.bindLong(12, entity.createdAt)
      }
    }
    this.__deleteAdapterOfPlaceCard = object : EntityDeleteOrUpdateAdapter<PlaceCard>() {
      protected override fun createQuery(): String = "DELETE FROM `place_cards` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaceCard) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfPlaceCard = object : EntityDeleteOrUpdateAdapter<PlaceCard>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `place_cards` SET `id` = ?,`title` = ?,`websiteUrl` = ?,`imageUrl` = ?,`notes` = ?,`category` = ?,`address` = ?,`cityName` = ?,`stateOrRegion` = ?,`country` = ?,`isVisited` = ?,`createdAt` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: PlaceCard) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.title)
        val _tmpWebsiteUrl: String? = entity.websiteUrl
        if (_tmpWebsiteUrl == null) {
          statement.bindNull(3)
        } else {
          statement.bindText(3, _tmpWebsiteUrl)
        }
        val _tmpImageUrl: String? = entity.imageUrl
        if (_tmpImageUrl == null) {
          statement.bindNull(4)
        } else {
          statement.bindText(4, _tmpImageUrl)
        }
        val _tmpNotes: String? = entity.notes
        if (_tmpNotes == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpNotes)
        }
        val _tmpCategory: String? = entity.category
        if (_tmpCategory == null) {
          statement.bindNull(6)
        } else {
          statement.bindText(6, _tmpCategory)
        }
        val _tmpAddress: String? = entity.address
        if (_tmpAddress == null) {
          statement.bindNull(7)
        } else {
          statement.bindText(7, _tmpAddress)
        }
        val _tmpCityName: String? = entity.cityName
        if (_tmpCityName == null) {
          statement.bindNull(8)
        } else {
          statement.bindText(8, _tmpCityName)
        }
        val _tmpStateOrRegion: String? = entity.stateOrRegion
        if (_tmpStateOrRegion == null) {
          statement.bindNull(9)
        } else {
          statement.bindText(9, _tmpStateOrRegion)
        }
        val _tmpCountry: String? = entity.country
        if (_tmpCountry == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpCountry)
        }
        val _tmp: Int = if (entity.isVisited) 1 else 0
        statement.bindLong(11, _tmp.toLong())
        statement.bindLong(12, entity.createdAt)
        statement.bindLong(13, entity.id)
      }
    }
  }

  public override suspend fun insert(card: PlaceCard): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfPlaceCard.insertAndReturnId(_connection, card)
    _result
  }

  public override suspend fun delete(card: PlaceCard): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfPlaceCard.handle(_connection, card)
  }

  public override suspend fun update(card: PlaceCard): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfPlaceCard.handle(_connection, card)
  }

  public override fun observeAllPlaces(): Flow<List<PlaceCard>> {
    val _sql: String = "SELECT * FROM place_cards ORDER BY createdAt DESC"
    return createFlow(__db, false, arrayOf("place_cards")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<PlaceCard> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observePlacesForTrip(tripId: Long): Flow<List<PlaceCard>> {
    val _sql: String = """
        |
        |        SELECT p.* FROM place_cards p
        |        INNER JOIN trip_places tp ON p.id = tp.placeId
        |        WHERE tp.tripId = ?
        |        ORDER BY p.createdAt DESC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("place_cards", "trip_places")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, tripId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<PlaceCard> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeUnassignedPlaces(): Flow<List<PlaceCard>> {
    val _sql: String = """
        |
        |        SELECT * FROM place_cards
        |        WHERE id NOT IN (SELECT placeId FROM trip_places)
        |        ORDER BY createdAt DESC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("place_cards", "trip_places")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<PlaceCard> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observePlacesNotInTrip(tripId: Long): Flow<List<PlaceCard>> {
    val _sql: String = """
        |
        |        SELECT * FROM place_cards
        |        WHERE id NOT IN (SELECT placeId FROM trip_places WHERE tripId = ?)
        |        ORDER BY title COLLATE NOCASE ASC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("place_cards", "trip_places")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, tripId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: MutableList<PlaceCard> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _item = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeAllPlacesWithTripCountsAndTags(): Flow<List<PlaceWithTripCountAndTags>> {
    val _sql: String = """
        |
        |        SELECT place_cards.*,
        |            (SELECT COUNT(*) FROM trip_places tp WHERE tp.placeId = place_cards.id) AS tripCount
        |        FROM place_cards
        |        ORDER BY place_cards.createdAt DESC
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("place_tags", "tags", "trip_places", "place_cards")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _columnIndexOfTripCount: Int = getColumnIndexOrThrow(_stmt, "tripCount")
        val _collectionTags: LongSparseArray<MutableList<Tag>> = LongSparseArray<MutableList<Tag>>()
        while (_stmt.step()) {
          val _tmpKey: Long
          _tmpKey = _stmt.getLong(_columnIndexOfId)
          if (!_collectionTags.containsKey(_tmpKey)) {
            _collectionTags.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_connection, _collectionTags)
        val _result: MutableList<PlaceWithTripCountAndTags> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceWithTripCountAndTags
          val _tmpTripCount: Int
          _tmpTripCount = _stmt.getLong(_columnIndexOfTripCount).toInt()
          val _tmpPlace: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _tmpPlace = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          val _tmpTagsCollection: MutableList<Tag>
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          _tmpTagsCollection = checkNotNull(_collectionTags.get(_tmpKey_1))
          _item = PlaceWithTripCountAndTags(_tmpPlace,_tmpTripCount,_tmpTagsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observePlacesForTripWithTags(tripId: Long): Flow<List<PlaceCardWithTags>> {
    val _sql: String = """
        |
        |        SELECT p.* FROM place_cards p
        |        INNER JOIN trip_places tp ON p.id = tp.placeId
        |        WHERE tp.tripId = ?
        |        ORDER BY p.createdAt DESC
        |        
        """.trimMargin()
    return createFlow(__db, true, arrayOf("place_tags", "tags", "place_cards", "trip_places")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, tripId)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _collectionTags: LongSparseArray<MutableList<Tag>> = LongSparseArray<MutableList<Tag>>()
        while (_stmt.step()) {
          val _tmpKey: Long
          _tmpKey = _stmt.getLong(_columnIndexOfId)
          if (!_collectionTags.containsKey(_tmpKey)) {
            _collectionTags.put(_tmpKey, mutableListOf())
          }
        }
        _stmt.reset()
        __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_connection, _collectionTags)
        val _result: MutableList<PlaceCardWithTags> = mutableListOf()
        while (_stmt.step()) {
          val _item: PlaceCardWithTags
          val _tmpPlace: PlaceCard
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _tmpPlace = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
          val _tmpTagsCollection: MutableList<Tag>
          val _tmpKey_1: Long
          _tmpKey_1 = _stmt.getLong(_columnIndexOfId)
          _tmpTagsCollection = checkNotNull(_collectionTags.get(_tmpKey_1))
          _item = PlaceCardWithTags(_tmpPlace,_tmpTagsCollection)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getPlaceCard(id: Long): PlaceCard? {
    val _sql: String = "SELECT * FROM place_cards WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfWebsiteUrl: Int = getColumnIndexOrThrow(_stmt, "websiteUrl")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "imageUrl")
        val _columnIndexOfNotes: Int = getColumnIndexOrThrow(_stmt, "notes")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfAddress: Int = getColumnIndexOrThrow(_stmt, "address")
        val _columnIndexOfCityName: Int = getColumnIndexOrThrow(_stmt, "cityName")
        val _columnIndexOfStateOrRegion: Int = getColumnIndexOrThrow(_stmt, "stateOrRegion")
        val _columnIndexOfCountry: Int = getColumnIndexOrThrow(_stmt, "country")
        val _columnIndexOfIsVisited: Int = getColumnIndexOrThrow(_stmt, "isVisited")
        val _columnIndexOfCreatedAt: Int = getColumnIndexOrThrow(_stmt, "createdAt")
        val _result: PlaceCard?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpWebsiteUrl: String?
          if (_stmt.isNull(_columnIndexOfWebsiteUrl)) {
            _tmpWebsiteUrl = null
          } else {
            _tmpWebsiteUrl = _stmt.getText(_columnIndexOfWebsiteUrl)
          }
          val _tmpImageUrl: String?
          if (_stmt.isNull(_columnIndexOfImageUrl)) {
            _tmpImageUrl = null
          } else {
            _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          }
          val _tmpNotes: String?
          if (_stmt.isNull(_columnIndexOfNotes)) {
            _tmpNotes = null
          } else {
            _tmpNotes = _stmt.getText(_columnIndexOfNotes)
          }
          val _tmpCategory: String?
          if (_stmt.isNull(_columnIndexOfCategory)) {
            _tmpCategory = null
          } else {
            _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          }
          val _tmpAddress: String?
          if (_stmt.isNull(_columnIndexOfAddress)) {
            _tmpAddress = null
          } else {
            _tmpAddress = _stmt.getText(_columnIndexOfAddress)
          }
          val _tmpCityName: String?
          if (_stmt.isNull(_columnIndexOfCityName)) {
            _tmpCityName = null
          } else {
            _tmpCityName = _stmt.getText(_columnIndexOfCityName)
          }
          val _tmpStateOrRegion: String?
          if (_stmt.isNull(_columnIndexOfStateOrRegion)) {
            _tmpStateOrRegion = null
          } else {
            _tmpStateOrRegion = _stmt.getText(_columnIndexOfStateOrRegion)
          }
          val _tmpCountry: String?
          if (_stmt.isNull(_columnIndexOfCountry)) {
            _tmpCountry = null
          } else {
            _tmpCountry = _stmt.getText(_columnIndexOfCountry)
          }
          val _tmpIsVisited: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsVisited).toInt()
          _tmpIsVisited = _tmp != 0
          val _tmpCreatedAt: Long
          _tmpCreatedAt = _stmt.getLong(_columnIndexOfCreatedAt)
          _result = PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  private fun __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_connection: SQLiteConnection, _map: LongSparseArray<MutableList<Tag>>) {
    if (_map.isEmpty()) {
      return
    }
    if (_map.size() > 999) {
      recursiveFetchLongSparseArray(_map, true) { _tmpMap ->
        __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_connection, _tmpMap)
      }
      return
    }
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT `tags`.`id` AS `id`,`tags`.`name` AS `name`,`tags`.`nameNormalized` AS `nameNormalized`,_junction.`placeId` FROM `place_tags` AS _junction INNER JOIN `tags` ON (_junction.`tagId` = `tags`.`id`) WHERE _junction.`placeId` IN (")
    val _inputSize: Int = _map.size()
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(")")
    val _sql: String = _stringBuilder.toString()
    val _stmt: SQLiteStatement = _connection.prepare(_sql)
    var _argIndex: Int = 1
    for (i in 0 until _map.size()) {
      val _item: Long = _map.keyAt(i)
      _stmt.bindLong(_argIndex, _item)
      _argIndex++
    }
    try {
      // _junction.placeId
      val _itemKeyIndex: Int = 3
      if (_itemKeyIndex == -1) {
        return
      }
      val _columnIndexOfId: Int = 0
      val _columnIndexOfName: Int = 1
      val _columnIndexOfNameNormalized: Int = 2
      while (_stmt.step()) {
        val _tmpKey: Long
        _tmpKey = _stmt.getLong(_itemKeyIndex)
        val _tmpRelation: MutableList<Tag>? = _map.get(_tmpKey)
        if (_tmpRelation != null) {
          val _item_1: Tag
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpNameNormalized: String
          _tmpNameNormalized = _stmt.getText(_columnIndexOfNameNormalized)
          _item_1 = Tag(_tmpId,_tmpName,_tmpNameNormalized)
          _tmpRelation.add(_item_1)
        }
      }
    } finally {
      _stmt.close()
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
