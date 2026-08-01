package com.dmwatch.instagramnotifications.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.dmwatch.instagramnotifications.data.RawNotificationEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Stage 1 (discovery mode): shows every raw captured notification in
 * chronological order, with a button to export them all as plain text.
 */
@Composable
fun MainScreen(
    notifications: List<RawNotificationEntity>,
    onSettingsClick: () -> Unit,
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Raw notifications (${notifications.size})") },
                actions = {
                    TextButton(onClick = onSettingsClick) { Text("Settings") }
                },
            )
        },
        bottomBar = {
            Button(
                onClick = { exportAsText(context, notifications) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                Text("Export all as text")
            }
        },
    ) { padding ->
        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center,
            ) {
                Text("No notifications captured yet")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(notifications, key = { it.id }) { item ->
                    RawNotificationRow(item)
                }
            }
        }
    }
}

@Composable
private fun RawNotificationRow(item: RawNotificationEntity) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(12.dp),
    ) {
        Text(formatTimestamp(item.postTime), style = MaterialTheme.typography.labelMedium)
        Text("title: ${item.title ?: "-"}", style = MaterialTheme.typography.bodyMedium)
        Text("text: ${item.text ?: "-"}", style = MaterialTheme.typography.bodyMedium)
        Text("subText: ${item.subText ?: "-"}", style = MaterialTheme.typography.bodySmall)
        Text("bigText: ${item.bigText ?: "-"}", style = MaterialTheme.typography.bodySmall)
        Text(
            "channelId: ${item.channelId ?: "-"}   category: ${item.category ?: "-"}",
            style = MaterialTheme.typography.bodySmall,
        )
        Text("key: ${item.key}", style = MaterialTheme.typography.bodySmall)
        Text("tag: ${item.tag ?: "-"}", style = MaterialTheme.typography.bodySmall)
        Text("hasContentIntent: ${item.hasContentIntent}", style = MaterialTheme.typography.bodySmall)
        Text("extrasKeys: ${item.extrasKeys}", style = MaterialTheme.typography.bodySmall)
    }
}

private fun exportAsText(context: Context, notifications: List<RawNotificationEntity>) {
    val text = notifications.joinToString(separator = "\n\n") { it.toExportBlock() }
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText("Raw notifications", text))
    Toast.makeText(context, "Copied ${notifications.size} notifications to clipboard", Toast.LENGTH_SHORT).show()
}

private fun RawNotificationEntity.toExportBlock(): String = buildString {
    appendLine("postTime: ${formatTimestamp(postTime)}")
    appendLine("packageName: $packageName")
    appendLine("channelId: ${channelId ?: "-"}")
    appendLine("key: $key")
    appendLine("tag: ${tag ?: "-"}")
    appendLine("category: ${category ?: "-"}")
    appendLine("hasContentIntent: $hasContentIntent")
    appendLine("title: ${title ?: "-"}")
    appendLine("text: ${text ?: "-"}")
    appendLine("subText: ${subText ?: "-"}")
    appendLine("bigText: ${bigText ?: "-"}")
    append("extrasKeys: $extrasKeys")
}

private fun formatTimestamp(millis: Long): String =
    SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date(millis))
