package com.example.travelplanner.`data`.local

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.example.travelplanner.domain.model.Trip
import com.example.travelplanner.domain.model.TripWithPlaceCount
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
public class TripDao_Impl(
  __db: RoomDatabase,
) : TripDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfTrip: EntityInsertAdapter<Trip>

  private val __deleteAdapterOfTrip: EntityDeleteOrUpdateAdapter<Trip>

  private val __updateAdapterOfTrip: EntityDeleteOrUpdateAdapter<Trip>
  init {
    this.__db = __db
    this.__insertAdapterOfTrip = object : EntityInsertAdapter<Trip>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `trips` (`id`,`name`,`startDate`,`endDate`) VALUES (nullif(?, 0),?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: Trip) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpStartDate: Long? = entity.startDate
        if (_tmpStartDate == null) {
          statement.bindNull(3)
        } else {
          statement.bindLong(3, _tmpStartDate)
        }
        val _tmpEndDate: Long? = entity.endDate
        if (_tmpEndDate == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpEndDate)
        }
      }
    }
    this.__deleteAdapterOfTrip = object : EntityDeleteOrUpdateAdapter<Trip>() {
      protected override fun createQuery(): String = "DELETE FROM `trips` WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Trip) {
        statement.bindLong(1, entity.id)
      }
    }
    this.__updateAdapterOfTrip = object : EntityDeleteOrUpdateAdapter<Trip>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `trips` SET `id` = ?,`name` = ?,`startDate` = ?,`endDate` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: Trip) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.name)
        val _tmpStartDate: Long? = entity.startDate
        if (_tmpStartDate == null) {
          statement.bindNull(3)
        } else {
          statement.bindLong(3, _tmpStartDate)
        }
        val _tmpEndDate: Long? = entity.endDate
        if (_tmpEndDate == null) {
          statement.bindNull(4)
        } else {
          statement.bindLong(4, _tmpEndDate)
        }
        statement.bindLong(5, entity.id)
      }
    }
  }

  public override suspend fun insert(trip: Trip): Long = performSuspending(__db, false, true) { _connection ->
    val _result: Long = __insertAdapterOfTrip.insertAndReturnId(_connection, trip)
    _result
  }

  public override suspend fun delete(trip: Trip): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfTrip.handle(_connection, trip)
  }

  public override suspend fun update(trip: Trip): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfTrip.handle(_connection, trip)
  }

  public override fun observeTripsWithPlaceCounts(): Flow<List<TripWithPlaceCount>> {
    val _sql: String = """
        |
        |        SELECT trips.*,
        |            (SELECT COUNT(*) FROM trip_places WHERE trip_places.tripId = trips.id) AS placeCount
        |        FROM trips
        |        ORDER BY trips.id DESC
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("trip_places", "trips")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfStartDate: Int = getColumnIndexOrThrow(_stmt, "startDate")
        val _columnIndexOfEndDate: Int = getColumnIndexOrThrow(_stmt, "endDate")
        val _columnIndexOfPlaceCount: Int = getColumnIndexOrThrow(_stmt, "placeCount")
        val _result: MutableList<TripWithPlaceCount> = mutableListOf()
        while (_stmt.step()) {
          val _item: TripWithPlaceCount
          val _tmpPlaceCount: Int
          _tmpPlaceCount = _stmt.getLong(_columnIndexOfPlaceCount).toInt()
          val _tmpTrip: Trip
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpStartDate: Long?
          if (_stmt.isNull(_columnIndexOfStartDate)) {
            _tmpStartDate = null
          } else {
            _tmpStartDate = _stmt.getLong(_columnIndexOfStartDate)
          }
          val _tmpEndDate: Long?
          if (_stmt.isNull(_columnIndexOfEndDate)) {
            _tmpEndDate = null
          } else {
            _tmpEndDate = _stmt.getLong(_columnIndexOfEndDate)
          }
          _tmpTrip = Trip(_tmpId,_tmpName,_tmpStartDate,_tmpEndDate)
          _item = TripWithPlaceCount(_tmpTrip,_tmpPlaceCount)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeTrip(id: Long): Flow<Trip?> {
    val _sql: String = "SELECT * FROM trips WHERE id = ?"
    return createFlow(__db, false, arrayOf("trips")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfName: Int = getColumnIndexOrThrow(_stmt, "name")
        val _columnIndexOfStartDate: Int = getColumnIndexOrThrow(_stmt, "startDate")
        val _columnIndexOfEndDate: Int = getColumnIndexOrThrow(_stmt, "endDate")
        val _result: Trip?
        if (_stmt.step()) {
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpName: String
          _tmpName = _stmt.getText(_columnIndexOfName)
          val _tmpStartDate: Long?
          if (_stmt.isNull(_columnIndexOfStartDate)) {
            _tmpStartDate = null
          } else {
            _tmpStartDate = _stmt.getLong(_columnIndexOfStartDate)
          }
          val _tmpEndDate: Long?
          if (_stmt.isNull(_columnIndexOfEndDate)) {
            _tmpEndDate = null
          } else {
            _tmpEndDate = _stmt.getLong(_columnIndexOfEndDate)
          }
          _result = Trip(_tmpId,_tmpName,_tmpStartDate,_tmpEndDate)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun count(): Int {
    val _sql: String = "SELECT COUNT(*) FROM trips"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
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

  public override suspend fun deleteById(tripId: Long) {
    val _sql: String = "DELETE FROM trips WHERE id = ?"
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
