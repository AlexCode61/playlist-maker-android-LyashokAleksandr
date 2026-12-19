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

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext

@Composable
fun Settings() {
    val context = LocalContext.current
    fun open(intent: Intent) {
        try {
            context.startActivity(intent)
        } catch (_: android.content.ActivityNotFoundException) {
            Toast.makeText(context, R.string.unsupported, Toast.LENGTH_SHORT).show()
        }
    }
    Column {
        ListItem(headlineContent = { Text(stringResource(R.string.share)) },
            modifier = Modifier.clickable {
                open(Intent.createChooser(Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, context.getString(R.string.course))
                }, null))
            })
        ListItem(headlineContent = { Text(stringResource(R.string.mail)) },
            modifier = Modifier.clickable {
                val uri = Uri.parse("mailto:" + context.getString(R.string.address) +
                    "?subject=" + Uri.encode(context.getString(R.string.subject)) +
                    "&body=" + Uri.encode(context.getString(R.string.body)))
                open(Intent(Intent.ACTION_SENDTO, uri))
            })
        ListItem(headlineContent = { Text(stringResource(R.string.terms)) },
            modifier = Modifier.clickable {
                open(Intent(Intent.ACTION_VIEW, Uri.parse(context.getString(R.string.agreement))))
            })
    }
}
