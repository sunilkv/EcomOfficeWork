package com.officework.ecom

import com.google.gson.Gson
import com.officework.ecom.data.dto.*
import com.officework.ecom.data.mapper.CatalogueMapper
import com.officework.ecom.data.mapper.EnquiryMapper
import com.officework.ecom.domain.model.Category
import com.officework.ecom.domain.model.Enquiry
import com.officework.ecom.domain.model.Product
import okhttp3.HttpUrl.Companion.toHttpUrl
import org.junit.Assert.assertEquals
import org.junit.Test

class MapperTest {
    private val mapper = CatalogueMapper("https://example.com/api/".toHttpUrl())
    private val item = ProductDto(1, "Cup", "Clay", 5.0, "home", RatingDto(4.5, 7), "/cup.jpg")

    @Test fun homeMapsCategoriesRatingsAndImages() {
        val home = mapper.toDomain(HomeDto(listOf(item), listOf(CategoryDto("home", "Home"))))
        assertEquals(listOf(Category("home", "Home")), home.categories)
        assertEquals(
            Product(1, "Cup", "Clay", 5.0, "home", 4.5, 7, "https://example.com/cup.jpg"),
            home.shelves.single().products.single(),
        )
    }

    @Test fun categorySkipsEmptyShelves() {
        val category = mapper.toDomain(GroupDto(emptyList(), listOf(item)))
        assertEquals("More to explore", category.shelves.single().title)
    }

    @Test fun enquiryOmitsBlankOptionalFields() {
        val enquiry = Enquiry(1, "Sam", "sam@example.com", phone = " ")
        val json = Gson().toJsonTree(EnquiryMapper().toDto(enquiry)).asJsonObject
        assertEquals(setOf("productId", "name", "email"), json.keySet())
    }
}
