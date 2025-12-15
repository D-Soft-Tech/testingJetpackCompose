package com.adebayo.yoyotakehomeassessment.utils

import com.adebayo.yoyotakehomeassessment.data.local.dtos.Address
import com.adebayo.yoyotakehomeassessment.data.local.dtos.Post
import com.adebayo.yoyotakehomeassessment.data.local.dtos.User
import com.adebayo.yoyotakehomeassessment.domain.model.AddressModel
import com.adebayo.yoyotakehomeassessment.domain.model.PostModel
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel

object AppMapper {
    fun Post.toDomain(): PostModel =
        PostModel(body, id.toString(), title, userId.toString())

    fun Address.toDomain(): AddressModel = AddressModel(city, street)

    fun User.toDomain(): UserModel =
        UserModel(address.toDomain(), email, id.toString(), name, profileImageUrl, username)

    fun PostModel.toDto(): Post = Post(body, id.toInt(), title, userId.toInt())

    fun AddressModel.toDTO(): Address = Address(city, street)

    fun UserModel.toDto(): User =
        User(address.toDTO(), email, id.toInt(), name, profileImageUrl, username)
}