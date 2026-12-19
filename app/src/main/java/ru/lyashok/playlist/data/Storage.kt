package ru.lyashok.playlist

class Storage : NetworkClient {
    override suspend fun search(term: String) = listOf(
        Track(1, "Morning", "North", 182000),
        Track(2, "Night", "South", 211000)
    ).filter { it.title.contains(term, true) || it.artist.contains(term, true) }
}

class TracksRepositoryImpl(private val client: NetworkClient) : TracksRepository {
    override suspend fun search(term: String) = client.search(term.trim())
}
