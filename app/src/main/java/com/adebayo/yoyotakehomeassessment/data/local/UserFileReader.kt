package com.adebayo.yoyotakehomeassessment.data.local

import android.content.Context
import android.util.Log
import com.adebayo.yoyotakehomeassessment.data.local.dtos.ApiResponse
import com.adebayo.yoyotakehomeassessment.data.local.dtos.Post
import com.adebayo.yoyotakehomeassessment.data.local.dtos.User
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import okio.use
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserFileReader @Inject constructor(
    @ApplicationContext private val context: Context,
    private val gson: Gson
) {

    private val _usersList: MutableStateFlow<List<User>> = MutableStateFlow(emptyList())
    private val _postsList: MutableStateFlow<List<Post>> = MutableStateFlow(emptyList())

    val usersList: StateFlow<List<User>> = _usersList.asStateFlow()
    val postsList: StateFlow<List<Post>> = _postsList.asStateFlow()

    fun loadDataFromFile() {
        val jsonString = context.assets.open("users.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<ApiResponse>() {}.type
        val apiResponse = gson.fromJson<ApiResponse>(jsonString, ApiResponse::class.java)

        Log.d("Error===>", jsonString)
        Log.d("Error===>2", Gson().toJson(apiResponse))

        with(apiResponse) {
            _usersList.update { users }
            _postsList.update { posts }
        }
    }

    fun saveUser(user: User): User {
        val updatedList = _usersList.value + user
        _usersList.value = updatedList
        return user
    }
}