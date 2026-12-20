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

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun TrackList(playlist: Playlist, library: Library, nav: NavHostController) {
    LazyColumn {
        item {
            Cover(playlist.cover, 128)
            Text(playlist.name, style = MaterialTheme.typography.headlineSmall)
            Text(playlist.description)
            Text(stringResource(R.string.count, playlist.tracks.size))
        }
        items(playlist.tracks, key = { it.id }) { track ->
            ListItem(
                modifier = Modifier.combinedClickable(
                    onClick = { library.selected = track; nav.navigate("track") },
                    onLongClick = {
                        if (playlist.id == -1L) library.toggle(track)
                        else library.remove(playlist.id, track.id)
                    }
                ),
                leadingContent = { Cover(track.image, 48) },
                headlineContent = { Text(track.title) },
                supportingContent = { Text(track.artist + " · " + track.duration) }
            )
        }
    }
}
