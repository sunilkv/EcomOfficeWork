package com.officework.ecom.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.officework.ecom.config.ApiConfig
import com.officework.ecom.data.api.AisleApi
import javax.inject.Singleton
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides @Singleton
    fun baseUrl(): HttpUrl = ApiConfig.BASE_URL.toHttpUrl()

    @Provides @Singleton
    fun retrofit(baseUrl: HttpUrl): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    @Provides @Singleton
    fun api(retrofit: Retrofit): AisleApi = retrofit.create(AisleApi::class.java)
}
