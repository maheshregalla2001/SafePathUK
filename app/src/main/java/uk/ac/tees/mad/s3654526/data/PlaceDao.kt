package uk.ac.tees.mad.s3654526.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PlaceDao {

    @Query("SELECT * FROM places ORDER BY id DESC")
    fun all(): Flow<List<Place>>

    @Query("SELECT * FROM places WHERE id = :id")
    suspend fun byId(id: Long): Place?

    @Insert
    suspend fun add(place: Place): Long

    @Query("DELETE FROM places WHERE id = :id")
    suspend fun delete(id: Long)
}
