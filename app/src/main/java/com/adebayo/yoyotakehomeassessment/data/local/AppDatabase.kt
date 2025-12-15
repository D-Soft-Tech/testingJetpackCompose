package com.adebayo.yoyotakehomeassessment.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.adebayo.yoyotakehomeassessment.utils.AppConstants.APP_DB_NAME


abstract class AppDatabase : RoomDatabase() {
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun createAppDataBase(context: Context): AppDatabase = synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(context, AppDatabase::class.java, APP_DB_NAME)
                .fallbackToDestructiveMigration(true).build().also {
                    INSTANCE = it
                }
        }
    }
}