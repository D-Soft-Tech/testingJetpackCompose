package com.adebayo.yoyotakehomeassessment.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserModel(
    val address: AddressModel,
    val email: String,
    val id: String,
    val name: String,
    val profileImageUrl: String,
    val username: String
): Parcelable