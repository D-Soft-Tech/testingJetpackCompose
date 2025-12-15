package com.adebayo.yoyotakehomeassessment.data.local

import com.adebayo.yoyotakehomeassessment.domain.model.PostModel
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.adebayo.yoyotakehomeassessment.domain.repository.UserRepository
import com.adebayo.yoyotakehomeassessment.utils.AppMapper.toDomain
import com.adebayo.yoyotakehomeassessment.utils.AppMapper.toDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userFileReader: UserFileReader
) : UserRepository {
    override suspend fun createUser(user: UserModel): UserModel =
        userFileReader.saveUser(user.toDto()).toDomain()

    override fun getUsers(): Flow<List<UserModel>> = userFileReader.usersList.map { list ->
        list.map { it.toDomain() }
    }

    override fun getPosts(): Flow<List<PostModel>> = userFileReader.postsList.map { postLists ->
        postLists.map { it.toDomain() }
    }

    override suspend fun searchUserByUserId(userId: String): UserModel? =
        userFileReader.usersList.map { userList ->
            userList.find { it.id.toString() == userId }
        }.firstOrNull()?.toDomain()

    override suspend fun searchPostByPostId(postId: String): PostModel? =
        userFileReader.postsList.map { list ->
            list.find { it.id.toString() == postId }
        }.firstOrNull()?.toDomain()

    override fun getPostsByUserId(userId: String): Flow<List<PostModel>> =
        userFileReader.postsList.filter { postLists ->
            postLists.any { it.userId.toString() == userId }
        }.map { postList ->
            postList.map { it.toDomain() }
        }
}