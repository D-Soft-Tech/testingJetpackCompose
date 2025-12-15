package com.adebayo.yoyotakehomeassessment.ui.states

import com.adebayo.yoyotakehomeassessment.domain.model.UserModel

data class UserListState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val data: List<UserModel> = emptyList()
)
