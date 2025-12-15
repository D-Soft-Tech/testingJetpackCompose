package com.adebayo.yoyotakehomeassessment.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AddressModel(
    val city: String,
    val street: String
) : Parcelable