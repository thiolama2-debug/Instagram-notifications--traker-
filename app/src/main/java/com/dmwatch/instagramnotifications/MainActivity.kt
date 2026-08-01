package com.dmwatch.instagramnotifications

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.dmwatch.instagramnotifications.ui.theme.InstagramDmTrackerTheme

/**
 * Main screen: the single list of captured Instagram DM notifications.
 * Structure only for now — the list UI and notification-tap handling are
 * added later.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstagramDmTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    // TODO: DM list screen
                }
            }
        }
    }
}
