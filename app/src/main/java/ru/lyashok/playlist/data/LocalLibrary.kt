package ru.lyashok.playlist

import android.content.Context
import androidx.room.Room
import androidx.room.withTransaction
import kotlinx.coroutines.flow.map

class LocalLibrary(context: Context) : LibraryRepository {
    private val db = Room.databaseBuilder(context, AppDatabase::class.java, "library.db").build()
    private val dao = db.library()
    override val lists = dao.playlists().map { rows ->
        rows.map { row ->
            val list = row.playlist
            Playlist(list.id, list.name, list.description, list.cover, row.tracks.map { it.track() })
        }
    }
    override val favorites = dao.favorites().map { rows -> rows.map { it.track() } }

    private fun Track.entity() = TrackEntity(id, title, artist, millis, image)

    override suspend fun create(name: String, description: String, cover: String) {
        dao.create(PlaylistEntity(name = name, description = description, cover = cover))
    }

    override suspend fun add(playlist: Playlist, track: Track) {
        db.withTransaction {
            dao.save(track.entity())
            dao.link(Membership(playlist.id, track.id))
        }
    }

    override suspend fun remove(playlistId: Long, trackId: Long) {
        db.withTransaction {
            dao.unlink(playlistId, trackId)
            dao.deleteUnused(trackId)
        }
    }

    override suspend fun toggle(track: Track) {
        db.withTransaction {
            dao.save(track.entity())
            dao.toggle(track.id)
            dao.deleteUnused(track.id)
        }
    }
}
