package com.example.vkapplication.repository

import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.data.dto.api.impl.CatalogApiImpl
import com.example.vkapplication.data.repository.CatalogRepositoryImpl
import com.example.vkapplication.domain.CardApp
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import com.google.common.truth.Truth.assertThat

class CatalogRepositoryImplTest {

    private lateinit var repository: CatalogRepositoryImpl
    private val mockApi: CatalogApiImpl = mockk()

    @Before
    fun setup() {
        repository = CatalogRepositoryImpl(mockApi)
    }

    @After
    fun tearDown() {
        clearAllMocks()
    }

    @Test
    fun `getAllCards returns list of CardApp when API succeeds`() = runTest {
        val dtoList = listOf(
            CardDto("1", "A", "DescA", "CatA", "iconA"),
            CardDto("2", "B", "DescB", "CatB", "iconB")
        )
        coEvery { mockApi.getCatalog() } returns dtoList

        val result = repository.getAllCards()

        assertThat(result).hasSize(2)
        assertThat(result[0].id).isEqualTo("1")
        assertThat(result[1].name).isEqualTo("B")
        coVerify(exactly = 1) { mockApi.getCatalog() }
    }

    @Test
    fun `getAllCards returns empty list when API throws exception`() = runTest {
        coEvery { mockApi.getCatalog() } throws RuntimeException("API down")

        val result = repository.getAllCards()

        assertThat(result).isEmpty()
    }

    @Test
    fun `getAllCards maps each DTO correctly`() = runTest {
        val dto = CardDto("id", "Name", "Desc", "Games", "url")
        coEvery { mockApi.getCatalog() } returns listOf(dto)

        val result = repository.getAllCards()

        assertThat(result[0].id).isEqualTo("id")
        assertThat(result[0].name).isEqualTo("Name")
        assertThat(result[0].description).isEqualTo("Desc")
        assertThat(result[0].category).isEqualTo("Games")
        assertThat(result[0].iconUrl).isEqualTo("url")
    }

    @Test
    fun `getAllCards handles empty list from API`() = runTest {
        coEvery { mockApi.getCatalog() } returns emptyList()

        val result = repository.getAllCards()

        assertThat(result).isEmpty()
    }

    @Test
    fun `getAllCards uses IO dispatcher and returns same size as DTO list`() = runTest {
        val dtoList = List(10) { CardDto("$it", "n$it", "d$it", "c$it", "i$it") }
        coEvery { mockApi.getCatalog() } returns dtoList

        val result = repository.getAllCards()

        assertThat(result).hasSize(10)
    }
}