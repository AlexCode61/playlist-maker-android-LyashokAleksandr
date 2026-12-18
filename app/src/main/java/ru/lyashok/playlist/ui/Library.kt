package ru.lyashok.playlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.*
import kotlinx.coroutines.launch

class Library(app: Application) : AndroidViewModel(app) {
    private val repository: LibraryRepository = LocalLibrary(app)
    var selected by mutableStateOf<Track?>(null)
    var lists by mutableStateOf(emptyList<Playlist>())
        private set
    var favorites by mutableStateOf(emptyList<Track>())
        private set

    init {
        viewModelScope.launch { repository.lists.collect { lists = it } }
        viewModelScope.launch { repository.favorites.collect { favorites = it } }
    }

    fun create(name: String, description: String, cover: String) = viewModelScope.launch {
        repository.create(name, description, cover)
    }

    fun add(playlist: Playlist, track: Track) = viewModelScope.launch {
        repository.add(playlist, track)
    }

    fun remove(playlistId: Long, trackId: Long) = viewModelScope.launch {
        repository.remove(playlistId, trackId)
    }

    fun toggle(track: Track) = viewModelScope.launch { repository.toggle(track) }
}
