package ru.lyashok.playlist

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun SearchScreen(open: (Track) -> Unit) {
    val model: SearchViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    var query by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("") }
    fun submit() = model.search(query)
    Column {
        OutlinedTextField(value = query, onValueChange = { query = it },
            singleLine = true, modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(R.string.search)) },
            leadingIcon = {
                IconButton(onClick = { submit() }) {
                    Icon(Icons.Default.Search, stringResource(R.string.search))
                }
            },
            trailingIcon = {
                if (query.isNotEmpty()) IconButton(onClick = { query = ""; model.search("") }) {
                    Icon(Icons.Default.Clear, stringResource(R.string.clear))
                }
            })
        when (val state = model.state) {
            SearchState.Initial -> {
                val queries by model.queries.collectAsState(emptyList())
                LazyColumn {
                    items(queries) { term ->
                        TextButton(onClick = { query = term; submit() }) { Text(term) }
                    }
                    if (queries.isNotEmpty()) item {
                        TextButton(onClick = { model.clearHistory() }) {
                            Text(stringResource(R.string.clear_history))
                        }
                    }
                }
            }
            SearchState.Searching -> LinearProgressIndicator(Modifier.fillMaxWidth())
            SearchState.Fail -> Column {
                Icon(Icons.Default.Warning, null)
                Text(stringResource(R.string.error))
                Button(onClick = { model.search(model.lastQuery) }) { Text(stringResource(R.string.retry)) }
            }
            is SearchState.Success -> LazyColumn {
                if (state.tracks.isEmpty()) item {
                    Icon(Icons.Default.Search, null)
                    Text(stringResource(R.string.nothing))
                }
                items(state.tracks, key = { it.id }) { track ->
                    ListItem(modifier = Modifier.clickable { open(track) },
                        leadingContent = { Cover(track.image, 48) },
                        headlineContent = { Text(track.title) },
                        supportingContent = { Text(track.artist + " · " + track.duration) })
                }
            }
        }
    }
}
