package com.adebayo.yoyotakehomeassessment.data.remote

import retrofit2.http.GET

interface RemoteApiSer {
    @GET("")
    suspend fun getUser()
}