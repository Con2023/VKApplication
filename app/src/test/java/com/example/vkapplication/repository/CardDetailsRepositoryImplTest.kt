package com.example.vkapplication.repository

import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.data.dto.api.impl.CardApiImpl
import com.example.vkapplication.data.mapper.AppDetailsMapper
import com.example.vkapplication.data.mapper.CardDetailsEntityMapper
import com.example.vkapplication.data.mapper.toCardDetailsDomain
import com.example.vkapplication.data.repository.CardDetailsRepositoryImpl
import com.example.vkapplication.database.dao.CardDetailsDao
import com.example.vkapplication.database.entity.CardDetailsEntity
import com.example.vkapplication.domain.CardDetails
import io.mockk.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import com.google.common.truth.Truth.assertThat

class CardDetailsRepositoryImplTest {

    private lateinit var repository: CardDetailsRepositoryImpl
    private val mockApi: CardApiImpl = mockk()
    private val mockDao: CardDetailsDao = mockk()
    private val mockDomainMapper: AppDetailsMapper = mockk()
    private val mockEntityMapper: CardDetailsEntityMapper = mockk()

    @Before
    fun setup() {
        repository = CardDetailsRepositoryImpl(mockApi, mockDao, mockDomainMapper, mockEntityMapper)
    }

    @After
    fun tearDown() {
        clearAllMocks()
    }

    @Test
    fun `getAppDetails returns from DB when entity exists`() = runTest {
        val appId = "123"
        val entity = mockk<CardDetailsEntity>()
        val domain = mockk<CardDetails>()
        coEvery { mockDao.getAppDetails(appId).first() } returns entity
        every { mockDomainMapper.toDomain(entity) } returns domain

        val result = repository.getAppDetails(appId)

        assertThat(result).isEqualTo(domain)
        coVerify(exactly = 1) { mockDao.getAppDetails(appId) }
        verify(exactly = 1) { mockDomainMapper.toDomain(entity) }
        coVerify(exactly = 0) { mockApi.getCardDetails(any()) }
    }

    @Test
    fun `getAppDetails fetches from API when DB returns null and saves to DB`() = runTest {
        val appId = "456"
        val dto = mockk<CardDetailsDto>()
        val entity = mockk<CardDetailsEntity>()
        val domain = mockk<CardDetails>()
        coEvery { mockDao.getAppDetails(appId).first() } returns null
        coEvery { mockApi.getCardDetails(appId) } returns dto
        every { mockEntityMapper.toEntity(dto) } returns entity
        coEvery { mockDao.insert(entity) } returns Unit
        every { dto.toCardDetailsDomain() } returns domain

        val result = repository.getAppDetails(appId)

        assertThat(result).isEqualTo(domain)
        coVerify { mockApi.getCardDetails(appId) }
        coVerify { mockDao.insert(entity) }
    }

    @Test
    fun `getAppDetails returns null when API returns null`() = runTest {
        val appId = "789"
        coEvery { mockDao.getAppDetails(appId).first() } returns null
        coEvery { mockApi.getCardDetails(appId) } returns null

        val result = repository.getAppDetails(appId)

        assertThat(result).isNull()
        coVerify(exactly = 1) { mockApi.getCardDetails(appId) }
        coVerify(exactly = 0) { mockDao.insert(any()) }
    }

    @Test
    fun `getAppDetails propagates exception from API`() = runTest {
        val appId = "error"
        coEvery { mockDao.getAppDetails(appId).first() } returns null
        coEvery { mockApi.getCardDetails(appId) } throws RuntimeException("Network error")

        val result = repository.getAppDetails(appId)

        assertThat(result).isNull()
    }

    @Test
    fun `observeAppDetails returns flow from DAO mapped to domain`() = runTest {
        val appId = "obs1"
        val entity = mockk<CardDetailsEntity>()
        val domain = mockk<CardDetails>()
        val flow = flowOf(entity)
        coEvery { mockDao.getAppDetails(appId) } returns flow
        every { mockDomainMapper.toDomain(entity) } returns domain

        val resultFlow = repository.observeAppDetails(appId)

        resultFlow.collect { value ->
            assertThat(value).isEqualTo(domain)
        }
    }
}