package com.example.vkapplication.di

import com.example.vkapplication.data.dto.api.impl.CardApiImpl
import com.example.vkapplication.data.dto.api.impl.CatalogApiImpl
import com.example.vkapplication.data.mapper.AppDetailsMapper
import com.example.vkapplication.data.mapper.CardDetailsEntityMapper
import com.example.vkapplication.data.repository.CardDetailsRepositoryImpl
import com.example.vkapplication.data.repository.CatalogRepositoryImpl
import com.example.vkapplication.database.dao.CardDetailsDao
import com.example.vkapplication.domain.repository.CardDetailsRepository
import com.example.vkapplication.domain.repository.CatalogRepository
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
    fun provideCardsRepository(catalogApiImpl: CatalogApiImpl): CatalogRepository = CatalogRepositoryImpl(catalogApiImpl)

    @Provides
    @Singleton
    fun provideCardDetailsRepository(
        cardApiImpl: CardApiImpl,
        dao: CardDetailsDao,
        appDetailsMapper: AppDetailsMapper,
        entityMapper: CardDetailsEntityMapper
    ): CardDetailsRepository = CardDetailsRepositoryImpl(
        cardDetailsApi = cardApiImpl,
        dao = dao,
        appDetailsMapper = appDetailsMapper,
        entityMapper = entityMapper
    )
}