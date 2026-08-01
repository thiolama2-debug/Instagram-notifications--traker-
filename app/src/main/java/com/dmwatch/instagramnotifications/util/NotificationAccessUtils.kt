package com.dmwatch.instagramnotifications.util

import android.content.Context
import androidx.core.app.NotificationManagerCompat

fun isNotificationAccessGranted(context: Context): Boolean =
    NotificationManagerCompat.getEnabledListenerPackages(context).contains(context.packageName)
