package com.dmwatch.instagramnotifications.service

import android.service.notification.NotificationListenerService

/**
 * Listens for posted status-bar notifications system-wide. The real
 * implementation filters for `sbn.packageName == "com.instagram.android"`,
 * persists the DM notification locally via Room, and keeps the original
 * PendingIntent so a tap can reopen the conversation directly.
 *
 * Structure only for now — no capture logic yet.
 */
class InstagramDmListenerService : NotificationListenerService()
