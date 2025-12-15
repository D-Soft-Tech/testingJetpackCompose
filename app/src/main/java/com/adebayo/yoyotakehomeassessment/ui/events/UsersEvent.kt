package com.adebayo.yoyotakehomeassessment.ui.events

import com.adebayo.yoyotakehomeassessment.domain.model.UserModel

sealed class UsersEvent {
    object LoadUser : UsersEvent()
    data class Navigate(val userModel: UserModel) : UsersEvent()
}