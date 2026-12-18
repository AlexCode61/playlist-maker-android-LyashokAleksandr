package ru.lyashok.playlist

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map

private val Context.historyStore by preferencesDataStore("search")
class History(context: Context) {
    private val store = context.historyStore
    private val key = stringPreferencesKey("queries")
    val rows = store.data.map { it[key].orEmpty().lines().filter(String::isNotBlank) }

    suspend fun record(query: String) {
        store.edit {
            it[key] = (listOf(query.replace('\n', ' ')) + it[key].orEmpty().lines())
                .distinct().take(10).joinToString("\n")
        }
    }

    suspend fun clear() { store.edit { it.remove(key) } }
}
