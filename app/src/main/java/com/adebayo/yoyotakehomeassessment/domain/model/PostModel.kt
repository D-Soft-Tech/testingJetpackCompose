package com.adebayo.yoyotakehomeassessment.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PostModel(
    val body: String,
    val id: String,
    val title: String,
    val userId: String
) : Parcelable
