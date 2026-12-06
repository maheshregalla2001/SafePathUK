package uk.ac.tees.mad.sxxxxxxxx.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CrimeDao {

    @Query("SELECT * FROM crimes WHERE postcode = :postcode")
    suspend fun forPostcode(postcode: String): List<CachedCrime>

    @Insert
    suspend fun addAll(crimes: List<CachedCrime>)

    @Query("DELETE FROM crimes WHERE postcode = :postcode")
    suspend fun deleteFor(postcode: String)
}
