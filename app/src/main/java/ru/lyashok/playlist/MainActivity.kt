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
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val dark = isSystemInDarkTheme()
            MaterialTheme(colorScheme = if (dark) darkColorScheme(primary = Color(0xFFA8C8FF))
                else lightColorScheme(primary = Color(0xFF155CC8))) {
                PlaylistHost(rememberNavController())
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaylistHost(nav: NavHostController) {
    val library: Library = androidx.lifecycle.viewmodel.compose.viewModel()
    val routes = linkedMapOf("home" to R.string.app_name, "search" to R.string.search,
        "lists" to R.string.lists, "favorites" to R.string.favorites, "settings" to R.string.settings)
    val route = nav.currentBackStackEntryAsState().value?.destination?.route ?: "home"
    val titleId = when (route) {
        "new" -> R.string.create
        "track" -> R.string.details
        "playlist/{id}" -> R.string.lists
        else -> routes[route] ?: R.string.app_name
    }
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(titleId)) },
                navigationIcon = {
                    if (route != "home") IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, stringResource(R.string.back))
                    }
                })
        }
    ) { padding ->
        NavHost(nav, "home", Modifier.padding(padding).padding(horizontal = 16.dp)) {
            composable("home") {
                Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    routes.filterKeys { it != "home" }.forEach { (key, title) ->
                        FilledTonalButton(onClick = { nav.navigate(key) },
                            modifier = Modifier.fillMaxWidth().height(80.dp),
                            shape = MaterialTheme.shapes.large) {
                            Icon(when (key) {
                                "search" -> Icons.Default.Search
                                "favorites" -> Icons.Default.Favorite
                                "settings" -> Icons.Default.Settings
                                else -> Icons.Default.List
                            }, null)
                            Spacer(Modifier.width(12.dp))
                            Text(stringResource(title), style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }
            composable("search") { SearchScreen { library.selected = it; nav.navigate("track") } }
            composable("settings") { Settings() }
            composable("lists") { Playlists(library, nav) }
            composable("favorites") {
                TrackList(Playlist(-1, stringResource(R.string.favorites), "", tracks = library.favorites), library, nav)
            }
            composable("track") { TrackDetails(library, nav) }
            composable("playlist/{id}") { entry ->
                val id = entry.arguments?.getString("id")?.toLongOrNull()
                val playlist = library.lists.find { it.id == id }
                if (playlist != null) TrackList(playlist, library, nav)
            }
            composable("new") { CreatePlaylist(library, nav) }
        }
    }
}
