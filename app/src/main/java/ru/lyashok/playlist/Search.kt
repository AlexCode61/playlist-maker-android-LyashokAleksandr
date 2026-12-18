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
    var query by androidx.compose.runtime.saveable.rememberSaveable { mutableStateOf("") }
    OutlinedTextField(value = query, onValueChange = { query = it },
        singleLine = true, modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(stringResource(R.string.search)) },
        leadingIcon = {
            IconButton(onClick = { query = query.trim() }) {
                Icon(Icons.Default.Search, stringResource(R.string.search))
            }
        },
        trailingIcon = {
            if (query.isNotEmpty()) IconButton(onClick = { query = "" }) {
                Icon(Icons.Default.Clear, stringResource(R.string.clear))
            }
        })
}
