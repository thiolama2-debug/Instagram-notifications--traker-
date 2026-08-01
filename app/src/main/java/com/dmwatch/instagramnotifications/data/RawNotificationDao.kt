package com.dmwatch.instagramnotifications.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RawNotificationDao {

    @Insert
    suspend fun insert(notification: RawNotificationEntity)

    @Query("SELECT * FROM raw_notifications ORDER BY postTime ASC")
    fun getAllChronological(): Flow<List<RawNotificationEntity>>
}
