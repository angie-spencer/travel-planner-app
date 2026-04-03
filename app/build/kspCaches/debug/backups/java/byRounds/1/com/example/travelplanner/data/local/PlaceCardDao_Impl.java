package com.example.travelplanner.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.example.travelplanner.domain.model.PlaceCard;
import com.example.travelplanner.domain.model.PlaceCardWithTags;
import com.example.travelplanner.domain.model.PlaceWithTripCountAndTags;
import com.example.travelplanner.domain.model.Tag;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class PlaceCardDao_Impl implements PlaceCardDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PlaceCard> __insertionAdapterOfPlaceCard;

  private final EntityDeletionOrUpdateAdapter<PlaceCard> __deletionAdapterOfPlaceCard;

  private final EntityDeletionOrUpdateAdapter<PlaceCard> __updateAdapterOfPlaceCard;

  public PlaceCardDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPlaceCard = new EntityInsertionAdapter<PlaceCard>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `place_cards` (`id`,`title`,`websiteUrl`,`imageUrl`,`notes`,`category`,`address`,`cityName`,`stateOrRegion`,`country`,`isVisited`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlaceCard entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getWebsiteUrl() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getWebsiteUrl());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getImageUrl());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getNotes());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCategory());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAddress());
        }
        if (entity.getCityName() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCityName());
        }
        if (entity.getStateOrRegion() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStateOrRegion());
        }
        if (entity.getCountry() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getCountry());
        }
        final int _tmp = entity.isVisited() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
      }
    };
    this.__deletionAdapterOfPlaceCard = new EntityDeletionOrUpdateAdapter<PlaceCard>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `place_cards` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlaceCard entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPlaceCard = new EntityDeletionOrUpdateAdapter<PlaceCard>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `place_cards` SET `id` = ?,`title` = ?,`websiteUrl` = ?,`imageUrl` = ?,`notes` = ?,`category` = ?,`address` = ?,`cityName` = ?,`stateOrRegion` = ?,`country` = ?,`isVisited` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlaceCard entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        if (entity.getWebsiteUrl() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getWebsiteUrl());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getImageUrl());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getNotes());
        }
        if (entity.getCategory() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getCategory());
        }
        if (entity.getAddress() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getAddress());
        }
        if (entity.getCityName() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCityName());
        }
        if (entity.getStateOrRegion() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getStateOrRegion());
        }
        if (entity.getCountry() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getCountry());
        }
        final int _tmp = entity.isVisited() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindLong(12, entity.getCreatedAt());
        statement.bindLong(13, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final PlaceCard card, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPlaceCard.insertAndReturnId(card);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final PlaceCard card, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPlaceCard.handle(card);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final PlaceCard card, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPlaceCard.handle(card);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PlaceCard>> observeAllPlaces() {
    final String _sql = "SELECT * FROM place_cards ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"place_cards"}, new Callable<List<PlaceCard>>() {
      @Override
      @NonNull
      public List<PlaceCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
          final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PlaceCard> _result = new ArrayList<PlaceCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlaceCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpWebsiteUrl;
            if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
              _tmpWebsiteUrl = null;
            } else {
              _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpCityName;
            if (_cursor.isNull(_cursorIndexOfCityName)) {
              _tmpCityName = null;
            } else {
              _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
            }
            final String _tmpStateOrRegion;
            if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
              _tmpStateOrRegion = null;
            } else {
              _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
            }
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final boolean _tmpIsVisited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
            _tmpIsVisited = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlaceCard>> observePlacesForTrip(final long tripId) {
    final String _sql = "\n"
            + "        SELECT p.* FROM place_cards p\n"
            + "        INNER JOIN trip_places tp ON p.id = tp.placeId\n"
            + "        WHERE tp.tripId = ?\n"
            + "        ORDER BY p.createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"place_cards",
        "trip_places"}, new Callable<List<PlaceCard>>() {
      @Override
      @NonNull
      public List<PlaceCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
          final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PlaceCard> _result = new ArrayList<PlaceCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlaceCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpWebsiteUrl;
            if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
              _tmpWebsiteUrl = null;
            } else {
              _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpCityName;
            if (_cursor.isNull(_cursorIndexOfCityName)) {
              _tmpCityName = null;
            } else {
              _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
            }
            final String _tmpStateOrRegion;
            if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
              _tmpStateOrRegion = null;
            } else {
              _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
            }
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final boolean _tmpIsVisited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
            _tmpIsVisited = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlaceCard>> observeUnassignedPlaces() {
    final String _sql = "\n"
            + "        SELECT * FROM place_cards\n"
            + "        WHERE id NOT IN (SELECT placeId FROM trip_places)\n"
            + "        ORDER BY createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"place_cards",
        "trip_places"}, new Callable<List<PlaceCard>>() {
      @Override
      @NonNull
      public List<PlaceCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
          final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PlaceCard> _result = new ArrayList<PlaceCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlaceCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpWebsiteUrl;
            if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
              _tmpWebsiteUrl = null;
            } else {
              _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpCityName;
            if (_cursor.isNull(_cursorIndexOfCityName)) {
              _tmpCityName = null;
            } else {
              _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
            }
            final String _tmpStateOrRegion;
            if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
              _tmpStateOrRegion = null;
            } else {
              _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
            }
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final boolean _tmpIsVisited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
            _tmpIsVisited = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlaceCard>> observePlacesNotInTrip(final long tripId) {
    final String _sql = "\n"
            + "        SELECT * FROM place_cards\n"
            + "        WHERE id NOT IN (SELECT placeId FROM trip_places WHERE tripId = ?)\n"
            + "        ORDER BY title COLLATE NOCASE ASC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"place_cards",
        "trip_places"}, new Callable<List<PlaceCard>>() {
      @Override
      @NonNull
      public List<PlaceCard> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
          final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<PlaceCard> _result = new ArrayList<PlaceCard>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PlaceCard _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpWebsiteUrl;
            if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
              _tmpWebsiteUrl = null;
            } else {
              _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpCityName;
            if (_cursor.isNull(_cursorIndexOfCityName)) {
              _tmpCityName = null;
            } else {
              _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
            }
            final String _tmpStateOrRegion;
            if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
              _tmpStateOrRegion = null;
            } else {
              _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
            }
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final boolean _tmpIsVisited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
            _tmpIsVisited = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlaceWithTripCountAndTags>> observeAllPlacesWithTripCountsAndTags() {
    final String _sql = "\n"
            + "        SELECT place_cards.*,\n"
            + "            (SELECT COUNT(*) FROM trip_places tp WHERE tp.placeId = place_cards.id) AS tripCount\n"
            + "        FROM place_cards\n"
            + "        ORDER BY place_cards.createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"place_tags", "tags", "trip_places",
        "place_cards"}, new Callable<List<PlaceWithTripCountAndTags>>() {
      @Override
      @NonNull
      public List<PlaceWithTripCountAndTags> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
            final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
            final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
            final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
            final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final int _cursorIndexOfTripCount = CursorUtil.getColumnIndexOrThrow(_cursor, "tripCount");
            final LongSparseArray<ArrayList<Tag>> _collectionTags = new LongSparseArray<ArrayList<Tag>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionTags.containsKey(_tmpKey)) {
                _collectionTags.put(_tmpKey, new ArrayList<Tag>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_collectionTags);
            final List<PlaceWithTripCountAndTags> _result = new ArrayList<PlaceWithTripCountAndTags>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PlaceWithTripCountAndTags _item;
              final int _tmpTripCount;
              _tmpTripCount = _cursor.getInt(_cursorIndexOfTripCount);
              final PlaceCard _tmpPlace;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpWebsiteUrl;
              if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
                _tmpWebsiteUrl = null;
              } else {
                _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
              }
              final String _tmpImageUrl;
              if (_cursor.isNull(_cursorIndexOfImageUrl)) {
                _tmpImageUrl = null;
              } else {
                _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
              }
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpCityName;
              if (_cursor.isNull(_cursorIndexOfCityName)) {
                _tmpCityName = null;
              } else {
                _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
              }
              final String _tmpStateOrRegion;
              if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
                _tmpStateOrRegion = null;
              } else {
                _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
              }
              final String _tmpCountry;
              if (_cursor.isNull(_cursorIndexOfCountry)) {
                _tmpCountry = null;
              } else {
                _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
              }
              final boolean _tmpIsVisited;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
              _tmpIsVisited = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpPlace = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
              final ArrayList<Tag> _tmpTagsCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              _tmpTagsCollection = _collectionTags.get(_tmpKey_1);
              _item = new PlaceWithTripCountAndTags(_tmpPlace,_tmpTripCount,_tmpTagsCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<PlaceCardWithTags>> observePlacesForTripWithTags(final long tripId) {
    final String _sql = "\n"
            + "        SELECT p.* FROM place_cards p\n"
            + "        INNER JOIN trip_places tp ON p.id = tp.placeId\n"
            + "        WHERE tp.tripId = ?\n"
            + "        ORDER BY p.createdAt DESC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, tripId);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"place_tags", "tags", "place_cards",
        "trip_places"}, new Callable<List<PlaceCardWithTags>>() {
      @Override
      @NonNull
      public List<PlaceCardWithTags> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
            final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
            final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
            final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
            final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
            final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
            final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
            final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
            final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
            final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
            final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
            final LongSparseArray<ArrayList<Tag>> _collectionTags = new LongSparseArray<ArrayList<Tag>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionTags.containsKey(_tmpKey)) {
                _collectionTags.put(_tmpKey, new ArrayList<Tag>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(_collectionTags);
            final List<PlaceCardWithTags> _result = new ArrayList<PlaceCardWithTags>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final PlaceCardWithTags _item;
              final PlaceCard _tmpPlace;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpTitle;
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
              final String _tmpWebsiteUrl;
              if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
                _tmpWebsiteUrl = null;
              } else {
                _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
              }
              final String _tmpImageUrl;
              if (_cursor.isNull(_cursorIndexOfImageUrl)) {
                _tmpImageUrl = null;
              } else {
                _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
              }
              final String _tmpNotes;
              if (_cursor.isNull(_cursorIndexOfNotes)) {
                _tmpNotes = null;
              } else {
                _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
              }
              final String _tmpCategory;
              if (_cursor.isNull(_cursorIndexOfCategory)) {
                _tmpCategory = null;
              } else {
                _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
              }
              final String _tmpAddress;
              if (_cursor.isNull(_cursorIndexOfAddress)) {
                _tmpAddress = null;
              } else {
                _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
              }
              final String _tmpCityName;
              if (_cursor.isNull(_cursorIndexOfCityName)) {
                _tmpCityName = null;
              } else {
                _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
              }
              final String _tmpStateOrRegion;
              if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
                _tmpStateOrRegion = null;
              } else {
                _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
              }
              final String _tmpCountry;
              if (_cursor.isNull(_cursorIndexOfCountry)) {
                _tmpCountry = null;
              } else {
                _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
              }
              final boolean _tmpIsVisited;
              final int _tmp;
              _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
              _tmpIsVisited = _tmp != 0;
              final long _tmpCreatedAt;
              _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
              _tmpPlace = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
              final ArrayList<Tag> _tmpTagsCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              _tmpTagsCollection = _collectionTags.get(_tmpKey_1);
              _item = new PlaceCardWithTags(_tmpPlace,_tmpTagsCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getPlaceCard(final long id, final Continuation<? super PlaceCard> $completion) {
    final String _sql = "SELECT * FROM place_cards WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PlaceCard>() {
      @Override
      @Nullable
      public PlaceCard call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfWebsiteUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "websiteUrl");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "address");
          final int _cursorIndexOfCityName = CursorUtil.getColumnIndexOrThrow(_cursor, "cityName");
          final int _cursorIndexOfStateOrRegion = CursorUtil.getColumnIndexOrThrow(_cursor, "stateOrRegion");
          final int _cursorIndexOfCountry = CursorUtil.getColumnIndexOrThrow(_cursor, "country");
          final int _cursorIndexOfIsVisited = CursorUtil.getColumnIndexOrThrow(_cursor, "isVisited");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final PlaceCard _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpWebsiteUrl;
            if (_cursor.isNull(_cursorIndexOfWebsiteUrl)) {
              _tmpWebsiteUrl = null;
            } else {
              _tmpWebsiteUrl = _cursor.getString(_cursorIndexOfWebsiteUrl);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpAddress;
            if (_cursor.isNull(_cursorIndexOfAddress)) {
              _tmpAddress = null;
            } else {
              _tmpAddress = _cursor.getString(_cursorIndexOfAddress);
            }
            final String _tmpCityName;
            if (_cursor.isNull(_cursorIndexOfCityName)) {
              _tmpCityName = null;
            } else {
              _tmpCityName = _cursor.getString(_cursorIndexOfCityName);
            }
            final String _tmpStateOrRegion;
            if (_cursor.isNull(_cursorIndexOfStateOrRegion)) {
              _tmpStateOrRegion = null;
            } else {
              _tmpStateOrRegion = _cursor.getString(_cursorIndexOfStateOrRegion);
            }
            final String _tmpCountry;
            if (_cursor.isNull(_cursorIndexOfCountry)) {
              _tmpCountry = null;
            } else {
              _tmpCountry = _cursor.getString(_cursorIndexOfCountry);
            }
            final boolean _tmpIsVisited;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVisited);
            _tmpIsVisited = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new PlaceCard(_tmpId,_tmpTitle,_tmpWebsiteUrl,_tmpImageUrl,_tmpNotes,_tmpCategory,_tmpAddress,_tmpCityName,_tmpStateOrRegion,_tmpCountry,_tmpIsVisited,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }

  private void __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(
      @NonNull final LongSparseArray<ArrayList<Tag>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshiptagsAscomExampleTravelplannerDomainModelTag(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `tags`.`id` AS `id`,`tags`.`name` AS `name`,`tags`.`nameNormalized` AS `nameNormalized`,_junction.`placeId` FROM `place_tags` AS _junction INNER JOIN `tags` ON (_junction.`tagId` = `tags`.`id`) WHERE _junction.`placeId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      // _junction.placeId;
      final int _itemKeyIndex = 3;
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfName = 1;
      final int _cursorIndexOfNameNormalized = 2;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<Tag> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final Tag _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final String _tmpName;
          _tmpName = _cursor.getString(_cursorIndexOfName);
          final String _tmpNameNormalized;
          _tmpNameNormalized = _cursor.getString(_cursorIndexOfNameNormalized);
          _item_1 = new Tag(_tmpId,_tmpName,_tmpNameNormalized);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
