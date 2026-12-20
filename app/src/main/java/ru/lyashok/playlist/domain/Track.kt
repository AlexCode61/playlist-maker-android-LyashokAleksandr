package ru.lyashok.playlist

data class Track(val id: Long, val title: String, val artist: String,
    val millis: Long, val image: String = "") {
    val duration get() = "%02d:%02d".format(java.util.Locale.ROOT, millis / 60000, millis / 1000 % 60)
}

interface NetworkClient {
    suspend fun search(term: String): List<Track>
}

interface TracksRepository {
    suspend fun search(term: String): List<Track>
}
