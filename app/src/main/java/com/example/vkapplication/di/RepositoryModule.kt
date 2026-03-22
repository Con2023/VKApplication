package com.example.vkapplication.di

import com.example.vkapplication.data.repository.AppRepositoryImpl
import com.example.vkapplication.data.repository.CardsRepositoryImpl
import com.example.vkapplication.domain.repository.AppRepository
import com.example.vkapplication.domain.repository.CardsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideCardsRepository(): CardsRepository = CardsRepositoryImpl()

    @Provides
    @Singleton
    fun provideAppRepository(): AppRepository = AppRepositoryImpl()
}