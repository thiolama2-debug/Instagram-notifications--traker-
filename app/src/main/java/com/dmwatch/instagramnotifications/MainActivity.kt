package com.dmwatch.instagramnotifications

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.dmwatch.instagramnotifications.data.AppDatabase
import com.dmwatch.instagramnotifications.ui.screens.MainScreen
import com.dmwatch.instagramnotifications.ui.theme.InstagramDmTrackerTheme

/**
 * Main screen host: Stage 1 (discovery mode) shows every raw notification
 * captured from Instagram, in chronological order.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dao = AppDatabase.getInstance(applicationContext).rawNotificationDao()

        setContent {
            InstagramDmTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    val notifications by dao.getAllChronological().collectAsState(initial = emptyList())
                    MainScreen(
                        notifications = notifications,
                        onSettingsClick = { startActivity(Intent(this, SettingsActivity::class.java)) },
                    )
                }
            }
        }
    }
}
