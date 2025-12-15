package com.adebayo.yoyotakehomeassessment.data.local.dtos

data class User(
    val address: Address,
    val email: String,
    val id: Int,
    val name: String,
    val profileImageUrl: String,
    val username: String
)