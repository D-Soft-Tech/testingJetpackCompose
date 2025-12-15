package com.adebayo.yoyotakehomeassessment.di

import com.adebayo.yoyotakehomeassessment.data.local.UserRepositoryImpl
import com.adebayo.yoyotakehomeassessment.di.qualifiers.DefaultDispatcher
import com.adebayo.yoyotakehomeassessment.di.qualifiers.IoDispatcher
import com.adebayo.yoyotakehomeassessment.domain.repository.UserRepository
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton
import kotlin.coroutines.CoroutineContext

@Module
@InstallIn(SingletonComponent::class)
object AppDiModule {
    @Singleton
    @Provides
    @IoDispatcher
    fun defaultDispatchers(): CoroutineContext = Dispatchers.IO

    @Singleton
    @Provides
    @DefaultDispatcher
    fun providesDefaultDispatchers(): CoroutineContext = Dispatchers.Default

    @Singleton
    @Provides
    fun providesGson(): Gson = Gson()

    @Singleton
    @Provides
    fun providesUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository = userRepositoryImpl
}