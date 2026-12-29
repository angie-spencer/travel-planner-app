package com.example.travelplanner.`data`.local

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TravelDatabase_Impl : TravelDatabase() {
  private val _tripDao: Lazy<TripDao> = lazy {
    TripDao_Impl(this)
  }

  private val _placeCardDao: Lazy<PlaceCardDao> = lazy {
    PlaceCardDao_Impl(this)
  }

  private val _tripPlaceDao: Lazy<TripPlaceDao> = lazy {
    TripPlaceDao_Impl(this)
  }

  private val _tagDao: Lazy<TagDao> = lazy {
    TagDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(3, "f7ff150903e322e001254e31cae40b22", "c06182709cb7f6897dd4acffa3196de2") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `trips` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `startDate` INTEGER, `endDate` INTEGER)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `place_cards` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `websiteUrl` TEXT, `imageUrl` TEXT, `notes` TEXT, `category` TEXT, `address` TEXT, `cityName` TEXT, `stateOrRegion` TEXT, `country` TEXT, `isVisited` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `trip_places` (`tripId` INTEGER NOT NULL, `placeId` INTEGER NOT NULL, PRIMARY KEY(`tripId`, `placeId`), FOREIGN KEY(`tripId`) REFERENCES `trips`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`placeId`) REFERENCES `place_cards`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_trip_places_tripId` ON `trip_places` (`tripId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_trip_places_placeId` ON `trip_places` (`placeId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `tags` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `nameNormalized` TEXT NOT NULL)")
        connection.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_tags_nameNormalized` ON `tags` (`nameNormalized`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `place_tags` (`placeId` INTEGER NOT NULL, `tagId` INTEGER NOT NULL, PRIMARY KEY(`placeId`, `tagId`), FOREIGN KEY(`placeId`) REFERENCES `place_cards`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`tagId`) REFERENCES `tags`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_place_tags_placeId` ON `place_tags` (`placeId`)")
        connection.execSQL("CREATE INDEX IF NOT EXISTS `index_place_tags_tagId` ON `place_tags` (`tagId`)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f7ff150903e322e001254e31cae40b22')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `trips`")
        connection.execSQL("DROP TABLE IF EXISTS `place_cards`")
        connection.execSQL("DROP TABLE IF EXISTS `trip_places`")
        connection.execSQL("DROP TABLE IF EXISTS `tags`")
        connection.execSQL("DROP TABLE IF EXISTS `place_tags`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsTrips: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsTrips.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTrips.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTrips.put("startDate", TableInfo.Column("startDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTrips.put("endDate", TableInfo.Column("endDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysTrips: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesTrips: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoTrips: TableInfo = TableInfo("trips", _columnsTrips, _foreignKeysTrips, _indicesTrips)
        val _existingTrips: TableInfo = read(connection, "trips")
        if (!_infoTrips.equals(_existingTrips)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |trips(com.example.travelplanner.domain.model.Trip).
              | Expected:
              |""".trimMargin() + _infoTrips + """
              |
              | Found:
              |""".trimMargin() + _existingTrips)
        }
        val _columnsPlaceCards: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaceCards.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("title", TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("websiteUrl", TableInfo.Column("websiteUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("imageUrl", TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("notes", TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("category", TableInfo.Column("category", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("address", TableInfo.Column("address", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("cityName", TableInfo.Column("cityName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("stateOrRegion", TableInfo.Column("stateOrRegion", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("country", TableInfo.Column("country", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("isVisited", TableInfo.Column("isVisited", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceCards.put("createdAt", TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaceCards: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesPlaceCards: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoPlaceCards: TableInfo = TableInfo("place_cards", _columnsPlaceCards, _foreignKeysPlaceCards, _indicesPlaceCards)
        val _existingPlaceCards: TableInfo = read(connection, "place_cards")
        if (!_infoPlaceCards.equals(_existingPlaceCards)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |place_cards(com.example.travelplanner.domain.model.PlaceCard).
              | Expected:
              |""".trimMargin() + _infoPlaceCards + """
              |
              | Found:
              |""".trimMargin() + _existingPlaceCards)
        }
        val _columnsTripPlaces: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsTripPlaces.put("tripId", TableInfo.Column("tripId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTripPlaces.put("placeId", TableInfo.Column("placeId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysTripPlaces: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysTripPlaces.add(TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION", listOf("tripId"), listOf("id")))
        _foreignKeysTripPlaces.add(TableInfo.ForeignKey("place_cards", "CASCADE", "NO ACTION", listOf("placeId"), listOf("id")))
        val _indicesTripPlaces: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesTripPlaces.add(TableInfo.Index("index_trip_places_tripId", false, listOf("tripId"), listOf("ASC")))
        _indicesTripPlaces.add(TableInfo.Index("index_trip_places_placeId", false, listOf("placeId"), listOf("ASC")))
        val _infoTripPlaces: TableInfo = TableInfo("trip_places", _columnsTripPlaces, _foreignKeysTripPlaces, _indicesTripPlaces)
        val _existingTripPlaces: TableInfo = read(connection, "trip_places")
        if (!_infoTripPlaces.equals(_existingTripPlaces)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |trip_places(com.example.travelplanner.domain.model.TripPlaceCrossRef).
              | Expected:
              |""".trimMargin() + _infoTripPlaces + """
              |
              | Found:
              |""".trimMargin() + _existingTripPlaces)
        }
        val _columnsTags: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsTags.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTags.put("name", TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsTags.put("nameNormalized", TableInfo.Column("nameNormalized", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysTags: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesTags: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesTags.add(TableInfo.Index("index_tags_nameNormalized", true, listOf("nameNormalized"), listOf("ASC")))
        val _infoTags: TableInfo = TableInfo("tags", _columnsTags, _foreignKeysTags, _indicesTags)
        val _existingTags: TableInfo = read(connection, "tags")
        if (!_infoTags.equals(_existingTags)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |tags(com.example.travelplanner.domain.model.Tag).
              | Expected:
              |""".trimMargin() + _infoTags + """
              |
              | Found:
              |""".trimMargin() + _existingTags)
        }
        val _columnsPlaceTags: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsPlaceTags.put("placeId", TableInfo.Column("placeId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsPlaceTags.put("tagId", TableInfo.Column("tagId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysPlaceTags: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysPlaceTags.add(TableInfo.ForeignKey("place_cards", "CASCADE", "NO ACTION", listOf("placeId"), listOf("id")))
        _foreignKeysPlaceTags.add(TableInfo.ForeignKey("tags", "CASCADE", "NO ACTION", listOf("tagId"), listOf("id")))
        val _indicesPlaceTags: MutableSet<TableInfo.Index> = mutableSetOf()
        _indicesPlaceTags.add(TableInfo.Index("index_place_tags_placeId", false, listOf("placeId"), listOf("ASC")))
        _indicesPlaceTags.add(TableInfo.Index("index_place_tags_tagId", false, listOf("tagId"), listOf("ASC")))
        val _infoPlaceTags: TableInfo = TableInfo("place_tags", _columnsPlaceTags, _foreignKeysPlaceTags, _indicesPlaceTags)
        val _existingPlaceTags: TableInfo = read(connection, "place_tags")
        if (!_infoPlaceTags.equals(_existingPlaceTags)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |place_tags(com.example.travelplanner.domain.model.PlaceTagCrossRef).
              | Expected:
              |""".trimMargin() + _infoPlaceTags + """
              |
              | Found:
              |""".trimMargin() + _existingPlaceTags)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "trips", "place_cards", "trip_places", "tags", "place_tags")
  }

  public override fun clearAllTables() {
    super.performClear(true, "trips", "place_cards", "trip_places", "tags", "place_tags")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(TripDao::class, TripDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(PlaceCardDao::class, PlaceCardDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(TripPlaceDao::class, TripPlaceDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(TagDao::class, TagDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun tripDao(): TripDao = _tripDao.value

  public override fun placeCardDao(): PlaceCardDao = _placeCardDao.value

  public override fun tripPlaceDao(): TripPlaceDao = _tripPlaceDao.value

  public override fun tagDao(): TagDao = _tagDao.value
}
