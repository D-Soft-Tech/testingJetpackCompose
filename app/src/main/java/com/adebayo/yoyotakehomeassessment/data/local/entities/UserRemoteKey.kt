package com.adebayo.yoyotakehomeassessment.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.TABLE_NAME_USER_REMOTE_KEY

@Entity(tableName = TABLE_NAME_USER_REMOTE_KEY)
data class UserRemoteKey(
    @PrimaryKey(autoGenerate = false)
    val userId: Int,
    val currentPage: Int,
    val previousPage: Int?,
    val nextPage: Int?
)