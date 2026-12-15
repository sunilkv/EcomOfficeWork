package com.officework.ecom

import com.officework.ecom.data.api.AisleApi
import com.officework.ecom.data.mapper.*
import com.officework.ecom.data.repository.*
import com.officework.ecom.domain.model.Enquiry
import com.officework.ecom.domain.usecase.SubmitEnquiry
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Assume.assumeTrue
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class LocalStackTest {
    @Test fun browseAndEnquire() {
        assumeTrue(System.getenv("TEST_LOCAL_STACK") == "true")
        val retrofit = Retrofit.Builder().baseUrl("http://127.0.0.1:3000/api/")
            .addConverterFactory(GsonConverterFactory.create()).build()
        val api = retrofit.create(AisleApi::class.java)
        val store = CatalogueRepositoryImpl(api, CatalogueMapper(retrofit.baseUrl()))
        runBlocking {
            val home = store.home()
            val featured = home.shelves.single().products
            assertEquals(5, featured.distinctBy { it.id }.size)
            val product = store.product(featured.first().id)
            assertEquals(featured.first(), product)
            val matches = store.search(product.title).shelves.single().products
            assertTrue(product in matches)
            val category = store.category(product.category)
            assertTrue(product in category.shelves.flatMap { it.products })
            SubmitEnquiry(EnquiryRepositoryImpl(api, EnquiryMapper()))(Enquiry(product.id, "Android Review", "android@example.com"))
        }
    }
}
