package uk.ac.tees.mad.sxxxxxxxx.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaceDao {

    @Query("SELECT * FROM places ORDER BY id DESC")
    fun all(): Flow<List<Place>>

    @Insert
    suspend fun add(place: Place): Long

    @Query("DELETE FROM places WHERE id = :id")
    suspend fun delete(id: Long)
}
