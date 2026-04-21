package com.example.vkapplication.mapper

import com.example.vkapplication.data.mapper.AppDetailsMapper
import com.example.vkapplication.database.entity.CardDetailsEntity
import com.example.vkapplication.domain.CardDetails
import com.google.common.truth.Truth.assertThat
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.junit.Test

class AppDetailsMapperTest {

    private val mapper = AppDetailsMapper()

    @Test
    fun `toDomain maps all fields including screenshots JSON`() {
        val screenshots = listOf("s1.png", "s2.png")
        val entity = CardDetailsEntity(
            id = "id1",
            name = "Name",
            developer = "Dev",
            category = "Cat",
            ageRating = 12,
            size = 99.9,
            iconUrl = "icon",
            screenshots = Json.encodeToString(screenshots),
            description = "Desc",
            isInWishlist = true
        )
        val result = mapper.toDomain(entity)
        assertThat(result).isEqualTo(
            CardDetails(
                id = "id1", name = "Name", developer = "Dev", category = "Cat",
                ageRating = 12, size = 99.9, iconUrl = "icon",
                screenshotUrlList = screenshots, description = "Desc", isInWishlist = true
            )
        )
    }

    @Test
    fun `toDomain handles null screenshots`() {
        val entity = CardDetailsEntity(
            id = "id2", name = "N", developer = "D", category = "C",
            ageRating = 0, size = 0.0, iconUrl = "", screenshots = null, description = "",
            isInWishlist = false
        )
        val result = mapper.toDomain(entity)
        assertThat(result.screenshotUrlList).isNull()
    }

    @Test
    fun `toDomain handles empty screenshots JSON`() {
        val entity = CardDetailsEntity(
            id = "id3", name = "N", developer = "D", category = "C",
            ageRating = 0, size = 0.0, iconUrl = "", screenshots = "[]", description = "",
            isInWishlist = false
        )
        val result = mapper.toDomain(entity)
        assertThat(result.screenshotUrlList).isEmpty()
    }

    @Test
    fun `toDomain preserves wishlist flag`() {
        val entityTrue = CardDetailsEntity(
            id = "id4", name = "", developer = "", category = "",
            ageRating = 0, size = 0.0, iconUrl = "", screenshots = null, description = "",
            isInWishlist = true
        )
        val entityFalse = entityTrue.copy(isInWishlist = false, id = "id5")
        assertThat(mapper.toDomain(entityTrue).isInWishlist).isTrue()
        assertThat(mapper.toDomain(entityFalse).isInWishlist).isFalse()
    }

    @Test
    fun `toDomain maps large size and rating correctly`() {
        val entity = CardDetailsEntity(
            id = "id6", name = "", developer = "", category = "",
            ageRating = 100, size = 999999.99, iconUrl = "", screenshots = null, description = "",
            isInWishlist = false
        )
        val result = mapper.toDomain(entity)
        assertThat(result.ageRating).isEqualTo(100)
        assertThat(result.size).isEqualTo(999999.99)
    }
}