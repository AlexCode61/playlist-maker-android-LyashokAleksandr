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
fun SearchScreen() {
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
                if (query.isNotEmpty()) IconButton(onClick = { query = "" }) {
                    Icon(Icons.Default.Clear, stringResource(R.string.clear))
                }
            })
        when (val state = model.state) {
            SearchState.Initial -> Unit
            SearchState.Searching -> LinearProgressIndicator(Modifier.fillMaxWidth())
            SearchState.Fail -> Text(stringResource(R.string.error))
            is SearchState.Success -> LazyColumn {
                items(state.tracks, key = { it.id }) { track ->
                    ListItem(headlineContent = { Text(track.title) },
                        supportingContent = { Text(track.artist + " · " + track.duration) })
                }
            }
        }
    }
}
