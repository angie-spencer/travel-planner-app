package com.example.travelplanner.`data`.local

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.travelplanner.domain.model.TripPlaceCrossRef
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class TripPlaceDao_Impl(
  __db: RoomDatabase,
) : TripPlaceDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTripPlaceCrossRef: EntityInsertAdapter<TripPlaceCrossRef>
  init {
    this.__db = __db
    this.__insertAdapterOfTripPlaceCrossRef = object : EntityInsertAdapter<TripPlaceCrossRef>() {
      protected override fun createQuery(): String = "INSERT OR IGNORE INTO `trip_places` (`tripId`,`placeId`) VALUES (?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: TripPlaceCrossRef) {
        statement.bindLong(1, entity.tripId)
        statement.bindLong(2, entity.placeId)
      }
    }
  }

  public override suspend fun insert(ref: TripPlaceCrossRef): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfTripPlaceCrossRef.insert(_connection, ref)
  }

  public override suspend fun countTripsForPlace(placeId: Long): Int {
    val _sql: String = "SELECT COUNT(*) FROM trip_places WHERE placeId = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, placeId)
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteLink(tripId: Long, placeId: Long) {
    val _sql: String = "DELETE FROM trip_places WHERE tripId = ? AND placeId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, tripId)
        _argIndex = 2
        _stmt.bindLong(_argIndex, placeId)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAllForTrip(tripId: Long) {
    val _sql: String = "DELETE FROM trip_places WHERE tripId = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, tripId)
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
