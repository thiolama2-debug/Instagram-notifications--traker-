package com.dmwatch.instagramnotifications.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Stage 1 (discovery mode): one row per notification captured verbatim from
 * com.instagram.android, with no filtering, so the raw shape of Instagram's
 * notifications can be inspected before any DM-specific filtering is built.
 */
@Entity(tableName = "raw_notifications")
data class RawNotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val packageName: String,
    val channelId: String?,
    val key: String,
    val tag: String?,
    val postTime: Long,
    val title: String?,
    val text: String?,
    val subText: String?,
    val bigText: String?,
    val category: String?,
    val hasContentIntent: Boolean,
    val extrasKeys: String,
)
