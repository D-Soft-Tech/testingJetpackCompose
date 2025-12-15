package com.adebayo.yoyotakehomeassessment.data.local.daos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.adebayo.yoyotakehomeassessment.data.local.entities.UserRemoteKey

@Dao
interface PupilRemoteKeysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKey(pupilRemoteKey: List<UserRemoteKey>)

    @Query("DELETE FROM userremotekeytable WHERE userId = :userId")
    suspend fun deleteKeysById(userId: Int): Int
}