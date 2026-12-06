package uk.ac.tees.mad.sxxxxxxxx.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crimes")
data class CachedCrime(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val postcode: String,
    val category: String,
    val street: String,
    val month: String
)
