package com.adebayo.yoyotakehomeassessment.domain.repository

import com.adebayo.yoyotakehomeassessment.data.local.dtos.User
import com.adebayo.yoyotakehomeassessment.domain.model.PostModel
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun createUser(user: UserModel): UserModel
    fun getUsers(): Flow<List<UserModel>>
    fun getPosts(): Flow<List<PostModel>>
    suspend fun searchUserByUserId(userId: String): UserModel?
    suspend fun searchPostByPostId(postId: String): PostModel?
    fun getPostsByUserId(userId: String): Flow<List<PostModel>>
}