package ru.lyashok.playlist

import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class SearchTest {
    @Test fun duration() {
        assertEquals("00:00", Track(1, "", "", 0).duration)
        assertEquals("03:07", Track(1, "", "", 187999).duration)
    }

    @Test fun searchByArtistAndTitle() = runBlocking {
        val repo = TracksRepositoryImpl(Storage())
        assertEquals("Morning", repo.search("  NoRtH ").single().title)
        assertEquals("South", repo.search("igh").single().artist)
        assertTrue(repo.search("xyz").isEmpty())
    }
}
