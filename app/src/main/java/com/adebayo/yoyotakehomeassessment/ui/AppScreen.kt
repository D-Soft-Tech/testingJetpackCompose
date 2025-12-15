package com.adebayo.yoyotakehomeassessment.ui

import android.net.Uri
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel
import com.google.gson.Gson

sealed class AppScreen(val route: String) {
    object UserList : AppScreen("users_list")
    object UserDetails : AppScreen("user_details") {
        const val ARG_USER = "clickedUser"

        fun createRoute(user: UserModel): String {
            val data = Gson().toJson(user)
            return "user_details/${Uri.encode(data)}"
        }

        fun getUserFromArg(encodedUser: String?): UserModel? {
            return try {
                encodedUser?.let {
                    Gson().fromJson(it, UserModel::class.java)
                }
            } catch (e: Exception) {
                null
            }
        }
    }
}