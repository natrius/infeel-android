package com.fronz.infeel.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.migration.Migration
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "entries")
data class FeelingEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val time: Long,
    val level1: String,
    val level2: String? = null,
    val level3: String? = null,
    val note: String? = null,
)

@Dao
interface FeelingDao {
    @Insert
    suspend fun insert(entry: FeelingEntry): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<FeelingEntry>)

    @Delete
    suspend fun delete(entry: FeelingEntry)

    @Query("DELETE FROM entries")
    suspend fun clear()

    @Query("SELECT * FROM entries ORDER BY time DESC")
    fun observeAll(): Flow<List<FeelingEntry>>

    @Query("SELECT * FROM entries")
    suspend fun all(): List<FeelingEntry>

    @Query("UPDATE entries SET note = :note WHERE id = :id")
    suspend fun updateNote(id: Long, note: String?)
}

val MIGRATION_1_2 = Migration(1, 2) { db ->
    db.execSQL("ALTER TABLE entries ADD COLUMN note TEXT")
}

@Database(entities = [FeelingEntry::class], version = 2, exportSchema = false)
abstract class InfeelDatabase : RoomDatabase() {
    abstract fun dao(): FeelingDao

    companion object {
        @Volatile
        private var instance: InfeelDatabase? = null

        fun get(context: Context): InfeelDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    InfeelDatabase::class.java,
                    "feels.db",
                ).addMigrations(MIGRATION_1_2).build().also { instance = it }
            }
    }
}

object Prefs {
    private const val FILE = "prefs"

    private fun sp(context: Context) =
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    fun readString(context: Context, key: String, default: String): String =
        sp(context).getString(key, default) ?: default

    fun writeString(context: Context, key: String, value: String): Unit =
        sp(context).edit().putString(key, value).apply()

    fun readInt(context: Context, key: String, default: Int): Int =
        sp(context).getInt(key, default)

    fun writeInt(context: Context, key: String, value: Int): Unit =
        sp(context).edit().putInt(key, value).apply()

    fun readLong(context: Context, key: String, default: Long): Long =
        sp(context).getLong(key, default)

    fun writeLong(context: Context, key: String, value: Long): Unit =
        sp(context).edit().putLong(key, value).apply()
}
