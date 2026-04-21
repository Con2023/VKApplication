package com.example.vkapplication.mapper

import com.example.vkapplication.data.dto.CardDto
import com.example.vkapplication.data.mapper.toCardAppDomain
import com.example.vkapplication.domain.CardApp
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class CardDtoToDomainMapperTest {

    @Test
    fun `toCardAppDomain maps all fields correctly`() {
        val dto = CardDto(
            id = "123",
            name = "Test App",
            description = "Description",
            category = "Games",
            iconUrl = "http://icon.png"
        )
        val result = dto.toCardAppDomain()
        assertThat(result).isEqualTo(
            CardApp(
                id = "123",
                name = "Test App",
                description = "Description",
                category = "Games",
                iconUrl = "http://icon.png"
            )
        )
    }

    @Test
    fun `toCardAppDomain handles empty strings`() {
        val dto = CardDto("", "", "", "", "")
        val result = dto.toCardAppDomain()
        assertThat(result.id).isEmpty()
        assertThat(result.name).isEmpty()
        assertThat(result.description).isEmpty()
        assertThat(result.category).isEmpty()
        assertThat(result.iconUrl).isEmpty()
    }

    @Test
    fun `toCardAppDomain preserves special characters`() {
        val dto = CardDto("id-1", "App & Game", "Desc <>", "Action!", "http://icon.png?q=1")
        val result = dto.toCardAppDomain()
        assertThat(result.name).isEqualTo("App & Game")
        assertThat(result.description).isEqualTo("Desc <>")
        assertThat(result.category).isEqualTo("Action!")
    }

    @Test
    fun `toCardAppDomain does not throw on null values (all non-null in DTO)`() {
        val dto = CardDto("x", "y", "z", "w", "v")
        val result = dto.toCardAppDomain()
        assertThat(result).isNotNull()
    }

    @Test
    fun `toCardAppDomain is idempotent`() {
        val dto = CardDto("id", "name", "desc", "cat", "url")
        val first = dto.toCardAppDomain()
        val second = dto.toCardAppDomain()
        assertThat(first).isEqualTo(second)
    }
}