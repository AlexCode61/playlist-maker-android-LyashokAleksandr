package ru.lyashok.playlist

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*

data class Playlist(val id: Long, val name: String, val description: String,
    val cover: String = "", val tracks: List<Track> = emptyList())

class Library : ViewModel() {
    val lists = mutableStateListOf<Playlist>()
    var selected by mutableStateOf<Track?>(null)
    val favorites = mutableStateListOf<Track>()

    fun create(name: String, description: String, cover: String) {
        lists.add(Playlist(lists.size.toLong() + 1, name, description, cover))
    }

    fun add(playlist: Playlist, track: Track) {
        lists[lists.indexOf(playlist)] = playlist.copy(tracks = (playlist.tracks + track).distinctBy { it.id })
    }

    fun toggle(track: Track) {
        if (!favorites.removeAll { it.id == track.id }) favorites.add(track)
    }
}
