package ru.lyashok.playlist

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class ResponseDto(val results: List<SongDto>?)
data class SongDto(val trackId: Long?, val trackName: String?, val artistName: String?,
    val trackTimeMillis: Long?, val artworkUrl100: String?)

interface ITunesApi {
    @GET("search?entity=song&media=music&limit=50")
    suspend fun find(@Query("term") term: String): ResponseDto
}

class ITunes : NetworkClient {
    private val api = Retrofit.Builder().baseUrl("https://itunes.apple.com/")
        .addConverterFactory(GsonConverterFactory.create()).build().create(ITunesApi::class.java)

    override suspend fun search(term: String) = api.find(term).results.orEmpty().mapNotNull { song ->
        val id = song.trackId ?: return@mapNotNull null
        Track(id, song.trackName.orEmpty(), song.artistName.orEmpty(),
            song.trackTimeMillis ?: 0, song.artworkUrl100.orEmpty())
    }.distinctBy { it.id }
}
