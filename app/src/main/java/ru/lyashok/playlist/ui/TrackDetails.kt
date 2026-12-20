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
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetails(library: Library, nav: NavHostController) {
    val track = library.selected ?: return Text(stringResource(R.string.empty))
    var picking by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Cover(track.image.replace("100x100bb", "512x512bb"), 240)
        Text(track.title, style = MaterialTheme.typography.headlineSmall)
        Text(track.artist)
        Text(track.duration)
        Row {
            IconButton(onClick = { library.toggle(track) }) {
                Icon(if (library.favorites.any { it.id == track.id }) Icons.Default.Favorite
                    else Icons.Default.FavoriteBorder, stringResource(R.string.favorites))
            }
            IconButton(onClick = { picking = true }) {
                Icon(Icons.Default.Add, stringResource(R.string.add))
            }
        }
    }
    if (picking) ModalBottomSheet(onDismissRequest = { picking = false }) {
        LazyColumn {
            item {
                TextButton(onClick = { picking = false; nav.navigate("new") }) {
                    Text(stringResource(R.string.create))
                }
            }
            items(library.lists, key = { it.id }) { playlist ->
                ListItem(headlineContent = { Text(playlist.name) },
                    modifier = Modifier.clickable { library.add(playlist, track); picking = false })
            }
        }
    }
}
