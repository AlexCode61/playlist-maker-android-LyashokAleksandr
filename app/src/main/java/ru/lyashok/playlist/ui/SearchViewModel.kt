package ru.lyashok.playlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.*
import kotlinx.coroutines.*

sealed interface SearchState {
    data object Initial : SearchState
    data object Searching : SearchState
    data class Success(val tracks: List<Track>) : SearchState
    data object Fail : SearchState
}

class SearchViewModel(
    private val repository: TracksRepository = TracksRepositoryImpl(Storage())
) : ViewModel() {
    var state by mutableStateOf<SearchState>(SearchState.Initial)
        private set
    var lastQuery = ""
        private set
    private var job: Job? = null

    fun search(query: String) {
        job?.cancel()
        lastQuery = query.trim()
        if (lastQuery.isEmpty()) {
            state = SearchState.Initial
            return
        }
        state = SearchState.Searching
        job = viewModelScope.launch {
            try {
                val tracks = repository.search(query)
                ensureActive()
                state = SearchState.Success(tracks)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                state = SearchState.Fail
            }
        }
    }
}
