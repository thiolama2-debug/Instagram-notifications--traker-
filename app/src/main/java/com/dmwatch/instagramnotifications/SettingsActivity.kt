package com.dmwatch.instagramnotifications

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.dmwatch.instagramnotifications.ui.screens.SettingsScreen
import com.dmwatch.instagramnotifications.ui.theme.InstagramDmTrackerTheme
import com.dmwatch.instagramnotifications.util.isNotificationAccessGranted

/**
 * Settings screen host: notification-access shortcut and its live status.
 */
class SettingsActivity : ComponentActivity() {

    private var notificationAccessGranted by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstagramDmTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    SettingsScreen(
                        notificationAccessGranted = notificationAccessGranted,
                        onOpenNotificationAccessSettings = {
                            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
                        },
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        notificationAccessGranted = isNotificationAccessGranted(this)
    }
}
