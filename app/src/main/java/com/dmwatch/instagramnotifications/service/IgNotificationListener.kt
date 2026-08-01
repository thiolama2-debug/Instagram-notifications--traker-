package com.dmwatch.instagramnotifications.service

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import com.dmwatch.instagramnotifications.data.AppDatabase
import com.dmwatch.instagramnotifications.data.RawNotificationEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

private const val INSTAGRAM_PACKAGE = "com.instagram.android"

/**
 * Stage 1 (discovery mode): captures every notification posted by
 * com.instagram.android verbatim, with no filtering, so the raw shape of
 * Instagram's notifications can be inspected before any DM-specific
 * filtering is built.
 */
class IgNotificationListener : NotificationListenerService() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.packageName != INSTAGRAM_PACKAGE) return

        val notification = sbn.notification
        val extras = notification.extras

        val entity = RawNotificationEntity(
            packageName = sbn.packageName,
            channelId = notification.channelId,
            key = sbn.key,
            tag = sbn.tag,
            postTime = sbn.postTime,
            title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString(),
            text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString(),
            subText = extras.getCharSequence(Notification.EXTRA_SUB_TEXT)?.toString(),
            bigText = extras.getCharSequence(Notification.EXTRA_BIG_TEXT)?.toString(),
            category = notification.category,
            hasContentIntent = notification.contentIntent != null,
            extrasKeys = extras.keySet().sorted().joinToString(", "),
        )

        scope.launch {
            AppDatabase.getInstance(applicationContext).rawNotificationDao().insert(entity)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        scope.cancel()
    }
}
