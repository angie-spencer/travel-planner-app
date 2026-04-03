package com.example.travelplanner.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TravelDatabase_Impl extends TravelDatabase {
  private volatile TripDao _tripDao;

  private volatile PlaceCardDao _placeCardDao;

  private volatile TripPlaceDao _tripPlaceDao;

  private volatile TagDao _tagDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(3) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `trips` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `startDate` INTEGER, `endDate` INTEGER)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `place_cards` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `websiteUrl` TEXT, `imageUrl` TEXT, `notes` TEXT, `category` TEXT, `address` TEXT, `cityName` TEXT, `stateOrRegion` TEXT, `country` TEXT, `isVisited` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `trip_places` (`tripId` INTEGER NOT NULL, `placeId` INTEGER NOT NULL, PRIMARY KEY(`tripId`, `placeId`), FOREIGN KEY(`tripId`) REFERENCES `trips`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`placeId`) REFERENCES `place_cards`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trip_places_tripId` ON `trip_places` (`tripId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trip_places_placeId` ON `trip_places` (`placeId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `tags` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `nameNormalized` TEXT NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_tags_nameNormalized` ON `tags` (`nameNormalized`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `place_tags` (`placeId` INTEGER NOT NULL, `tagId` INTEGER NOT NULL, PRIMARY KEY(`placeId`, `tagId`), FOREIGN KEY(`placeId`) REFERENCES `place_cards`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`tagId`) REFERENCES `tags`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_place_tags_placeId` ON `place_tags` (`placeId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_place_tags_tagId` ON `place_tags` (`tagId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f7ff150903e322e001254e31cae40b22')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `trips`");
        db.execSQL("DROP TABLE IF EXISTS `place_cards`");
        db.execSQL("DROP TABLE IF EXISTS `trip_places`");
        db.execSQL("DROP TABLE IF EXISTS `tags`");
        db.execSQL("DROP TABLE IF EXISTS `place_tags`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsTrips = new HashMap<String, TableInfo.Column>(4);
        _columnsTrips.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("startDate", new TableInfo.Column("startDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrips.put("endDate", new TableInfo.Column("endDate", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTrips = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTrips = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTrips = new TableInfo("trips", _columnsTrips, _foreignKeysTrips, _indicesTrips);
        final TableInfo _existingTrips = TableInfo.read(db, "trips");
        if (!_infoTrips.equals(_existingTrips)) {
          return new RoomOpenHelper.ValidationResult(false, "trips(com.example.travelplanner.domain.model.Trip).\n"
                  + " Expected:\n" + _infoTrips + "\n"
                  + " Found:\n" + _existingTrips);
        }
        final HashMap<String, TableInfo.Column> _columnsPlaceCards = new HashMap<String, TableInfo.Column>(12);
        _columnsPlaceCards.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("websiteUrl", new TableInfo.Column("websiteUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("category", new TableInfo.Column("category", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("address", new TableInfo.Column("address", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("cityName", new TableInfo.Column("cityName", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("stateOrRegion", new TableInfo.Column("stateOrRegion", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("country", new TableInfo.Column("country", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("isVisited", new TableInfo.Column("isVisited", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceCards.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlaceCards = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPlaceCards = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPlaceCards = new TableInfo("place_cards", _columnsPlaceCards, _foreignKeysPlaceCards, _indicesPlaceCards);
        final TableInfo _existingPlaceCards = TableInfo.read(db, "place_cards");
        if (!_infoPlaceCards.equals(_existingPlaceCards)) {
          return new RoomOpenHelper.ValidationResult(false, "place_cards(com.example.travelplanner.domain.model.PlaceCard).\n"
                  + " Expected:\n" + _infoPlaceCards + "\n"
                  + " Found:\n" + _existingPlaceCards);
        }
        final HashMap<String, TableInfo.Column> _columnsTripPlaces = new HashMap<String, TableInfo.Column>(2);
        _columnsTripPlaces.put("tripId", new TableInfo.Column("tripId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTripPlaces.put("placeId", new TableInfo.Column("placeId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTripPlaces = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysTripPlaces.add(new TableInfo.ForeignKey("trips", "CASCADE", "NO ACTION", Arrays.asList("tripId"), Arrays.asList("id")));
        _foreignKeysTripPlaces.add(new TableInfo.ForeignKey("place_cards", "CASCADE", "NO ACTION", Arrays.asList("placeId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesTripPlaces = new HashSet<TableInfo.Index>(2);
        _indicesTripPlaces.add(new TableInfo.Index("index_trip_places_tripId", false, Arrays.asList("tripId"), Arrays.asList("ASC")));
        _indicesTripPlaces.add(new TableInfo.Index("index_trip_places_placeId", false, Arrays.asList("placeId"), Arrays.asList("ASC")));
        final TableInfo _infoTripPlaces = new TableInfo("trip_places", _columnsTripPlaces, _foreignKeysTripPlaces, _indicesTripPlaces);
        final TableInfo _existingTripPlaces = TableInfo.read(db, "trip_places");
        if (!_infoTripPlaces.equals(_existingTripPlaces)) {
          return new RoomOpenHelper.ValidationResult(false, "trip_places(com.example.travelplanner.domain.model.TripPlaceCrossRef).\n"
                  + " Expected:\n" + _infoTripPlaces + "\n"
                  + " Found:\n" + _existingTripPlaces);
        }
        final HashMap<String, TableInfo.Column> _columnsTags = new HashMap<String, TableInfo.Column>(3);
        _columnsTags.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTags.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTags.put("nameNormalized", new TableInfo.Column("nameNormalized", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTags = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTags = new HashSet<TableInfo.Index>(1);
        _indicesTags.add(new TableInfo.Index("index_tags_nameNormalized", true, Arrays.asList("nameNormalized"), Arrays.asList("ASC")));
        final TableInfo _infoTags = new TableInfo("tags", _columnsTags, _foreignKeysTags, _indicesTags);
        final TableInfo _existingTags = TableInfo.read(db, "tags");
        if (!_infoTags.equals(_existingTags)) {
          return new RoomOpenHelper.ValidationResult(false, "tags(com.example.travelplanner.domain.model.Tag).\n"
                  + " Expected:\n" + _infoTags + "\n"
                  + " Found:\n" + _existingTags);
        }
        final HashMap<String, TableInfo.Column> _columnsPlaceTags = new HashMap<String, TableInfo.Column>(2);
        _columnsPlaceTags.put("placeId", new TableInfo.Column("placeId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlaceTags.put("tagId", new TableInfo.Column("tagId", "INTEGER", true, 2, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlaceTags = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysPlaceTags.add(new TableInfo.ForeignKey("place_cards", "CASCADE", "NO ACTION", Arrays.asList("placeId"), Arrays.asList("id")));
        _foreignKeysPlaceTags.add(new TableInfo.ForeignKey("tags", "CASCADE", "NO ACTION", Arrays.asList("tagId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesPlaceTags = new HashSet<TableInfo.Index>(2);
        _indicesPlaceTags.add(new TableInfo.Index("index_place_tags_placeId", false, Arrays.asList("placeId"), Arrays.asList("ASC")));
        _indicesPlaceTags.add(new TableInfo.Index("index_place_tags_tagId", false, Arrays.asList("tagId"), Arrays.asList("ASC")));
        final TableInfo _infoPlaceTags = new TableInfo("place_tags", _columnsPlaceTags, _foreignKeysPlaceTags, _indicesPlaceTags);
        final TableInfo _existingPlaceTags = TableInfo.read(db, "place_tags");
        if (!_infoPlaceTags.equals(_existingPlaceTags)) {
          return new RoomOpenHelper.ValidationResult(false, "place_tags(com.example.travelplanner.domain.model.PlaceTagCrossRef).\n"
                  + " Expected:\n" + _infoPlaceTags + "\n"
                  + " Found:\n" + _existingPlaceTags);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f7ff150903e322e001254e31cae40b22", "c06182709cb7f6897dd4acffa3196de2");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "trips","place_cards","trip_places","tags","place_tags");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `trips`");
      _db.execSQL("DELETE FROM `place_cards`");
      _db.execSQL("DELETE FROM `trip_places`");
      _db.execSQL("DELETE FROM `tags`");
      _db.execSQL("DELETE FROM `place_tags`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(TripDao.class, TripDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PlaceCardDao.class, PlaceCardDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TripPlaceDao.class, TripPlaceDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TagDao.class, TagDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public TripDao tripDao() {
    if (_tripDao != null) {
      return _tripDao;
    } else {
      synchronized(this) {
        if(_tripDao == null) {
          _tripDao = new TripDao_Impl(this);
        }
        return _tripDao;
      }
    }
  }

  @Override
  public PlaceCardDao placeCardDao() {
    if (_placeCardDao != null) {
      return _placeCardDao;
    } else {
      synchronized(this) {
        if(_placeCardDao == null) {
          _placeCardDao = new PlaceCardDao_Impl(this);
        }
        return _placeCardDao;
      }
    }
  }

  @Override
  public TripPlaceDao tripPlaceDao() {
    if (_tripPlaceDao != null) {
      return _tripPlaceDao;
    } else {
      synchronized(this) {
        if(_tripPlaceDao == null) {
          _tripPlaceDao = new TripPlaceDao_Impl(this);
        }
        return _tripPlaceDao;
      }
    }
  }

  @Override
  public TagDao tagDao() {
    if (_tagDao != null) {
      return _tagDao;
    } else {
      synchronized(this) {
        if(_tagDao == null) {
          _tagDao = new TagDao_Impl(this);
        }
        return _tagDao;
      }
    }
  }
}
