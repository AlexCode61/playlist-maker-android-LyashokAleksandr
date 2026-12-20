package ru.lyashok.playlist

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity
data class TrackEntity(@PrimaryKey val id: Long, val title: String, val artist: String,
    val millis: Long, val image: String, val favorite: Boolean = false) {
    fun track() = Track(id, title, artist, millis, image)
}

@Entity
data class PlaylistEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String, val description: String, val cover: String)

@Entity(primaryKeys = ["playlistId", "trackId"], indices = [Index("trackId")])
data class Membership(val playlistId: Long, val trackId: Long)

data class PlaylistWithTracks(
    @Embedded val playlist: PlaylistEntity,
    @Relation(parentColumn = "id", entityColumn = "id",
        associateBy = Junction(Membership::class, parentColumn = "playlistId", entityColumn = "trackId"))
    val tracks: List<TrackEntity>
)

@Dao
interface LibraryDao {
    @Transaction
    @Query("SELECT * FROM PlaylistEntity ORDER BY id DESC")
    fun playlists(): Flow<List<PlaylistWithTracks>>

    @Query("SELECT * FROM TrackEntity WHERE favorite = 1 ORDER BY title")
    fun favorites(): Flow<List<TrackEntity>>

    @Insert
    suspend fun create(playlist: PlaylistEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(track: TrackEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun link(item: Membership)

    @Query("DELETE FROM Membership WHERE playlistId = :playlistId AND trackId = :trackId")
    suspend fun unlink(playlistId: Long, trackId: Long)

    @Query("DELETE FROM TrackEntity WHERE id = :id AND favorite = 0 AND NOT EXISTS (SELECT 1 FROM Membership WHERE trackId = :id)")
    suspend fun deleteUnused(id: Long)

    @Query("UPDATE TrackEntity SET favorite = NOT favorite WHERE id = :id")
    suspend fun toggle(id: Long)
}

@Database(entities = [TrackEntity::class, PlaylistEntity::class, Membership::class],
    version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun library(): LibraryDao
}
