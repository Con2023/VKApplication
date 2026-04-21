package com.example.vkapplication.di

import android.content.Context
import androidx.room.Room
import com.example.vkapplication.data.database.AppDatabase
import com.example.vkapplication.data.database.dao.CardDetailsDao
import com.example.vkapplication.database.AppDatabase
import com.example.vkapplication.database.dao.CardDetailsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideCardDetailsDao(database: AppDatabase): CardDetailsDao {
        return database.cardDetailsDao()
    }
}