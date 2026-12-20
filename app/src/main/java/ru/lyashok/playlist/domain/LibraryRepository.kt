package ru.lyashok.playlist

import kotlinx.coroutines.flow.Flow

data class Playlist(val id: Long, val name: String, val description: String,
    val cover: String = "", val tracks: List<Track> = emptyList())

interface LibraryRepository {
    val lists: Flow<List<Playlist>>
    val favorites: Flow<List<Track>>
    suspend fun create(name: String, description: String, cover: String)
    suspend fun add(playlist: Playlist, track: Track)
    suspend fun remove(playlistId: Long, trackId: Long)
    suspend fun toggle(track: Track)
}
