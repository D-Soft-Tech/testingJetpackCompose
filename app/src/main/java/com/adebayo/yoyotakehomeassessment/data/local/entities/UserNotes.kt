package com.adebayo.yoyotakehomeassessment.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.TABLE_USER

@Entity(tableName = TABLE_USER)
data class UserNotes(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val name: String
)