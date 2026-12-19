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
import androidx.compose.runtime.saveable.rememberSaveable
import coil.compose.AsyncImage

@Composable
fun Playlists(library: Library, nav: NavHostController) {
    Box(Modifier.fillMaxSize()) {
        if (library.lists.isEmpty()) Text(stringResource(R.string.empty))
        LazyColumn(contentPadding = PaddingValues(bottom = 96.dp)) {
            items(library.lists, key = { it.id }) { playlist ->
                ListItem(
                    modifier = Modifier.clickable { nav.navigate("playlist/${playlist.id}") },
                    headlineContent = { Text(playlist.name) },
                    supportingContent = { Text(stringResource(R.string.count, playlist.tracks.size)) },
                    leadingContent = { Cover(playlist.cover, 60) }
                )
            }
        }
        FloatingActionButton(onClick = { nav.navigate("new") },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)) {
            Icon(Icons.Default.Add, stringResource(R.string.create))
        }
    }
}

@Composable
fun Cover(uri: String, size: Int) {
    val placeholder = androidx.compose.ui.graphics.vector.rememberVectorPainter(Icons.Default.Star)
    AsyncImage(uri.ifBlank { null }, null, Modifier.size(size.dp),
        placeholder = placeholder, error = placeholder, fallback = placeholder)
}

@Composable
fun CreatePlaylist(library: Library, nav: NavHostController) {
    var name by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    var cover by rememberSaveable { mutableStateOf("") }
    val resolver = androidx.compose.ui.platform.LocalContext.current.contentResolver
    val picker = androidx.activity.compose.rememberLauncherForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                resolver.takePersistableUriPermission(uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION)
                cover = uri.toString()
            } catch (_: SecurityException) {
                cover = ""
            }
        }
    }
    Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (cover.isNotBlank()) Cover(cover, 120)
        TextButton(onClick = { picker.launch(arrayOf("image/*")) }) {
            Text(stringResource(R.string.cover))
        }
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.name)) }, singleLine = true)
        OutlinedTextField(description, { description = it }, Modifier.fillMaxWidth(),
            label = { Text(stringResource(R.string.description)) })
        Button(enabled = name.isNotBlank(), onClick = {
            library.create(name.trim(), description.trim(), cover)
            nav.popBackStack()
        }) { Text(stringResource(R.string.save)) }
    }
}
