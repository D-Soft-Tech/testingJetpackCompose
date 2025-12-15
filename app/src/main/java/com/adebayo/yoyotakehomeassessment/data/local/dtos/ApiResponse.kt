package com.adebayo.yoyotakehomeassessment.data.local.dtos

data class ApiResponse(
    val posts: List<Post>,
    val users: List<User>
)