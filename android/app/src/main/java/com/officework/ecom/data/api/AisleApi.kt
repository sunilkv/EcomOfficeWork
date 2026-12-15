package com.officework.ecom.data.api

import com.officework.ecom.data.dto.*
import retrofit2.http.*

interface AisleApi {
    @GET("home") suspend fun home(): HomeDto

    @GET("categories/{id}/products") suspend fun group(@Path("id") id: String): GroupDto

    @GET("products/search") suspend fun search(@Query("q") q: String): ResultsDto

    @GET("products/{id}") suspend fun product(@Path("id") id: Int): ProductDto

    @POST("enquiries") suspend fun send(@Body fields: EnquiryDto): ReceiptDto
}
