package com.example.vkapplication.mapper

import com.example.vkapplication.data.dto.CardDetailsDto
import com.example.vkapplication.data.mapper.toCardDetailsDomain
import com.example.vkapplication.domain.CardDetails
import com.google.common.truth.Truth.assertThat
import org.junit.Test

class CardDetailsDtoToDomainMapperTest {

    @Test
    fun `toCardDetailsDomain maps all fields including screenshots`() {
        val dto = CardDetailsDto(
            id = "app1",
            name = "My App",
            developer = "Dev",
            category = "Tools",
            ageRating = 12,
            size = 45.5,
            icon = "http://icon.png",
            screenshots = listOf("shot1.png", "shot2.png"),
            description = "Great app"
        )
        val result = dto.toCardDetailsDomain()
        assertThat(result).isEqualTo(
            CardDetails(
                id = "app1",
                name = "My App",
                developer = "Dev",
                category = "Tools",
                ageRating = 12,
                size = 45.5,
                iconUrl = "http://icon.png",
                screenshotUrlList = listOf("shot1.png", "shot2.png"),
                description = "Great app",
                isInWishlist = false
            )
        )
    }

    @Test
    fun `toCardDetailsDomain handles null screenshots`() {
        val dto = CardDetailsDto(
            id = "app2", name = "No Screenshots", developer = "X", category = "Y",
            ageRating = 0, size = 0.0, icon = "", screenshots = null, description = ""
        )
        val result = dto.toCardDetailsDomain()
        assertThat(result.screenshotUrlList).isNull()
    }

    @Test
    fun `toCardDetailsDomain sets isInWishlist to false`() {
        val dto = CardDetailsDto(
            id = "app3", name = "", developer = "", category = "",
            ageRating = 0, size = 0.0, icon = "", screenshots = emptyList(), description = ""
        )
        val result = dto.toCardDetailsDomain()
        assertThat(result.isInWishlist).isFalse()
    }

    @Test
    fun `toCardDetailsDomain maps numeric fields correctly`() {
        val dto = CardDetailsDto(
            id = "a", name = "b", developer = "c", category = "d",
            ageRating = 18, size = 123.456, icon = "i", screenshots = null, description = "d"
        )
        val result = dto.toCardDetailsDomain()
        assertThat(result.ageRating).isEqualTo(18)
        assertThat(result.size).isEqualTo(123.456)
    }

    @Test
    fun `toCardDetailsDomain preserves empty list for screenshots`() {
        val dto = CardDetailsDto(
            id = "a", name = "b", developer = "c", category = "d",
            ageRating = 0, size = 0.0, icon = "", screenshots = emptyList(), description = ""
        )
        val result = dto.toCardDetailsDomain()
        assertThat(result.screenshotUrlList).isEmpty()
    }
}