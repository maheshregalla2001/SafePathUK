package uk.ac.tees.mad.sxxxxxxxx.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Place::class, CachedCrime::class], version = 2, exportSchema = false)
abstract class AppDb : RoomDatabase() {

    abstract fun places(): PlaceDao
    abstract fun crimes(): CrimeDao

    companion object {
        @Volatile private var instance: AppDb? = null

        private val addCrimes = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS crimes (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "postcode TEXT NOT NULL, " +
                        "category TEXT NOT NULL, " +
                        "street TEXT NOT NULL, " +
                        "month TEXT NOT NULL)"
                )
            }
        }

        fun get(ctx: Context): AppDb = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                ctx.applicationContext,
                AppDb::class.java,
                "safepath.db"
            ).addMigrations(addCrimes).build().also { instance = it }
        }
    }
}
