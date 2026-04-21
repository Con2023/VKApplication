package com.example.vkapplication.mapper


import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.data.mapper.CardDetailsEntityMapper
import com.example.vkapplication.database.entity.CardDetailsEntity
import com.google.common.truth.Truth.assertThat
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.junit.Test

class CardDetailsEntityMapperTest {

    private val mapper = CardDetailsEntityMapper()

    @Test
    fun `toEntity maps all fields including screenshots`() {
        val dto = CardDetailsDto(
            id = "e1", name = "Name", developer = "Dev", category = "Cat",
            ageRating = 12, size = 50.5, icon = "icon", screenshots = listOf("s1.png"),
            description = "Desc"
        )
        val result = mapper.toEntity(dto)
        assertThat(result).isEqualTo(
            CardDetailsEntity(
                id = "e1", name = "Name", developer = "Dev", category = "Cat",
                ageRating = 12, size = 50.5, iconUrl = "icon",
                screenshots = Json.encodeToString(listOf("s1.png")),
                description = "Desc", isInWishlist = false
            )
        )
    }

    @Test
    fun `toEntity handles null screenshots as null in DB`() {
        val dto = CardDetailsDto(
            id = "e2", name = "N", developer = "D", category = "C",
            ageRating = 0, size = 0.0, icon = "i", screenshots = null, description = ""
        )
        val result = mapper.toEntity(dto)
        assertThat(result.screenshots).isNull()
    }

    @Test
    fun `toEntity sets isInWishlist to false always`() {
        val dto = CardDetailsDto(
            id = "e3", name = "", developer = "", category = "",
            ageRating = 0, size = 0.0, icon = "", screenshots = emptyList(), description = ""
        )
        val result = mapper.toEntity(dto)
        assertThat(result.isInWishlist).isFalse()
    }

    @Test
    fun `toEntity handles empty screenshots list as JSON array`() {
        val dto = CardDetailsDto(
            id = "e4", name = "", developer = "", category = "",
            ageRating = 0, size = 0.0, icon = "", screenshots = emptyList(), description = ""
        )
        val result = mapper.toEntity(dto)
        assertThat(result.screenshots).isEqualTo("[]")
    }

    @Test
    fun `toEntity preserves large numeric values`() {
        val dto = CardDetailsDto(
            id = "e5", name = "", developer = "", category = "",
            ageRating = 99, size = 123456.789, icon = "", screenshots = null, description = ""
        )
        val result = mapper.toEntity(dto)
        assertThat(result.ageRating).isEqualTo(99)
        assertThat(result.size).isEqualTo(123456.789)
    }
}